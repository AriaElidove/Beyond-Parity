package com.aetherteam.beyondparity.block.utility;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.PressurePlateBlock;
import net.minecraft.world.level.block.state.properties.BlockSetType;

public class ZanitePressurePlateBlock extends PressurePlateBlock {
    public ZanitePressurePlateBlock(BlockSetType blockSetType, Properties properties) {
        super(blockSetType, properties);
    }

    @Override
    protected int getSignalStrength(Level level, BlockPos pos) {
        Class<? extends Entity> oclass = Player.class;
        return getEntityCount(level, TOUCH_AABB.move(pos), oclass) > 0 ? 15 : 0;
    }
}
