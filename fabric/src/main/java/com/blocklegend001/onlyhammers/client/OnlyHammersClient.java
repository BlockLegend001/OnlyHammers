package com.blocklegend001.onlyhammers.client;

import com.blocklegend001.onlyhammers.utils.KeyBinding;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;

public class OnlyHammersClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        KeyMappingHelper.registerKeyMapping(KeyBinding.HAMMER_SHOW_OUTLINE_KEY);
        ClientTickEvents.END_CLIENT_TICK.register(KeyBinding::onClientTick);
    }
}