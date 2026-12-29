package com.blocklegend001.onlyhammers.item;

import com.blocklegend001.onlyhammers.Constants;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItemRegistry {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Constants.MOD_ID);

    public static final DeferredItem<Item> WOODEN_HAMMER = ITEMS.register("wooden_hammer", () -> ModItems.WOODEN_HAMMER);
    public static final DeferredItem<Item> STONE_HAMMER = ITEMS.register("stone_hammer", () -> ModItems.STONE_HAMMER);
    public static final DeferredItem<Item> COPPER_HAMMER = ITEMS.register("copper_hammer", () -> ModItems.COPPER_HAMMER);
    public static final DeferredItem<Item> GOLD_HAMMER = ITEMS.register("gold_hammer", () -> ModItems.GOLD_HAMMER);
    public static final DeferredItem<Item> IRON_HAMMER = ITEMS.register("iron_hammer", () -> ModItems.IRON_HAMMER);
    public static final DeferredItem<Item> LAPIS_HAMMER = ITEMS.register("lapis_hammer", () -> ModItems.LAPIS_HAMMER);
    public static final DeferredItem<Item> REDSTONE_HAMMER = ITEMS.register("redstone_hammer", () -> ModItems.REDSTONE_HAMMER);
    public static final DeferredItem<Item> DIAMOND_HAMMER = ITEMS.register("diamond_hammer", () -> ModItems.DIAMOND_HAMMER);
    public static final DeferredItem<Item> EMERALD_HAMMER = ITEMS.register("emerald_hammer", () -> ModItems.EMERALD_HAMMER);
    public static final DeferredItem<Item> OBSIDIAN_HAMMER = ITEMS.register("obsidian_hammer", () -> ModItems.OBSIDIAN_HAMMER);
    public static final DeferredItem<Item> NETHERITE_HAMMER = ITEMS.register("netherite_hammer", () -> ModItems.NETHERITE_HAMMER);
}