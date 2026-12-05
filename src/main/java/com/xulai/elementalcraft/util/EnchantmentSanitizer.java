package com.xulai.elementalcraft.util;

import com.xulai.elementalcraft.ElementalCraft;
import com.xulai.elementalcraft.enchantment.ModEnchantments;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.Map;

public final class EnchantmentSanitizer {

    private static final String LEGACY_PREFIX = ElementalCraft.MODID + ":";

    private EnchantmentSanitizer() {
    }

    public static void sanitizePlayer(Player player) {
        if (player == null || player.level().isClientSide()) return;
        for (ItemStack stack : player.getInventory().items) sanitize(stack);
        for (ItemStack stack : player.getInventory().armor) sanitize(stack);
        for (ItemStack stack : player.getInventory().offhand) sanitize(stack);
    }

    public static void sanitize(ItemStack stack) {
        if (stack.isEmpty()) return;
        migrateList(stack, "Enchantments");
        migrateList(stack, "StoredEnchantments");
        removeUnknown(stack);
    }

    private static void migrateList(ItemStack stack, String key) {
        CompoundTag tag = stack.getTag();
        if (tag == null) return;
        ListTag list = tag.getList(key, Tag.TAG_COMPOUND);
        if (list.isEmpty()) return;
        boolean changed = false;
        for (int i = 0; i < list.size(); i++) {
            CompoundTag entry = list.getCompound(i);
            String id = entry.getString("id");
            if (!id.startsWith(LEGACY_PREFIX)) continue;
            entry.putString("id", ModEnchantments.ENCHANTMENT_NAMESPACE + ":" + id.substring(LEGACY_PREFIX.length()));
            changed = true;
        }
        if (changed) tag.put(key, list);
    }

    private static void removeUnknown(ItemStack stack) {
        Map<Enchantment, Integer> enchantments = EnchantmentHelper.getEnchantments(stack);
        boolean changed = enchantments.keySet().removeIf(enchantment -> enchantment == null
                || !ForgeRegistries.ENCHANTMENTS.containsValue(enchantment));
        if (changed) EnchantmentHelper.setEnchantments(enchantments, stack);
    }
}
