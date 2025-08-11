package com.aetherteam.beyondparity.data.providers;

import com.aetherteam.aether.Aether;
import com.aetherteam.aether.block.AetherBlockStateProperties;
import com.aetherteam.aether.block.AetherBlocks;
import com.aetherteam.aether.block.miscellaneous.FacingPillarBlock;
import com.aetherteam.aether.data.providers.AetherBlockStateProvider;
import com.aetherteam.beyondparity.block.BeyondParityBlocks;
import com.aetherteam.beyondparity.block.utility.AmbrosiumCampfireBlock;
import net.minecraft.core.Direction;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.properties.AttachFace;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public abstract class BeyondParityBlockStateProvider extends AetherBlockStateProvider {
    public BeyondParityBlockStateProvider(PackOutput output, String id, ExistingFileHelper helper) {
        super(output, id, helper);
    }

    public void enchantedVanillaGrass(Block block, Block grassBlock, Block dirtBlock) {
        ModelFile grass = this.cubeBottomTop(this.name(block),
                this.extend(this.texture(this.name(block), "natural/"), "_side"),
                this.mcLoc("block/" + this.name(dirtBlock)),
                this.extend(this.texture(this.name(block), "natural/"), "_top"));
        ModelFile grassSnowed = this.cubeBottomTop(this.name(block) + "_snow",
                this.extend(this.mcLoc("block/" + this.name(grassBlock)), "_snow"),
                this.mcLoc("block/" + this.name(dirtBlock)),
                this.extend(this.texture(this.name(block), "natural/"), "_top"));
        this.getVariantBuilder(block).forAllStatesExcept(state -> {
            boolean snowy = state.getValue(SnowyDirtBlock.SNOWY);
            return ConfiguredModel.allYRotations(snowy ? grassSnowed : grass, 0, false);
        }, AetherBlockStateProperties.DOUBLE_DROPS);
    }

    public void skyrootCraftingTable(Block block, Block baseBlock, String location, String modid) {
        ResourceLocation baseTexture = ResourceLocation.fromNamespaceAndPath(modid, "block/" + location + this.name(baseBlock));
        ModelFile workbench = this.models().cube(this.name(block),
                        baseTexture,
                        this.extend(this.texture(this.name(block), "utility/"), "_top"),
                        this.extend(this.texture(this.name(block), "utility/"), "_front"),
                        this.extend(this.texture(this.name(block), "utility/"), "_side"),
                        this.extend(this.texture(this.name(block), "utility/"), "_front"),
                        this.extend(this.texture(this.name(block), "utility/"), "_side"))
                .texture("particle", this.extend(this.texture(this.name(block), "utility/"), "_front"));
        this.getVariantBuilder(block).partialState().addModels(new ConfiguredModel(workbench));
    }

    public void furnace(Block block) {
        String blockName = this.name(block);
        ResourceLocation side = this.extend(this.texture(this.name(block), "utility/"), "_side");
        ResourceLocation front_on =  this.extend(this.texture(this.name(block), "utility/"), "_front_on");
        ResourceLocation front =  this.extend(this.texture(this.name(block), "utility/"), "_front");
        ResourceLocation top = this.extend(this.texture(this.name(block), "utility/"), "_top");
        ModelFile normal = this.models().orientable(blockName, side, front, top);
        ModelFile lit = this.models().orientable(blockName + "_on", side, front_on, top);
        this.getVariantBuilder(block).forAllStatesExcept((state) -> {
            Direction direction = state.getValue(AbstractFurnaceBlock.FACING);
            if (state.getValue(AbstractFurnaceBlock.LIT))
                switch (direction) {
                    case NORTH -> {
                        return ConfiguredModel.builder().modelFile(lit).build();
                    }
                    case SOUTH -> {
                        return ConfiguredModel.builder().modelFile(lit).rotationY(180).build();
                    }
                    case WEST -> {
                        return ConfiguredModel.builder().modelFile(lit).rotationY(270).build();
                    }
                    case EAST -> {
                        return ConfiguredModel.builder().modelFile(lit).rotationY(90).build();
                    }
                }
            else
                switch (direction) {
                    case NORTH -> {
                        return ConfiguredModel.builder().modelFile(normal).build();
                    }
                    case SOUTH -> {
                        return ConfiguredModel.builder().modelFile(normal).rotationY(180).build();
                    }
                    case WEST -> {
                        return ConfiguredModel.builder().modelFile(normal).rotationY(270).build();
                    }
                    case EAST -> {
                        return ConfiguredModel.builder().modelFile(normal).rotationY(90).build();
                    }
                }
            return ConfiguredModel.builder().build();
        });
    }

    public void holystonePillar(FacingPillarBlock block) {
        ResourceLocation side = this.texture(this.name(block), "construction/");
        if (block == BeyondParityBlocks.HOLYSTONE_HEADSTONE.get()) {
            side = ResourceLocation.fromNamespaceAndPath(Aether.MODID, "block/construction/" + this.name(AetherBlocks.HOLYSTONE_BRICKS.get()));
        }
        ResourceLocation end = this.extend(this.texture(this.name(block), "construction/"), "_top");
        ModelFile vertical = this.models().cubeColumn(this.name(block), side, end);
        ModelFile horizontal = this.models().cubeColumnHorizontal(this.name(block) + "_horizontal", side, end);
        this.getVariantBuilder(block)
                .partialState().with(FacingPillarBlock.FACING, Direction.DOWN).modelForState().modelFile(vertical).rotationX(180).addModel()
                .partialState().with(FacingPillarBlock.FACING, Direction.EAST).modelForState().modelFile(horizontal).rotationX(90).rotationY(90).addModel()
                .partialState().with(FacingPillarBlock.FACING, Direction.NORTH).modelForState().modelFile(horizontal).rotationX(90).addModel()
                .partialState().with(FacingPillarBlock.FACING, Direction.SOUTH).modelForState().modelFile(horizontal).rotationX(90).rotationY(180).addModel()
                .partialState().with(FacingPillarBlock.FACING, Direction.UP).modelForState().modelFile(vertical).addModel()
                .partialState().with(FacingPillarBlock.FACING, Direction.WEST).modelForState().modelFile(horizontal).rotationX(90).rotationY(270).addModel();
    }

    public void skyrootChest(Block block) {
        ModelFile chest = this.models().cubeAll(this.name(block), ResourceLocation.fromNamespaceAndPath(Aether.MODID, "block/construction/skyroot_planks"));
        this.chest(block, chest);
    }

    public void skyrootLadder(LadderBlock block) {
        ResourceLocation location = this.texture(this.name(block), "construction/");
        ModelFile ladder = models().withExistingParent(this.name(block), this.mcLoc("block/block")).renderType(ResourceLocation.withDefaultNamespace("cutout")).ao(false)
                .texture("particle", location).texture("texture", location)
                .element().from(0.0F, 0.0F, 15.2F).to(16.0F, 16.0F, 15.2F).shade(false)
                .face(Direction.NORTH).uvs(0.0F, 0.0F, 16.0F, 16.0F).texture("#texture").end()
                .face(Direction.SOUTH).uvs(16.0F, 0.0F, 0.0F, 16.0F).texture("#texture").end()
                .end();
        this.getVariantBuilder(block).forAllStatesExcept((state) -> {
            Direction direction = state.getValue(LadderBlock.FACING);
            return ConfiguredModel.builder().modelFile(ladder).rotationY((int) (direction.toYRot() + 180) % 360).build();
        }, LadderBlock.WATERLOGGED);
    }

    public void bed(Block block) {
        ModelFile head = this.models().cubeAll(this.name(block) + "_head", ResourceLocation.fromNamespaceAndPath(Aether.MODID, "block/construction/skyroot_planks"));
        ModelFile foot = this.models().cubeAll(this.name(block) + "_foot", ResourceLocation.fromNamespaceAndPath(Aether.MODID, "block/construction/skyroot_planks"));
        this.getVariantBuilder(block).forAllStatesExcept(state -> {
            Direction dir = state.getValue(BlockStateProperties.HORIZONTAL_FACING);
            BedPart part = state.getValue(BlockStateProperties.BED_PART);
            return ConfiguredModel.builder()
                    .modelFile(part == BedPart.HEAD ? head : foot)
                    .rotationY((((int) dir.toYRot()) + 180) % 360)
                    .build();
        }, BedBlock.OCCUPIED);
    }

    public void bars(IronBarsBlock block) {
        ResourceLocation texture = this.texture(this.name(block), "construction/");

        ModelFile postEnds = this.models().withExistingParent(this.name(block) + "_post_ends", this.mcLoc("block/iron_bars_post_ends")).texture("edge", texture).texture("particle", texture).renderType(ResourceLocation.withDefaultNamespace("cutout"));
        ModelFile post = this.models().withExistingParent(this.name(block) + "_post", this.mcLoc("block/iron_bars_post")).texture("bars", texture).texture("particle", texture).renderType(ResourceLocation.withDefaultNamespace("cutout"));
        ModelFile cap = this.models().withExistingParent(this.name(block) + "_cap", this.mcLoc("block/iron_bars_cap")).texture("edge", texture).texture("bars", texture).texture("particle", texture).renderType(ResourceLocation.withDefaultNamespace("cutout"));
        ModelFile capAlt = this.models().withExistingParent(this.name(block) + "_cap_alt", this.mcLoc("block/iron_bars_cap_alt")).texture("edge", texture).texture("bars", texture).texture("particle", texture).renderType(ResourceLocation.withDefaultNamespace("cutout"));
        ModelFile side = this.models().withExistingParent(this.name(block) + "_side", this.mcLoc("block/iron_bars_side")).texture("edge", texture).texture("bars", texture).texture("particle", texture).renderType(ResourceLocation.withDefaultNamespace("cutout"));
        ModelFile sideAlt = this.models().withExistingParent(this.name(block) + "_side_alt", this.mcLoc("block/iron_bars_side_alt")).texture("edge", texture).texture("bars", texture).texture("particle", texture).renderType(ResourceLocation.withDefaultNamespace("cutout"));

        this.getMultipartBuilder(block)
                .part().modelFile(postEnds).addModel().end()
                .part().modelFile(post).addModel()
                    .condition(BlockStateProperties.NORTH, false)
                    .condition(BlockStateProperties.EAST, false)
                    .condition(BlockStateProperties.SOUTH, false)
                    .condition(BlockStateProperties.WEST, false)
                .end()
                .part().modelFile(cap).addModel()
                    .condition(BlockStateProperties.NORTH, true)
                    .condition(BlockStateProperties.EAST, false)
                    .condition(BlockStateProperties.SOUTH, false)
                    .condition(BlockStateProperties.WEST, false)
                .end()
                .part().modelFile(cap).rotationY(90).addModel()
                    .condition(BlockStateProperties.NORTH, false)
                    .condition(BlockStateProperties.EAST, true)
                    .condition(BlockStateProperties.SOUTH, false)
                    .condition(BlockStateProperties.WEST, false)
                .end()
                .part().modelFile(capAlt).addModel()
                    .condition(BlockStateProperties.NORTH, false)
                    .condition(BlockStateProperties.EAST, false)
                    .condition(BlockStateProperties.SOUTH, true)
                    .condition(BlockStateProperties.WEST, false)
                .end()
                .part().modelFile(capAlt).rotationY(90).addModel()
                    .condition(BlockStateProperties.NORTH, false)
                    .condition(BlockStateProperties.EAST, false)
                    .condition(BlockStateProperties.SOUTH, false)
                    .condition(BlockStateProperties.WEST, true)
                .end()
                .part().modelFile(side).addModel()
                    .condition(BlockStateProperties.NORTH, true)
                .end()
                .part().modelFile(side).rotationY(90).addModel()
                    .condition(BlockStateProperties.EAST, true)
                .end()
                .part().modelFile(sideAlt).addModel()
                    .condition(BlockStateProperties.SOUTH, true)
                .end()
                .part().modelFile(sideAlt).rotationY(90).addModel()
                    .condition(BlockStateProperties.WEST, true)
                .end();
    }

    public void chain(ChainBlock block) {
        ResourceLocation chainTexture = this.texture(this.name(block), "construction/");
        ModelFile chain = this.models().withExistingParent(this.name(block), this.mcLoc("block/chain")).texture("particle", chainTexture).texture("all", chainTexture).renderType(ResourceLocation.withDefaultNamespace("cutout"));

        this.getVariantBuilder(block).forAllStates(blockState -> {
            Direction.Axis axis = blockState.getValue(ChainBlock.AXIS);
            int x = 0;
            int y = 0;
            switch (axis) {
                case X -> {
                    x = 90;
                    y = 90;
                }
                case Z -> {
                    x = 90;
                }
                default -> {

                }
            }
            return ConfiguredModel.builder().modelFile(chain).rotationX(x).rotationY(y).build();
        });
    }

    public void lantern(LanternBlock block) {
        ResourceLocation lanternTexture = this.texture(this.name(block), "construction/");
        ModelFile lantern = this.models().withExistingParent(this.name(block), this.mcLoc("block/template_lantern")).texture("lantern", lanternTexture).renderType(ResourceLocation.withDefaultNamespace("cutout"));
        ModelFile lanternHanging = this.models().withExistingParent(this.name(block) + "_hanging", this.mcLoc("block/template_hanging_lantern")).texture("lantern", lanternTexture).renderType(ResourceLocation.withDefaultNamespace("cutout"));

        this.getVariantBuilder(block).forAllStates(blockState -> {
            boolean hanging = blockState.getValue(LanternBlock.HANGING);
            return ConfiguredModel.builder().modelFile(hanging ? lanternHanging : lantern).build();
        });
    }

    public void campfire(CampfireBlock block) {
        ResourceLocation fireTexture = this.texture(this.name(block), "utility/").withSuffix("_fire");
        ResourceLocation logTexture = this.texture(this.name(block), "utility/").withSuffix("_log");
        ResourceLocation logLitTexture = this.texture(this.name(block), "utility/").withSuffix("_log_lit");

        ModelFile campfire = this.models().withExistingParent(this.name(block), this.modLoc("block/template_campfire")).texture("particle", logTexture).texture("fire", fireTexture).texture("lit_log", logLitTexture).texture("log", logTexture).renderType(ResourceLocation.withDefaultNamespace("cutout"));
        ModelFile campfireOff = this.models().withExistingParent(this.name(block) + "_off", this.modLoc("block/template_campfire_off")).texture("particle", logTexture).texture("log", logTexture).renderType(ResourceLocation.withDefaultNamespace("cutout"));

        this.getVariantBuilder(block).forAllStates(blockState -> {
            Direction facing = blockState.getValue(CampfireBlock.FACING);
            boolean lit = blockState.getValue(CampfireBlock.LIT);
            return ConfiguredModel.builder().modelFile(lit ? campfire : campfireOff).rotationY((int) facing.toYRot()).build();
        });
    }

    public void lever(Block block) {
        ResourceLocation holystoneTexture = ResourceLocation.fromNamespaceAndPath(Aether.MODID, "block/natural/holystone");
        ResourceLocation leverTexture = this.texture(this.name(block), "utility/");

        ModelFile lever = this.models().withExistingParent(this.name(block), this.mcLoc("block/lever")).texture("particle", holystoneTexture).texture("base", holystoneTexture).texture("lever", leverTexture);
        ModelFile leverOn = this.models().withExistingParent(this.name(block) + "_on", this.mcLoc("block/lever_on")).texture("particle", holystoneTexture).texture("base", holystoneTexture).texture("lever", leverTexture);

        this.getVariantBuilder(block).forAllStates(blockState -> {
            ModelFile finalModel;
            Direction facing = blockState.getValue(LeverBlock.FACING);
            AttachFace face = blockState.getValue(LeverBlock.FACE);
            boolean powered = blockState.getValue(LeverBlock.POWERED);
            int x = 0;
            int y = 0;
            if (face == AttachFace.CEILING) {
                x = 180;
                y = (int) facing.toYRot();
            } else if (face == AttachFace.FLOOR) {
                x = 0;
                if (facing == Direction.NORTH) {
                    y = 0;
                } else if (facing == Direction.EAST) {
                    y = 90;
                } else if (facing == Direction.SOUTH) {
                    y = 180;
                } else if (facing == Direction.WEST) {
                    y = 270;
                }
            } else {
                x = 90;
                if (facing == Direction.NORTH) {
                    y = 0;
                } else if (facing == Direction.EAST) {
                    y = 90;
                } else if (facing == Direction.SOUTH) {
                    y = 180;
                } else if (facing == Direction.WEST) {
                    y = 270;
                }
            }

            if (powered) {
                finalModel = leverOn;
            } else {
                finalModel = lever;
            }
            return ConfiguredModel.builder().modelFile(finalModel).rotationX(x).rotationY(y).build();
        });
    }
}
