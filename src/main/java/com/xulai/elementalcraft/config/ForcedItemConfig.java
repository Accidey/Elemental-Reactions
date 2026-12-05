package com.xulai.elementalcraft.config;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.config.ModConfig;

import java.util.List;



public final class ForcedItemConfig {
    public static final ForgeConfigSpec SPEC;



    public static final ForgeConfigSpec.ConfigValue<List<? extends String>> FORCED_WEAPONS;



    public static final ForgeConfigSpec.ConfigValue<List<? extends String>> FORCED_ARMOR;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();

        builder.comment("Forced Item Attribute Configuration (Designed for modpacks, supports hot reload)",
                        "强制物品属性配置（专为整合包魔改设计，支持热重载）")
                .push("forced_items");


        builder.comment("Forced Weapon Attack Attributes", "强制武器攻击属性")
                .push("forced_weapons");

        FORCED_WEAPONS = builder
                .comment(
                        "强制武器攻击属性",
                        "Forced weapon attack attributes",
                        "格式：\"物品ID,属性ID[,强化点数]\"。",
                        "第三段可选（实验性功能）：填写后，该武器在攻击属性之外还会获得同属性强化，",
                        "强化属性跟随武器实际的攻击属性，等级换算与单件上限和 forced_armor 相同，护甲点数已满时依然叠加。",
                        "不填写时只添加攻击属性，行为与之前一致。",
                        "点数支持固定值或范围（如 100 或 50-200），范围结果按四个 chance_* 档位掷取，再四舍五入到 5 的倍数。",
                        "属性ID：fire / frost / thunder / nature",
                        "示例：",
                        "  \"minecraft:diamond_sword,fire\"            # 所有钻石剑强制赤焰攻击",
                        "  \"minecraft:netherite_sword,fire,200\"      # 下界合金剑：赤焰攻击 + 赤焰强化 200 点",
                        "  \"modid:legendary_sword,thunder,50-200\"    # 魔改神剑：雷霆攻击 + 雷霆强化 50~200 点随机",
                        "  \"minecraft:netherite_axe,frost\"           # 下界合金斧强制冰霜攻击",
                        "Format: \"ItemID,AttackID[,EnhancePoints]\".",
                        "The third field is optional (experimental): when set, the weapon also gains an enhancement of the same element.",
                        "The enhancement follows the weapon's actual attack element; level conversion and the per-piece cap match forced_armor,",
                        "and it still stacks on top of armor that is already at the cap.",
                        "Leave it empty to add the attack attribute only (previous behaviour).",
                        "Points support fixed values or ranges (e.g., 100 or 50-200); ranges are rolled from the four chance_* buckets, then rounded to the nearest 5.",
                        "Element IDs: fire / frost / thunder / nature",
                        "Examples:",
                        "  \"minecraft:diamond_sword,fire\"            # All Diamond Swords force Fire Attack",
                        "  \"minecraft:netherite_sword,fire,200\"      # Netherite Sword: Fire Attack + Fire Enhancement 200 pts",
                        "  \"modid:legendary_sword,thunder,50-200\"    # Modded Legendary Sword: Thunder Attack + Thunder Enhancement 50-200 pts",
                        "  \"minecraft:netherite_axe,frost\"           # Netherite Axe forces Frost Attack",
                        "Default: [] / 默认：[]")
                .defineListAllowEmpty("forced_weapons", List.of(), obj -> obj instanceof String);

        builder.pop();


        builder.comment("Forced Armor Enhancement + Resistance Attributes", "强制装备强化+抗性属性")
                .push("forced_armor");

        FORCED_ARMOR = builder
                .comment("",
                        "【Forced Armor Enhancement + Resistance Attributes】",
                        "【强制装备强化+抗性属性】",
                        "Format: \"ItemID,EnhanceID,EnhancePoints,ResistID,ResistPoints\"",
                        "格式：\"物品ID,强化属性,强化点数,抗性属性,抗性点数\"",
                        "Points support fixed values or ranges (e.g., 100 or 50-200). Leave attribute ID empty for none.",
                        "Range results follow the four chance_* buckets, then round to the nearest multiple of 5.",
                        "The rolled points are shared by every item of the same type.",
                        "点数支持固定值或范围（如 100 或 50-200），留空属性表示无。",
                        "范围结果按四个 chance_* 档位掷取，再四舍五入到 5 的倍数。",
                        "同一物品类型的点数只掷一次，同类型物品共用该结果。",
                        "Examples / 示例：",
                        "  \"minecraft:netherite_chestplate,fire,200,thunder,150\"   # Netherite Chest: Fire Enhance 200 + Thunder Resist 150 / 下界合金胸甲：火强化200 + 雷抗150",
                        "  \"modid:dragon_scale_helmet,nature,300,,200\"            # Dragon Helm: Nature Enhance 300 + No specific Resist Element (200 pts) / 龙鳞头盔：自然强化300 + 无属性抗性200",
                        "  \"minecraft:diamond_leggings,,150,frost,100\"            # Diamond Legs: Random Enhance (150 pts) + Frost Resist 100 / 钻石护腿：无指定强化（150点随机） + 冰抗100")
                .defineListAllowEmpty("forced_armor", List.of(), obj -> obj instanceof String);

        builder.pop();
        builder.pop();

        SPEC = builder.build();
    }




    public static void register() {
        register("elemental-forced-items.toml");
    }

    public static void register(String configPath) {
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, SPEC, configPath);
    }
}
