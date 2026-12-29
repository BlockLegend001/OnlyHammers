package com.blocklegend001.onlyhammers.event;

import com.blocklegend001.onlyhammers.Constants;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.block.BreakBlockEvent;

@EventBusSubscriber(modid = Constants.MOD_ID)
public class ModEvents {
    @SubscribeEvent
    public static void onHammerUsage(BreakBlockEvent event) {
        if (event.getLevel() instanceof Level level) {
            HammerHandler.onBlockBreak(level, event.getPlayer(), event.getPos(), event.getState());
        }
    }
}