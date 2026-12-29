package com.blocklegend001.onlyhammers.item;

import com.blocklegend001.onlyhammers.Constants;
import com.blocklegend001.onlyhammers.item.custom.Hammer;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class ModItems {

    public static final Hammer WOODEN_HAMMER = new Hammer(ModToolMaterials.WOODEN_HAMMER, 1F, -3.3F,
            new Item.Properties().setId(key("wooden_hammer")));

    public static final Hammer STONE_HAMMER = new Hammer(ModToolMaterials.STONE_HAMMER, 1F, -3.3F,
            new Item.Properties().setId(key("stone_hammer")));

    public static final Hammer COPPER_HAMMER = new Hammer(ModToolMaterials.COPPER_HAMMER, 1F, -3.3F,
            new Item.Properties().setId(key("copper_hammer")));

    public static final Hammer IRON_HAMMER = new Hammer(ModToolMaterials.IRON_HAMMER, 1F, -3.3F,
            new Item.Properties().setId(key("iron_hammer")));

    public static final Hammer GOLD_HAMMER = new Hammer(ModToolMaterials.GOLD_HAMMER, 1F, -3.3F,
            new Item.Properties().setId(key("gold_hammer")));

    public static final Hammer LAPIS_HAMMER = new Hammer(ModToolMaterials.LAPIS_HAMMER, 1F, -3.3F,
            new Item.Properties().setId(key("lapis_hammer")));

    public static final Hammer REDSTONE_HAMMER = new Hammer(ModToolMaterials.REDSTONE_HAMMER, 1F, -3.3F,
            new Item.Properties().setId(key("redstone_hammer")));

    public static final Hammer DIAMOND_HAMMER = new Hammer(ModToolMaterials.DIAMOND_HAMMER, 1F, -3.3F,
            new Item.Properties().setId(key("diamond_hammer")));

    public static final Hammer EMERALD_HAMMER = new Hammer(ModToolMaterials.EMERALD_HAMMER, 1F, -3.3F,
            new Item.Properties().setId(key("emerald_hammer")));

    public static final Hammer OBSIDIAN_HAMMER = new Hammer(ModToolMaterials.OBSIDIAN_HAMMER, 1F, -3.3F,
            new Item.Properties().fireResistant().setId(key("obsidian_hammer")));

    public static final Hammer NETHERITE_HAMMER = new Hammer(ModToolMaterials.NETHERITE_HAMMER, 1F, -3.3F,
            new Item.Properties().fireResistant().setId(key("netherite_hammer")));

    private static ResourceKey<Item> key(String name) {
        return ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name));
    }
}
