package com.xulai.elementalcraft.event;

import com.xulai.elementalcraft.ElementalCraft;
import com.xulai.elementalcraft.util.EnchantmentSanitizer;
import net.minecraft.core.HolderLookup;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Container;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.chunk.LevelChunk;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.level.ChunkEvent;
import net.neoforged.neoforge.event.server.ServerStoppingEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

@EventBusSubscriber(modid = ElementalCraft.MODID)
public class EnchantmentMigrationEvents {

    private static final int CHUNKS_PER_TICK = 64;

    private static final Queue<PendingChunk> PENDING = new ConcurrentLinkedQueue<>();

    private record PendingChunk(ServerLevel level, int x, int z) {
    }

    @SubscribeEvent
    public static void onChunkLoad(ChunkEvent.Load event) {
        if (!(event.getLevel() instanceof ServerLevel level)) return;
        if (!(event.getChunk() instanceof LevelChunk chunk)) return;
        if (chunk.getBlockEntities().isEmpty()) return;
        boolean hasContainer = false;
        for (BlockEntity blockEntity : chunk.getBlockEntities().values()) {
            if (blockEntity instanceof Container) {
                hasContainer = true;
                break;
            }
        }
        if (!hasContainer) return;
        PENDING.add(new PendingChunk(level, chunk.getPos().x(), chunk.getPos().z()));
    }

    @SubscribeEvent
    public static void onServerTick(ServerTickEvent.Post event) {
        for (int i = 0; i < CHUNKS_PER_TICK; i++) {
            PendingChunk pending = PENDING.poll();
            if (pending == null) return;
            migrateChunk(pending);
        }
    }

    @SubscribeEvent
    public static void onServerStopping(ServerStoppingEvent event) {
        PENDING.clear();
    }

    @SubscribeEvent
    public static void onEntityJoinLevel(EntityJoinLevelEvent event) {
        if (!(event.getLevel() instanceof ServerLevel level)) return;
        HolderLookup.RegistryLookup<Enchantment> lookup = EnchantmentSanitizer.lookup(level.registryAccess());
        if (lookup == null) return;
        try {
            EnchantmentSanitizer.sanitizeEntity(event.getEntity(), lookup);
        } catch (Exception e) {
            ElementalCraft.LOGGER.warn("[ElementalCraft] 实体附魔迁移失败: {}", event.getEntity().getType(), e);
        }
    }

    private static void migrateChunk(PendingChunk pending) {
        ServerLevel level = pending.level();
        if (level.getServer() == null) return;
        LevelChunk chunk = level.getChunkSource().getChunkNow(pending.x(), pending.z());
        if (chunk == null || chunk.getBlockEntities().isEmpty()) return;
        HolderLookup.RegistryLookup<Enchantment> lookup = EnchantmentSanitizer.lookup(level.registryAccess());
        if (lookup == null) return;
        for (BlockEntity blockEntity : chunk.getBlockEntities().values()) {
            if (blockEntity.isRemoved() || !(blockEntity instanceof Container container)) continue;
            try {
                if (EnchantmentSanitizer.sanitizeContainer(container, lookup)) {
                    blockEntity.setChanged();
                }
            } catch (Exception e) {
                ElementalCraft.LOGGER.warn("[ElementalCraft] 方块实体附魔迁移失败: {} @ {}", blockEntity.getType(), blockEntity.getBlockPos(), e);
            }
        }
    }
}
