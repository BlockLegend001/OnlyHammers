package com.blocklegend001.onlyhammers.event;

import com.blocklegend001.onlyhammers.item.custom.Hammer;
import com.blocklegend001.onlyhammers.utils.RadiusMap;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

import java.util.HashSet;
import java.util.Set;

public class HammerHandler {
    private static final Set<BlockPos> HARVESTED_BLOCKS = new HashSet<>();

    public static void onBlockBreak(Level level, Player player, BlockPos pos, BlockState state) {
        if (!(player instanceof ServerPlayer serverPlayer)) return;

        ItemStack mainHandItem = player.getMainHandItem();
        if (!(mainHandItem.getItem() instanceof Hammer hammer)) return;
        if (state.getDestroySpeed(level, pos) == 0.0F) return;
        if (HARVESTED_BLOCKS.contains(pos)) return;

        HARVESTED_BLOCKS.add(pos);
        try {
            int radius = player.isShiftKeyDown() || player.isCrouching()
                    ? 0
                    : RadiusMap.getHammerRadius().get(mainHandItem.getItem());

            for (BlockPos targetPos : Hammer.getBlocksToBeDestroyed(radius, pos, serverPlayer)) {
                if (targetPos.equals(pos) || HARVESTED_BLOCKS.contains(targetPos)) continue;
                if (!hammer.isCorrectToolForDrops(mainHandItem, level.getBlockState(targetPos))) continue;

                HARVESTED_BLOCKS.add(targetPos);
                serverPlayer.gameMode.destroyBlock(targetPos);
                HARVESTED_BLOCKS.remove(targetPos);
            }
        } finally {
            HARVESTED_BLOCKS.remove(pos);
        }
    }
}