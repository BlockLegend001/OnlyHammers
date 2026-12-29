package com.blocklegend001.onlyhammers;

import com.blocklegend001.onlyhammers.config.ModConfigs;
import com.blocklegend001.onlyhammers.event.HammerHandler;
import com.blocklegend001.onlyhammers.item.ModItemGroups;
import com.blocklegend001.onlyhammers.item.ModItemRegistry;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;

public class OnlyHammers implements ModInitializer {

    @Override
    public void onInitialize() {
        CommonClass.init();
        ModConfigs.loadConfig();
        ModItemRegistry.registerItems();
        ModItemGroups.registerTab();

        PlayerBlockBreakEvents.BEFORE.register((level, player, pos, state, blockEntity) -> {
            HammerHandler.onBlockBreak(level, player, pos, state);
            return true;
        });
    }
}