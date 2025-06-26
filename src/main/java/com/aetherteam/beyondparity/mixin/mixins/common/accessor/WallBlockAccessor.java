package com.aetherteam.beyondparity.mixin.mixins.common.accessor;

import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.Map;

@Mixin(WallBlock.class)
public interface WallBlockAccessor {
    @Accessor("shapeByIndex")
    Map<BlockState, VoxelShape> aether_beyond_parity$getShapeByIndex();

    @Mutable
    @Accessor("shapeByIndex")
    void aether_beyond_parity$setShapeByIndex(Map<BlockState, VoxelShape> shapeByIndex);

    @Accessor("collisionShapeByIndex")
    Map<BlockState, VoxelShape> aether_beyond_parity$getCollisionShapeByIndex();

    @Mutable
    @Accessor("collisionShapeByIndex")
    void aether_beyond_parity$setCollisionShapeByIndex(Map<BlockState, VoxelShape> collisionShapeByIndex);
}
