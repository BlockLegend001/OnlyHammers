package com.blocklegend001.onlyhammers;

import com.blocklegend001.onlyhammers.config.ModConfigs;
import com.blocklegend001.onlyhammers.item.ModItemGroups;
import com.blocklegend001.onlyhammers.item.ModItemRegistry;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(Constants.MOD_ID)
public class OnlyHammers {

    public OnlyHammers(IEventBus eventBus) {
        CommonClass.init();
        ModConfigs.loadConfig();
        ModItemRegistry.ITEMS.register(eventBus);
        ModItemGroups.TABS.register(eventBus);
    }
}