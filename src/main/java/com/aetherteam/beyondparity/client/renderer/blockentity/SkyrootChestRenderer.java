package com.aetherteam.beyondparity.client.renderer.blockentity;

import com.aetherteam.beyondparity.blockentity.SkyrootTrappedChestBlockEntity;
import com.aetherteam.beyondparity.client.BeyondParityAtlases;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.ChestRenderer;
import net.minecraft.client.resources.model.Material;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.LidBlockEntity;
import net.minecraft.world.level.block.state.properties.ChestType;

public class SkyrootChestRenderer<T extends BlockEntity & LidBlockEntity> extends ChestRenderer<T> {
	public SkyrootChestRenderer(BlockEntityRendererProvider.Context context) {
		super(context);
	}

	@Override
	protected Material getMaterial(T blockEntity, ChestType chestType) {
		if (blockEntity instanceof SkyrootTrappedChestBlockEntity) {
			return switch (chestType) {
				case LEFT -> BeyondParityAtlases.SKYROOT_TRAPPED_CHEST_LEFT_MATERIAL;
				case RIGHT -> BeyondParityAtlases.SKYROOT_TRAPPED_CHEST_RIGHT_MATERIAL;
				case SINGLE -> BeyondParityAtlases.SKYROOT_TRAPPED_CHEST_MATERIAL;
			};
		} else {
			return switch (chestType) {
				case LEFT -> BeyondParityAtlases.SKYROOT_CHEST_LEFT_MATERIAL;
				case RIGHT -> BeyondParityAtlases.SKYROOT_CHEST_RIGHT_MATERIAL;
				case SINGLE -> BeyondParityAtlases.SKYROOT_CHEST_MATERIAL;
			};
		}
	}
}