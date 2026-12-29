package com.blocklegend001.onlyhammers.utils;

import com.blocklegend001.onlyhammers.Constants;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

import static com.blocklegend001.onlyhammers.Constants.MOD_ID;

public class KeyBinding {
    public static final KeyMapping.Category ONLYHAMMERS_CATEGORY =
            KeyMapping.Category.register(
                    Identifier.fromNamespaceAndPath(MOD_ID, "showoutline")
            );

    public static final KeyMapping HAMMER_SHOW_OUTLINE_KEY =
            new KeyMapping(
                    "key.onlyhammers.showoutline",
                    InputConstants.Type.KEYBOARD,
                    InputConstants.KEY_O,
                    ONLYHAMMERS_CATEGORY
            );

    public static void onClientTick(Minecraft mc) {
        while (HAMMER_SHOW_OUTLINE_KEY.consumeClick()) {
            Constants.SHOW_OUTLINE_ENABLED = !Constants.SHOW_OUTLINE_ENABLED;

            if (mc.player != null) {
                mc.player.sendSystemMessage(Component.literal(
                        "Outline: " + (Constants.SHOW_OUTLINE_ENABLED ? "ON" : "OFF")
                ));
            }
        }
    }
}