package com.xulai.elementalcraft.event;

import com.xulai.elementalcraft.config.ElementalConfig;
import com.xulai.elementalcraft.enchantment.ModEnchantments;
import com.xulai.elementalcraft.util.ElementType;
import com.xulai.elementalcraft.util.EnchantmentSanitizer;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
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
import java.util.function.Predicate;

public final class ElementalEnchantmentHandler {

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
        ItemStack left = event.getLeft();
        ItemStack right = event.getRight();
        boolean leftBook = isElementalStatBook(left);
        boolean rightBook = isElementalStatBook(right);
        if (!leftBook && !rightBook) return;

        ItemStack base = leftBook && !rightBook ? right : left;
        ItemStack addition = leftBook && !rightBook ? left : right;
        if (base.isEmpty() || !EnchantmentHelper.canStoreEnchantments(base)) return;
        if (!addition.has(DataComponents.STORED_ENCHANTMENTS)) return;

        HolderLookup.RegistryLookup<Enchantment> lookup = EnchantmentSanitizer.lookup(event.getPlayer().registryAccess());
        if (lookup == null) return;

        ItemStack result = base.copy();
        EnchantmentSanitizer.sanitize(result, lookup);
        DataComponentType<ItemEnchantments> componentType = EnchantmentHelper.getComponentType(result);
        ItemEnchantments.Mutable enchantments = new ItemEnchantments.Mutable(
                EnchantmentHelper.getEnchantmentsForCrafting(result));
        ItemEnchantments added = EnchantmentHelper.getEnchantmentsForCrafting(addition);

        int cost = 1;
        boolean changed = false;
        boolean applicable = false;
        for (var entry : added.entrySet()) {
            Holder<Enchantment> holder = EnchantmentSanitizer.toCurrent(entry.getKey(), lookup);
            if (!base.supportsEnchantment(holder)) continue;
            applicable = true;
            int current = enchantments.getLevel(holder);
            int merged = entry.getIntValue();
            int baseline = base.is(Items.ENCHANTED_BOOK) ? Math.max(current, merged) : current;
            merged = current == merged ? merged + 1 : Math.max(merged, current);
            int level = EnchantmentSanitizer.capLevel(holder, merged);
            if (level <= baseline) continue;
            enchantments.set(holder, level);
            cost += level;
            changed = true;
        }
        if (!changed) {
            if (applicable) event.setCanceled(true);
            return;
        }

        result.set(componentType, enchantments.toImmutable());
        String name = event.getName();
        if (name != null && !name.isBlank()) {
            result.set(DataComponents.CUSTOM_NAME, Component.literal(name));
        }
        event.setOutput(result);
        event.setCost(Math.max(1, cost));
        event.setMaterialCost(1);
    }

    private static void replaceElementalBooks(BuildCreativeModeTabContentsEvent event,
                                              CreativeModeTab.TabVisibility visibility,
                                              Collection<ItemStack> entries) {
        for (ItemStack stack : List.copyOf(entries)) {
            if (isManagedBook(stack)) {
                event.remove(stack, visibility);
            }
        }
        int enhanceLevel = EnchantmentSanitizer.maxLevel(ElementalConfig.getStrengthPerLevel());
        int resistLevel = EnchantmentSanitizer.maxLevel(ElementalConfig.getResistPerLevel());
        for (ElementType type : ElementType.values()) {
            if (type == ElementType.NONE) continue;
            ItemStack enhanceBook = createBook(getEnhancementEnchantment(type), enhanceLevel);
            if (!enhanceBook.isEmpty()) event.accept(enhanceBook, visibility);
            ItemStack resistBook = createBook(getResistanceEnchantment(type), resistLevel);
            if (!resistBook.isEmpty()) event.accept(resistBook, visibility);
        }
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
        return bookMatches(stack, EnchantmentSanitizer::isStatEnchantment);
    }

    private static boolean isManagedBook(ItemStack stack) {
        return bookMatches(stack, holder ->
                EnchantmentSanitizer.isLegacy(holder) || EnchantmentSanitizer.isStatEnchantment(holder));
    }

    private static boolean bookMatches(ItemStack stack, Predicate<Holder<Enchantment>> filter) {
        if (!stack.is(Items.ENCHANTED_BOOK)) return false;
        ItemEnchantments enchantments = stack.getOrDefault(DataComponents.STORED_ENCHANTMENTS, ItemEnchantments.EMPTY);
        for (Holder<Enchantment> holder : enchantments.keySet()) {
            if (filter.test(holder)) return true;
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
