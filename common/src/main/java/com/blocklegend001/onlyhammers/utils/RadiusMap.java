package com.blocklegend001.onlyhammers.utils;

import com.blocklegend001.onlyhammers.config.ModConfigs;
import com.blocklegend001.onlyhammers.item.ModItems;
import net.minecraft.world.item.Item;

import java.util.Map;

public class RadiusMap {

    public static Map<Item, Integer> excavatorRadius = null;

    public static Map<Item, Integer> getHammerRadius() {
        if (excavatorRadius == null) {
            excavatorRadius = Map.ofEntries(
                    Map.entry(ModItems.WOODEN_HAMMER, ModConfigs.radiusWoodenHammer),
                    Map.entry(ModItems.STONE_HAMMER, ModConfigs.radiusStoneHammer),
                    Map.entry(ModItems.COPPER_HAMMER, ModConfigs.radiusCopperHammer),
                    Map.entry(ModItems.IRON_HAMMER, ModConfigs.radiusIronHammer),
                    Map.entry(ModItems.GOLD_HAMMER, ModConfigs.radiusGoldHammer),
                    Map.entry(ModItems.LAPIS_HAMMER, ModConfigs.radiusLapisHammer),
                    Map.entry(ModItems.REDSTONE_HAMMER, ModConfigs.radiusRedstoneHammer),
                    Map.entry(ModItems.OBSIDIAN_HAMMER, ModConfigs.radiusObsidianHammer),
                    Map.entry(ModItems.DIAMOND_HAMMER, ModConfigs.radiusDiamondHammer),
                    Map.entry(ModItems.EMERALD_HAMMER, ModConfigs.radiusEmeraldHammer),
                    Map.entry(ModItems.NETHERITE_HAMMER, ModConfigs.radiusNetheriteHammer)
            );
        }
        return excavatorRadius;
    }
}