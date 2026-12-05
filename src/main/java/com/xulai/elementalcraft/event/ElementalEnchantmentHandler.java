package com.xulai.elementalcraft.event;

import com.xulai.elementalcraft.config.ElementalConfig;
import com.xulai.elementalcraft.enchantment.ModEnchantments;
import com.xulai.elementalcraft.util.ElementType;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraftforge.event.AnvilUpdateEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import java.util.Map;

public final class ElementalEnchantmentHandler {

    private ElementalEnchantmentHandler() {
    }

    @SubscribeEvent
    public static void onAnvilUpdate(AnvilUpdateEvent event) {
        ItemStack left = event.getLeft();
        ItemStack right = event.getRight();
        boolean leftBook = isElementalStatBook(left);
        boolean rightBook = isElementalStatBook(right);
        if (!leftBook && !rightBook) return;

        ItemStack base = leftBook && !rightBook ? right : left;
        ItemStack addition = leftBook && !rightBook ? left : right;
        if (base.isEmpty() || !(base.is(Items.ENCHANTED_BOOK) || base.isEnchantable())) return;
        if (!addition.is(Items.ENCHANTED_BOOK)) return;

        ItemStack result = base.copy();
        Map<Enchantment, Integer> enchantments = EnchantmentHelper.getEnchantments(result);
        Map<Enchantment, Integer> added = EnchantmentHelper.getEnchantments(addition);

        int cost = 1;
        boolean changed = false;
        boolean applicable = false;
        for (Map.Entry<Enchantment, Integer> entry : added.entrySet()) {
            Enchantment enchantment = entry.getKey();
            if (!base.is(Items.ENCHANTED_BOOK) && !enchantment.canEnchant(base)) continue;
            applicable = true;
            int current = enchantments.getOrDefault(enchantment, 0);
            int merged = entry.getValue();
            int baseline = base.is(Items.ENCHANTED_BOOK) ? Math.max(current, merged) : current;
            merged = current == merged ? merged + 1 : Math.max(merged, current);
            int level = capLevel(enchantment, merged);
            if (level <= baseline) continue;
            enchantments.put(enchantment, level);
            cost += level;
            changed = true;
        }
        if (!changed) {
            if (applicable) event.setCanceled(true);
            return;
        }

        EnchantmentHelper.setEnchantments(enchantments, result);
        String name = event.getName();
        if (name != null && !name.isBlank()) {
            result.setHoverName(Component.literal(name));
        }
        event.setOutput(result);
        event.setCost(Math.max(1, cost));
        event.setMaterialCost(1);
    }

    private static int maxLevel(int pointsPerLevel) {
        int level = Math.max(1, ElementalConfig.getMaxStatCap() / Math.max(1, pointsPerLevel));
        return Math.min(255, level);
    }

    private static int capLevel(Enchantment enchantment, int level) {
        if (!isStatEnchantment(enchantment)) return level;
        int pointsPerLevel = isResistance(enchantment)
                ? ElementalConfig.getResistPerLevel()
                : ElementalConfig.getStrengthPerLevel();
        return Math.max(1, Math.min(maxLevel(pointsPerLevel), level));
    }

    private static boolean isStatEnchantment(Enchantment enchantment) {
        if (enchantment == null) return false;
        if (enchantment == ModEnchantments.FIRE_ENHANCE.get()
                || enchantment == ModEnchantments.FROST_ENHANCE.get()
                || enchantment == ModEnchantments.THUNDER_ENHANCE.get()
                || enchantment == ModEnchantments.NATURE_ENHANCE.get()) {
            return true;
        }
        return enchantment == ModEnchantments.FIRE_RESIST.get()
                || enchantment == ModEnchantments.FROST_RESIST.get()
                || enchantment == ModEnchantments.THUNDER_RESIST.get()
                || enchantment == ModEnchantments.NATURE_RESIST.get();
    }

    private static boolean isResistance(Enchantment enchantment) {
        return enchantment == ModEnchantments.FIRE_RESIST.get()
                || enchantment == ModEnchantments.FROST_RESIST.get()
                || enchantment == ModEnchantments.THUNDER_RESIST.get()
                || enchantment == ModEnchantments.NATURE_RESIST.get();
    }

    private static boolean isElementalStatBook(ItemStack stack) {
        if (!stack.is(Items.ENCHANTED_BOOK)) return false;
        for (Enchantment enchantment : EnchantmentHelper.getEnchantments(stack).keySet()) {
            if (isStatEnchantment(enchantment)) return true;
        }
        return false;
    }
}
