package com.blocklegend001.onlyhammers.item;

import com.blocklegend001.onlyhammers.config.ModConfigs;
import com.blocklegend001.onlyhammers.utils.ModTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.level.block.Block;

public class ModToolMaterials {

    public static final ToolMaterial WOODEN_HAMMER = material(
            BlockTags.INCORRECT_FOR_WOODEN_TOOL,
            ModConfigs.DurabilityWoodenHammer,
            2,
            0.0F,
            15,
            ItemTags.WOODEN_TOOL_MATERIALS
    );

    public static final ToolMaterial STONE_HAMMER = material(
            BlockTags.INCORRECT_FOR_STONE_TOOL,
            ModConfigs.DurabilityStoneHammer,
            4,
            1.0F,
            5,
            ItemTags.STONE_TOOL_MATERIALS
    );

    public static final ToolMaterial COPPER_HAMMER = material(
            BlockTags.INCORRECT_FOR_COPPER_TOOL,
            ModConfigs.DurabilityCopperHammer,
            5,
            1.0F,
            13,
            ItemTags.COPPER_TOOL_MATERIALS
    );

    public static final ToolMaterial IRON_HAMMER = material(
            BlockTags.INCORRECT_FOR_IRON_TOOL,
            ModConfigs.DurabilityIronHammer,
            6,
            2.0F,
            14,
            ItemTags.IRON_TOOL_MATERIALS
    );

    public static final ToolMaterial GOLD_HAMMER = material(
            BlockTags.INCORRECT_FOR_GOLD_TOOL,
            ModConfigs.DurabilityGoldHammer,
            12,
            0.0F,
            22,
            ItemTags.GOLD_TOOL_MATERIALS
    );

    public static final ToolMaterial LAPIS_HAMMER = material(
            BlockTags.INCORRECT_FOR_IRON_TOOL,
            ModConfigs.DurabilityLapisHammer,
            6,
            2.0F,
            14,
            ModTags.Items.LAPIS_HAMMERS_REPAIRS
    );

    public static final ToolMaterial REDSTONE_HAMMER = material(
            BlockTags.INCORRECT_FOR_IRON_TOOL,
            ModConfigs.DurabilityRedstoneHammer,
            6,
            2.0F,
            14,
            ModTags.Items.REDSTONE_HAMMERS_REPAIRS
    );

    public static final ToolMaterial DIAMOND_HAMMER = material(
            BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
            ModConfigs.DurabilityDiamondHammer,
            8,
            3.0F,
            10,
            ItemTags.DIAMOND_TOOL_MATERIALS
    );

    public static final ToolMaterial EMERALD_HAMMER = material(
            BlockTags.INCORRECT_FOR_NETHERITE_TOOL,
            ModConfigs.DurabilityEmeraldHammer,
            9,
            4.0F,
            15,
            ModTags.Items.EMERALD_HAMMERS_REPAIRS
    );

    public static final ToolMaterial OBSIDIAN_HAMMER = material(
            BlockTags.INCORRECT_FOR_NETHERITE_TOOL,
            ModConfigs.DurabilityObsidianHammer,
            9,
            4.0F,
            10,
            ModTags.Items.OBSIDIAN_HAMMERS_REPAIRS
    );

    public static final ToolMaterial NETHERITE_HAMMER = material(
            BlockTags.INCORRECT_FOR_NETHERITE_TOOL,
            ModConfigs.DurabilityNetheriteHammer,
            9,
            4.0F,
            15,
            ItemTags.NETHERITE_TOOL_MATERIALS
    );

    private static ToolMaterial material(TagKey<Block> incorrectBlocksForDrops, int durability,
                                         float speed, float attackDamageBonus, int enchantability, TagKey<Item> repairItems) {
        return new ToolMaterial(incorrectBlocksForDrops, durability, speed,
                attackDamageBonus, enchantability, repairItems);
    }
}
