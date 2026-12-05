package com.xulai.elementalcraft.util;

import com.xulai.elementalcraft.ElementalCraft;
import com.xulai.elementalcraft.config.ElementalConfig;
import com.xulai.elementalcraft.enchantment.ModEnchantments;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.Container;
import net.minecraft.world.RandomizableContainer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.vehicle.ContainerEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;

import java.util.List;

public final class EnchantmentSanitizer {

    private static final int MAX_ENCHANTMENT_LEVEL = 255;

    private EnchantmentSanitizer() {
    }

    public static HolderLookup.RegistryLookup<Enchantment> lookup(RegistryAccess registryAccess) {
        return registryAccess.lookup(Registries.ENCHANTMENT).orElse(null);
    }

    public static boolean isLegacy(Holder<Enchantment> holder) {
        ResourceKey<Enchantment> key = holder.unwrapKey().orElse(null);
        return key != null && key.location().getNamespace().equals(ElementalCraft.MODID);
    }

    public static boolean isStatEnchantment(Holder<Enchantment> holder) {
        ResourceKey<Enchantment> key = holder.unwrapKey().orElse(null);
        if (key == null) return false;
        ResourceLocation id = key.location();
        if (!id.getNamespace().equals(ModEnchantments.ENCHANTMENT_NAMESPACE)
                && !id.getNamespace().equals(ElementalCraft.MODID)) return false;
        String path = id.getPath();
        return path.endsWith("_enhancement") || path.endsWith("_resistance");
    }

    public static Holder<Enchantment> toCurrent(Holder<Enchantment> holder,
                                                HolderLookup.RegistryLookup<Enchantment> lookup) {
        if (!isLegacy(holder)) return holder;
        ResourceLocation id = holder.unwrapKey().orElseThrow().location();
        Holder<Enchantment> current = lookup.get(ResourceKey.create(Registries.ENCHANTMENT,
                ResourceLocation.fromNamespaceAndPath(ModEnchantments.ENCHANTMENT_NAMESPACE, id.getPath()))).orElse(null);
        return current != null ? current : holder;
    }

    public static int maxLevel(int pointsPerLevel) {
        int level = Math.max(1, ElementalConfig.getMaxStatCap() / Math.max(1, pointsPerLevel));
        return Math.min(MAX_ENCHANTMENT_LEVEL, level);
    }

    public static int capLevel(Holder<Enchantment> holder, int level) {
        if (!isStatEnchantment(holder)) return level;
        String path = holder.unwrapKey().orElseThrow().location().getPath();
        int pointsPerLevel = path.endsWith("_resistance")
                ? ElementalConfig.getResistPerLevel()
                : ElementalConfig.getStrengthPerLevel();
        return Math.max(1, Math.min(maxLevel(pointsPerLevel), level));
    }

    public static boolean sanitizePlayer(Player player) {
        if (player == null || player.level().isClientSide()) return false;
        HolderLookup.RegistryLookup<Enchantment> lookup = lookup(player.level().registryAccess());
        if (lookup == null) return false;
        var inventory = player.getInventory();
        boolean changed = sanitizeAll(inventory.items, lookup);
        changed |= sanitizeAll(inventory.armor, lookup);
        changed |= sanitizeAll(inventory.offhand, lookup);
        changed |= sanitizeContainer(player.getEnderChestInventory(), lookup);
        return changed;
    }

    public static boolean sanitizeContainer(Container container, HolderLookup.RegistryLookup<Enchantment> lookup) {
        if (hasUnexpandedLootTable(container)) return false;
        boolean changed = false;
        int size = container.getContainerSize();
        for (int i = 0; i < size; i++) {
            ItemStack stack = container.getItem(i);
            if (stack.isEmpty()) continue;
            if (!sanitize(stack, lookup)) continue;
            container.setItem(i, stack);
            changed = true;
        }
        return changed;
    }

    private static boolean hasUnexpandedLootTable(Container container) {
        if (container instanceof RandomizableContainer randomizable) {
            return randomizable.getLootTable() != null;
        }
        if (container instanceof ContainerEntity containerEntity) {
            return containerEntity.getLootTable() != null;
        }
        return false;
    }

    public static boolean sanitizeEntity(Entity entity, HolderLookup.RegistryLookup<Enchantment> lookup) {
        boolean changed = false;
        if (entity instanceof Player player) {
            changed = sanitizePlayer(player);
        } else if (entity instanceof LivingEntity living) {
            for (ItemStack stack : living.getAllSlots()) {
                changed |= sanitize(stack, lookup);
            }
        }
        if (entity instanceof AbstractVillager villager) {
            changed |= sanitizeContainer(villager.getInventory(), lookup);
        }
        if (entity instanceof Container container) {
            changed |= sanitizeContainer(container, lookup);
        }
        if (entity instanceof ItemEntity item) {
            changed |= sanitize(item.getItem(), lookup);
        }
        if (entity instanceof ItemFrame frame) {
            changed |= sanitize(frame.getItem(), lookup);
        }
        if (entity instanceof AbstractArrow arrow) {
            changed |= sanitize(arrow.getPickupItemStackOrigin(), lookup);
        }
        return changed;
    }

    public static boolean sanitize(ItemStack stack, HolderLookup.RegistryLookup<Enchantment> lookup) {
        if (stack == null || stack.isEmpty()) return false;
        boolean changed = sanitizeComponent(stack, DataComponents.ENCHANTMENTS, lookup);
        changed |= sanitizeComponent(stack, DataComponents.STORED_ENCHANTMENTS, lookup);
        return changed;
    }

    private static boolean sanitizeAll(List<ItemStack> stacks, HolderLookup.RegistryLookup<Enchantment> lookup) {
        boolean changed = false;
        for (ItemStack stack : stacks) {
            changed |= sanitize(stack, lookup);
        }
        return changed;
    }

    private static boolean sanitizeComponent(ItemStack stack, DataComponentType<ItemEnchantments> type,
                                             HolderLookup.RegistryLookup<Enchantment> lookup) {
        ItemEnchantments current = stack.get(type);
        if (current == null || current.isEmpty()) return false;
        boolean legacy = false;
        for (Holder<Enchantment> holder : current.keySet()) {
            if (isLegacy(holder)) {
                legacy = true;
                break;
            }
        }
        if (!legacy) return false;

        ItemEnchantments.Mutable rebuilt = new ItemEnchantments.Mutable(ItemEnchantments.EMPTY);
        for (var entry : current.entrySet()) {
            Holder<Enchantment> holder = entry.getKey();
            int level = entry.getIntValue();
            if (level <= 0) continue;
            if (isLegacy(holder)) {
                holder = toCurrent(holder, lookup);
                if (isLegacy(holder)) continue;
                level = capLevel(holder, level);
            }
            if (level > rebuilt.getLevel(holder)) rebuilt.set(holder, level);
        }
        stack.set(type, rebuilt.toImmutable());
        return true;
    }
}
