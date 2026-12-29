package com.blocklegend001.onlyhammers.datagen;

import com.blocklegend001.onlyhammers.Constants;
import com.blocklegend001.onlyhammers.item.ModItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;

public class ModItemModelProvider extends ModelProvider {
    public ModItemModelProvider(PackOutput output) {
        super(output, Constants.MOD_ID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        itemModel(itemModels, ModItems.WOODEN_HAMMER);
        itemModel(itemModels, ModItems.STONE_HAMMER);
        itemModel(itemModels, ModItems.COPPER_HAMMER);
        itemModel(itemModels, ModItems.IRON_HAMMER);
        itemModel(itemModels, ModItems.GOLD_HAMMER);
        itemModel(itemModels, ModItems.REDSTONE_HAMMER);
        itemModel(itemModels, ModItems.LAPIS_HAMMER);
        itemModel(itemModels, ModItems.DIAMOND_HAMMER);
        itemModel(itemModels, ModItems.EMERALD_HAMMER);
        itemModel(itemModels, ModItems.OBSIDIAN_HAMMER);
        itemModel(itemModels, ModItems.NETHERITE_HAMMER);
    }

    public void itemModel(ItemModelGenerators itemModels, Item item)
    {
        itemModels.generateFlatItem(item, ModelTemplates.FLAT_ITEM);
    }
}
