package com.blocklegend001.onlyhammers.item;

import com.blocklegend001.onlyhammers.Constants;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

public class ModItemRegistry {
    public static void registerItems() {
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(Constants.MOD_ID, "wooden_hammer"), ModItems.WOODEN_HAMMER);
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(Constants.MOD_ID, "stone_hammer"), ModItems.STONE_HAMMER);
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(Constants.MOD_ID, "copper_hammer"), ModItems.COPPER_HAMMER);
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(Constants.MOD_ID, "lapis_hammer"), ModItems.LAPIS_HAMMER);
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(Constants.MOD_ID, "redstone_hammer"), ModItems.REDSTONE_HAMMER);
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(Constants.MOD_ID, "emerald_hammer"), ModItems.EMERALD_HAMMER);
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(Constants.MOD_ID, "obsidian_hammer"), ModItems.OBSIDIAN_HAMMER);
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(Constants.MOD_ID, "gold_hammer"), ModItems.GOLD_HAMMER);
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(Constants.MOD_ID, "iron_hammer"), ModItems.IRON_HAMMER);
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(Constants.MOD_ID, "diamond_hammer"), ModItems.DIAMOND_HAMMER);
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(Constants.MOD_ID, "netherite_hammer"), ModItems.NETHERITE_HAMMER);
    }
}