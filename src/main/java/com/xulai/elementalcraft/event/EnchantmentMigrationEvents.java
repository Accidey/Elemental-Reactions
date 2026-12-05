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

@EventBusSubscriber(modid = ElementalCraft.MODID)
public class EnchantmentMigrationEvents {

    @SubscribeEvent
    public static void onChunkLoad(ChunkEvent.Load event) {
        if (!(event.getLevel() instanceof ServerLevel level)) return;
        if (!(event.getChunk() instanceof LevelChunk chunk)) return;
        if (chunk.getBlockEntities().isEmpty()) return;
        HolderLookup.RegistryLookup<Enchantment> lookup = EnchantmentSanitizer.lookup(level.registryAccess());
        if (lookup == null) return;
        for (BlockEntity blockEntity : chunk.getBlockEntities().values()) {
            if (blockEntity instanceof Container container && EnchantmentSanitizer.sanitizeContainer(container, lookup)) {
                blockEntity.setChanged();
            }
        }
    }

    @SubscribeEvent
    public static void onEntityJoinLevel(EntityJoinLevelEvent event) {
        if (!(event.getLevel() instanceof ServerLevel level)) return;
        HolderLookup.RegistryLookup<Enchantment> lookup = EnchantmentSanitizer.lookup(level.registryAccess());
        if (lookup != null) EnchantmentSanitizer.sanitizeEntity(event.getEntity(), lookup);
    }
}
