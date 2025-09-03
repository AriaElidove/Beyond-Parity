package com.aetherteam.beyondparity.entity.monster.dungeon;

import com.aetherteam.aether.entity.monster.dungeon.Mimic;
import com.aetherteam.beyondparity.block.BeyondParityBlocks;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

public class SkyrootMimic extends Mimic {
    public SkyrootMimic(EntityType<? extends Mimic> type, Level level) {
        super(type, level);
    }

    @Override
    public ParticleOptions getHurtParticle() {
        return new BlockParticleOption(ParticleTypes.BLOCK, BeyondParityBlocks.SKYROOT_CHEST.get().defaultBlockState());
    }
}
