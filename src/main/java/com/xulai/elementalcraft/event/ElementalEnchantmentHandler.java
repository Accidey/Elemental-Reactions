package com.xulai.elementalcraft.event;

import com.xulai.elementalcraft.ElementalCraft;
import com.xulai.elementalcraft.config.ElementalConfig;
import com.xulai.elementalcraft.enchantment.ModEnchantments;
import com.xulai.elementalcraft.util.ElementType;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.neoforged.neoforge.event.AnvilUpdateEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

import java.util.Collection;
import java.util.List;

public final class ElementalEnchantmentHandler {
    private static final int MAX_ENCHANTMENT_LEVEL = 255;

    private ElementalEnchantmentHandler() {
    }

    public static void onBuildCreativeTab(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            replaceElementalBooks(event, CreativeModeTab.TabVisibility.PARENT_TAB_ONLY, event.getParentEntries());
        } else if (event.getTabKey() == CreativeModeTabs.SEARCH) {
            replaceElementalBooks(event, CreativeModeTab.TabVisibility.SEARCH_TAB_ONLY, event.getSearchEntries());
        }
    }

    public static void onAnvilUpdate(AnvilUpdateEvent event) {
        ItemStack output = event.getOutput();
        if (output.isEmpty()) return;
        ItemStack limited = limitElementalLevels(output);
        if (limited != output) {
            event.setOutput(limited);
        }
    }

    private static ItemStack limitElementalLevels(ItemStack stack) {
        DataComponentType<ItemEnchantments> componentType = EnchantmentHelper.getComponentType(stack);
        ItemEnchantments enchantments = stack.getOrDefault(componentType, ItemEnchantments.EMPTY);
        ItemEnchantments.Mutable mutable = null;
        for (var entry : enchantments.entrySet()) {
            int capped = clampElementalLevel(entry.getKey(), entry.getIntValue());
            if (capped != entry.getIntValue()) {
                if (mutable == null) mutable = new ItemEnchantments.Mutable(enchantments);
                mutable.set(entry.getKey(), capped);
            }
        }
        if (mutable == null) return stack;
        ItemStack result = stack.copy();
        result.set(componentType, mutable.toImmutable());
        return result;
    }

    private static void replaceElementalBooks(BuildCreativeModeTabContentsEvent event,
                                              CreativeModeTab.TabVisibility visibility,
                                              Collection<ItemStack> entries) {
        for (ItemStack stack : List.copyOf(entries)) {
            if (isElementalStatBook(stack)) {
                event.remove(stack, visibility);
            }
        }
        int enhanceLevel = configuredLevel(ElementalConfig.getStrengthPerLevel());
        int resistLevel = configuredLevel(ElementalConfig.getResistPerLevel());
        for (ElementType type : ElementType.values()) {
            if (type == ElementType.NONE) continue;
            ItemStack enhanceBook = createBook(getEnhancementEnchantment(type), enhanceLevel);
            if (!enhanceBook.isEmpty()) event.accept(enhanceBook, visibility);
            ItemStack resistBook = createBook(getResistanceEnchantment(type), resistLevel);
            if (!resistBook.isEmpty()) event.accept(resistBook, visibility);
        }
    }

    private static int configuredLevel(int perLevel) {
        int cap = ElementalConfig.getMaxStatCap();
        int level = Math.max(1, cap / Math.max(1, perLevel));
        return Math.min(MAX_ENCHANTMENT_LEVEL, level);
    }

    private static int clampElementalLevel(Holder<Enchantment> holder, int level) {
        Identifier id = holder.unwrapKey().map(key -> key.identifier()).orElse(null);
        if (id == null || !id.getNamespace().equals(ElementalCraft.MODID)) return level;
        String path = id.getPath();
        int max;
        if (path.endsWith("_enhancement")) {
            max = configuredLevel(ElementalConfig.getStrengthPerLevel());
        } else if (path.endsWith("_resistance")) {
            max = configuredLevel(ElementalConfig.getResistPerLevel());
        } else {
            return level;
        }
        return Math.max(1, Math.min(max, level));
    }

    private static ItemStack createBook(Holder<Enchantment> enchantment, int level) {
        if (enchantment == null) return ItemStack.EMPTY;
        ItemStack book = new ItemStack(Items.ENCHANTED_BOOK);
        ItemEnchantments.Mutable mutable = new ItemEnchantments.Mutable(ItemEnchantments.EMPTY);
        mutable.set(enchantment, level);
        book.set(DataComponents.STORED_ENCHANTMENTS, mutable.toImmutable());
        return book;
    }

    private static boolean isElementalStatBook(ItemStack stack) {
        if (!stack.is(Items.ENCHANTED_BOOK)) return false;
        ItemEnchantments enchantments = stack.getOrDefault(DataComponents.STORED_ENCHANTMENTS, ItemEnchantments.EMPTY);
        for (Holder<Enchantment> holder : enchantments.keySet()) {
            Identifier id = holder.unwrapKey().map(key -> key.identifier()).orElse(null);
            if (id == null || !id.getNamespace().equals(ElementalCraft.MODID)) continue;
            if (id.getPath().endsWith("_enhancement") || id.getPath().endsWith("_resistance")) return true;
        }
        return false;
    }

    private static Holder<Enchantment> getEnhancementEnchantment(ElementType type) {
        if (type == null) return null;
        return switch (type) {
            case FIRE -> ModEnchantments.FIRE_ENHANCE.get();
            case NATURE -> ModEnchantments.NATURE_ENHANCE.get();
            case FROST -> ModEnchantments.FROST_ENHANCE.get();
            case THUNDER -> ModEnchantments.THUNDER_ENHANCE.get();
            default -> null;
        };
    }

    private static Holder<Enchantment> getResistanceEnchantment(ElementType type) {
        if (type == null) return null;
        return switch (type) {
            case FIRE -> ModEnchantments.FIRE_RESIST.get();
            case NATURE -> ModEnchantments.NATURE_RESIST.get();
            case FROST -> ModEnchantments.FROST_RESIST.get();
            case THUNDER -> ModEnchantments.THUNDER_RESIST.get();
            default -> null;
        };
    }
}