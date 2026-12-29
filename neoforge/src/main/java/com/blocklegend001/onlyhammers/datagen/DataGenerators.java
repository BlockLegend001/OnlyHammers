package com.blocklegend001.onlyhammers.datagen;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

import static com.blocklegend001.onlyhammers.Constants.MOD_ID;

@EventBusSubscriber(modid = MOD_ID)
public class DataGenerators {
    @SubscribeEvent
    public static void onGatherRegistryEntries(GatherDataRegistryEntriesEvent event) {
        event.recipe(ModRecipeProvider::new);
    }

    @SubscribeEvent
    public static void onGatherData(GatherDataEvent.Client event) {
        event.addProvider(output -> new ModBlockTagGenerator(output, event.registries()));
        event.addProvider(output -> new ModItemTagGenerator(output, event.registries()));
        event.addProvider(ModItemModelProvider::new);
    }
}