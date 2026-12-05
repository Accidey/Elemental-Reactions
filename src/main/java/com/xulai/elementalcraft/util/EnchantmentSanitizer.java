package com.xulai.elementalcraft.util;

import com.xulai.elementalcraft.ElementalCraft;
import com.xulai.elementalcraft.enchantment.ModEnchantments;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;

public final class EnchantmentSanitizer {

    private EnchantmentSanitizer() {
    }

    public static void sanitizePlayer(Player player) {
        if (player == null || player.level().isClientSide()) return;
        HolderLookup.RegistryLookup<Enchantment> lookup = player.level().registryAccess()
                .lookup(Registries.ENCHANTMENT).orElse(null);
        if (lookup == null) return;
        var inventory = player.getInventory();
        for (ItemStack stack : inventory.items) sanitize(stack, lookup);
        for (ItemStack stack : inventory.armor) sanitize(stack, lookup);
        for (ItemStack stack : inventory.offhand) sanitize(stack, lookup);
    }

    public static void sanitize(ItemStack stack, HolderLookup.RegistryLookup<Enchantment> lookup) {
        if (stack.isEmpty()) return;
        sanitizeComponent(stack, DataComponents.ENCHANTMENTS, lookup);
        sanitizeComponent(stack, DataComponents.STORED_ENCHANTMENTS, lookup);
    }

    private static void sanitizeComponent(ItemStack stack, DataComponentType<ItemEnchantments> type,
                                          HolderLookup.RegistryLookup<Enchantment> lookup) {
        ItemEnchantments current = stack.get(type);
        if (current == null || current.isEmpty()) return;
        ItemEnchantments.Mutable rebuilt = new ItemEnchantments.Mutable(ItemEnchantments.EMPTY);
        boolean changed = false;
        for (var entry : current.entrySet()) {
            Holder<Enchantment> holder = entry.getKey();
            int level = entry.getIntValue();
            if (level <= 0) {
                changed = true;
                continue;
            }
            ResourceKey<Enchantment> key = holder.unwrapKey().orElse(null);
            if (key == null) {
                changed = true;
                continue;
            }
            Holder<Enchantment> resolved = lookup.get(migrateKey(key)).orElse(null);
            if (resolved == null) {
                changed = true;
                continue;
            }
            if (resolved != holder) changed = true;
            rebuilt.set(resolved, level);
        }
        if (changed) stack.set(type, rebuilt.toImmutable());
    }

    private static ResourceKey<Enchantment> migrateKey(ResourceKey<Enchantment> key) {
        ResourceLocation id = key.location();
        if (!id.getNamespace().equals(ElementalCraft.MODID)) return key;
        return ResourceKey.create(Registries.ENCHANTMENT,
                ResourceLocation.fromNamespaceAndPath(ModEnchantments.ENCHANTMENT_NAMESPACE, id.getPath()));
    }
}
