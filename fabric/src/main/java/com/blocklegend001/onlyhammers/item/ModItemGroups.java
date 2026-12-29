package com.blocklegend001.onlyhammers.item;

import com.blocklegend001.onlyhammers.Constants;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;

public class ModItemGroups {
    public static void registerTab() {
        ResourceKey<CreativeModeTab> tab = ResourceKey.create(Registries.CREATIVE_MODE_TAB, Identifier.fromNamespaceAndPath(Constants.MOD_ID, "tab"));
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, tab, FabricCreativeModeTab.builder()
                .icon(ModItems.NETHERITE_HAMMER::getDefaultInstance)
                .title(Component.translatable("creativemodetab.onlyhammers"))
                .displayItems((context, entries) -> {
                    entries.accept(ModItems.WOODEN_HAMMER);
                    entries.accept(ModItems.STONE_HAMMER);
                    entries.accept(ModItems.COPPER_HAMMER);
                    entries.accept(ModItems.IRON_HAMMER);
                    entries.accept(ModItems.LAPIS_HAMMER);
                    entries.accept(ModItems.REDSTONE_HAMMER);
                    entries.accept(ModItems.EMERALD_HAMMER);
                    entries.accept(ModItems.OBSIDIAN_HAMMER);
                    entries.accept(ModItems.GOLD_HAMMER);
                    entries.accept(ModItems.DIAMOND_HAMMER);
                    entries.accept(ModItems.NETHERITE_HAMMER);
                })
                .build()
        );
    }
}