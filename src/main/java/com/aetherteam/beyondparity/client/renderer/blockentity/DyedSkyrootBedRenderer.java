package com.aetherteam.beyondparity.client.renderer.blockentity;

import com.aetherteam.beyondparity.AetherBeyondParity;
import com.aetherteam.beyondparity.blockentity.BeyondParityBlockEntityTypes;
import com.aetherteam.beyondparity.blockentity.DyedSkyrootBedBlockEntity;
import com.aetherteam.beyondparity.client.renderer.BeyondParityModelLayers;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BrightnessCombiner;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.DoubleBlockCombiner;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BedPart;

import java.util.Arrays;
import java.util.Comparator;

public class DyedSkyrootBedRenderer implements BlockEntityRenderer<DyedSkyrootBedBlockEntity> {
    public static final ResourceLocation[] BED_TEXTURES = Arrays.stream(DyeColor.values()).sorted(Comparator.comparingInt(DyeColor::getId)).map((dyeColor) -> ResourceLocation.fromNamespaceAndPath(AetherBeyondParity.MODID, "textures/entity/tiles/bed/" + dyeColor.getName() + ".png")).toArray(ResourceLocation[]::new);;
    private final ModelPart headRoot;
    private final ModelPart footRoot;

    public DyedSkyrootBedRenderer(BlockEntityRendererProvider.Context context) {
        this.headRoot = context.bakeLayer(BeyondParityModelLayers.DYED_SKYROOT_BED_HEAD);
        this.footRoot = context.bakeLayer(BeyondParityModelLayers.DYED_SKYROOT_BED_FOOT);
    }

    @Override
    public void render(DyedSkyrootBedBlockEntity blockEntity, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, int packedOverlay) {
        Level level = blockEntity.getLevel();
        if (level != null) {
            BlockState blockstate = blockEntity.getBlockState();
            DoubleBlockCombiner.NeighborCombineResult<? extends DyedSkyrootBedBlockEntity> neighborCombine = DoubleBlockCombiner.combineWithNeigbour(BeyondParityBlockEntityTypes.DYED_SKYROOT_BED.get(), BedBlock::getBlockType, BedBlock::getConnectedDirection, ChestBlock.FACING, blockstate, level, blockEntity.getBlockPos(), (levelAccessor, blockPos) -> false);
            int i = neighborCombine.apply(new BrightnessCombiner<>()).get(packedLight);
            this.renderPiece(poseStack, bufferSource, blockstate.getValue(BedBlock.PART) == BedPart.HEAD ? this.headRoot : this.footRoot, blockstate.getValue(BedBlock.FACING), i, packedOverlay, false, blockEntity.getColor());
        } else {
            this.renderPiece(poseStack, bufferSource, this.headRoot, Direction.SOUTH, packedLight, packedOverlay, false, blockEntity.getColor());
            this.renderPiece(poseStack, bufferSource, this.footRoot, Direction.SOUTH, packedLight, packedOverlay, true, blockEntity.getColor());
        }
    }

    private void renderPiece(PoseStack poseStack, MultiBufferSource buffer, ModelPart model, Direction direction, int packedLight, int packedOverlay, boolean foot, DyeColor color) {
        poseStack.pushPose();
        poseStack.translate(0.0, 0.5625, foot ? -1.0 : 0.0);
        poseStack.mulPose(Axis.XP.rotationDegrees(90.0F));
        poseStack.translate(0.5, 0.5, 0.5);
        poseStack.mulPose(Axis.ZP.rotationDegrees(180.0F + direction.toYRot()));
        poseStack.translate(-0.5, -0.5, -0.5);
        VertexConsumer vertexconsumer = buffer.getBuffer(RenderType.entitySolid(BED_TEXTURES[color.getId()]));
        model.render(poseStack, vertexconsumer, packedLight, packedOverlay);
        poseStack.popPose();
    }
}
