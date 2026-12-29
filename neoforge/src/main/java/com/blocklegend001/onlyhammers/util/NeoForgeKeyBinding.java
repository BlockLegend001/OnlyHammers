package com.blocklegend001.onlyhammers.util;

import com.blocklegend001.onlyhammers.utils.KeyBinding;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;

import static com.blocklegend001.onlyhammers.Constants.MOD_ID;

@EventBusSubscriber(modid = MOD_ID, value = Dist.CLIENT)
public class NeoForgeKeyBinding {
    @SubscribeEvent
    public static void registerKeys(RegisterKeyMappingsEvent event) {
        event.register(KeyBinding.HAMMER_SHOW_OUTLINE_KEY);
    }
    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        KeyBinding.onClientTick(Minecraft.getInstance());
    }
}