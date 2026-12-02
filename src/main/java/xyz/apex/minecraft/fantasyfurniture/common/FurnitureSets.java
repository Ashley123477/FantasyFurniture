package xyz.apex.minecraft.fantasyfurniture.common;

import com.google.common.collect.Sets;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.models.model.ModelLocationUtils;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CarpetBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoorHingeSide;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;
import xyz.apex.minecraft.fantasyfurniture.internal.core.Tags;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentType;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.HorizontalFacingBlockComponent;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.multiblock.MultiBlockType;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.AbstractRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.builder.BlockBuilder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.builder.BlockEntityBuilder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.entry.BlockEntry;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.entry.ItemEntry;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.entry.RegistryEntry;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.factory.BlockFactory;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.generic.WoodTypeBuilder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.ProviderTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.model.ModelBuilder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.state.MultiVariantBuilder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.state.PropertyDispatch;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.state.Variant;
import xyz.apex.minecraft.fantasyfurniture.common.block.FurnaceBlock;
import xyz.apex.minecraft.fantasyfurniture.common.block.component.*;
import xyz.apex.minecraft.fantasyfurniture.common.block.entity.LargeContainerBlockEntity;
import xyz.apex.minecraft.fantasyfurniture.common.block.entity.MediumContainerBlockEntity;
import xyz.apex.minecraft.fantasyfurniture.common.block.entity.SmallContainerBlockEntity;
import xyz.apex.minecraft.fantasyfurniture.common.block.property.ConnectionType;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;
import java.util.stream.Collectors;

@ApiStatus.NonExtendable
public interface FurnitureSets
{
    MultiBlockType MB_2x1x1 = MultiBlockType.builder().renderAtOriginOnly().with("XX").build();
    MultiBlockType MB_2x2x1 = MultiBlockType.builder().renderAtOriginOnly().with("XX").with("XX").build();
    MultiBlockType MB_1x2x1 = MultiBlockType.builder().renderAtOriginOnly().with("X").with("X").build();
    MultiBlockType MB_1x1x2 = MultiBlockType.builder().renderAtOriginOnly().with("X", "X").build();
    MultiBlockType MB_2x1x2 = MultiBlockType.builder().renderAtOriginOnly().with("XX", "XX").build();

    static WoodType woodType(AbstractRegistrar<?> registrar, UnaryOperator<WoodTypeBuilder> builder)
    {
        return builder.apply(WoodTypeBuilder.builder()).register(ResourceLocation.fromNamespaceAndPath(registrar.getOwnerId(), "wood_type"));
    }

    static WoodType woodType(AbstractRegistrar<?> registrar)
    {
        return woodType(registrar, UnaryOperator.identity());
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> wool(R registrar, BlockFactory<B> blockFactory)
    {
        return wool(registrar, blockFactory, "");
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> wool(R registrar, BlockFactory<B> blockFactory, String family)
    {
        return registrar
                .object(objectName(family, "wool"))
                .block(blockFactory)
                .copyInitialPropertiesFrom(() -> Blocks.WHITE_WOOL)
                .tag(BlockTags.WOOL)
                .defaultItem()
        ;
    }

    static <R extends AbstractRegistrar<R>, B extends CarpetBlock> BlockBuilder<R, B, R> carpet(R registrar, BlockFactory<B> blockFactory, BlockEntry<? extends Block> wool)
    {
        return carpet(registrar, blockFactory, wool, "");
    }

    static <R extends AbstractRegistrar<R>, B extends CarpetBlock> BlockBuilder<R, B, R> carpet(R registrar, BlockFactory<B> blockFactory, BlockEntry<? extends Block> wool, String family)
    {
        return registrar
                .object(objectName(family, "carpet"))
                .block(blockFactory)
                .copyInitialPropertiesFrom(() -> Blocks.WHITE_CARPET)
                .tag(BlockTags.WOOL_CARPETS)
                .defaultBlockState((models, lookup, entry) -> models.carpet(entry.value(), models.getTexturePath(wool.value())))
                .defaultItem()
        ;
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> woolDyeable(R registrar, BlockFactory<B> blockFactory)
    {
        return woolDyeable(registrar, blockFactory, "");
    }

    /**
     * Dyeable wool uses a base texture with a tint mask.
     * Render type is configured on the block to avoid affecting inherited item models.
     */
    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> woolDyeable(R registrar, BlockFactory<B> blockFactory, String family)
    {
        return registrar
                .object(objectName(family, "wool"))
                .block(blockFactory)
                .copyInitialPropertiesFrom(() -> Blocks.WHITE_WOOL)
                .tag(BlockTags.WOOL)
                .renderType(() -> RenderType::cutout)
                .defaultBlockState((models, lookup, entry) ->
                        {
                            var builder = models
                                    .getBuilder(entry.value())
                                    .texture("all", models.getTexturePath(entry.value()))
                                    .texture("tint_all", models.getTexturePath(entry.value(), "_tint"))
                                    .texture("particle", "#tint_all")
                                    .element()
                                            .from(0F, 0F, 0F)
                                            .to(16F, 16F, 16F)
                                            .allFace((face, faceBuilder) -> faceBuilder.uv(0F, 0F, 16F, 16F).texture("#all").cullFace(face))
                                            .end()
                                    .element()
                                            .from(0F, 0F, 0F)
                                            .to(16F, 16F, 16F)
                                            .allFace((face, faceBuilder) -> faceBuilder.uv(0F, 0F, 16F, 16F).texture("#tint_all").tintIndex(0).cullFace(face))
                                            .end();
                            builder.transform(ItemDisplayContext.THIRD_PERSON_LEFT_HAND).rotation(75F, 45F, 0F).translation(0F, 2.5F, 0F).scale(0.375F).end();
                            builder.transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND).rotation(75F, 45F, 0F).translation(0F, 2.5F, 0F).scale(0.375F).end();
                            builder.transform(ItemDisplayContext.FIRST_PERSON_LEFT_HAND).rotation(0F, 225F, 0F).scale(0.4F).end();
                            builder.transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND).rotation(0F, 45F, 0F).scale(0.4F).end();
                            builder.transform(ItemDisplayContext.GROUND).translation(0F, 3F, 0F).scale(0.25F).end();
                            builder.transform(ItemDisplayContext.GUI).rotation(30F, 225F, 0F).scale(0.625F).end();
                            builder.transform(ItemDisplayContext.FIXED).rotation(0F, 180F, 0F).scale(0.5F).end();
                            return builder;
                        }
                )
                .defaultItem()
        ;
    }

    static <R extends AbstractRegistrar<R>, B extends CarpetBlock> BlockBuilder<R, B, R> carpetDyeable(R registrar, BlockFactory<B> blockFactory, BlockEntry<? extends Block> wool)
    {
        return carpetDyeable(registrar, blockFactory, wool, "");
    }

    // Dyeable carpet: standard geometry plus a white tint-mask layer on tint-index faces, reusing the set's
    // wool frame/tint textures. Base layer rebuilt locally (child elements replace the parent's own elements).
    static <R extends AbstractRegistrar<R>, B extends CarpetBlock> BlockBuilder<R, B, R> carpetDyeable(R registrar, BlockFactory<B> blockFactory, BlockEntry<? extends Block> wool, String family)
    {
        return registrar
                .object(objectName(family, "carpet"))
                .block(blockFactory)
                .copyInitialPropertiesFrom(() -> Blocks.WHITE_CARPET)
                .tag(BlockTags.WOOL_CARPETS)
                .renderType(() -> RenderType::cutout)
                .defaultBlockState((models, lookup, entry) ->
                        models
                                .carpet(entry.value(), models.getTexturePath(wool.value()))
                                .texture("tint_wool", models.getTexturePath(wool.value(), "_tint"))
                                .renderType(ResourceLocation.parse("cutout"))
                                // Base layer: un-tinted frame texture (child elements replace the parent's own elements).
                                .element()
                                        .from(0F, 0F, 0F)
                                        .to(16F, 1F, 16F)
                                        .allFace((face, builder) ->
                                        {
                                            if(face == Direction.DOWN)
                                                builder.uv(0F, 0F, 16F, 16F).texture("#wool").cullFace(face);
                                            else if(face == Direction.UP)
                                                builder.uv(0F, 0F, 16F, 16F).texture("#wool");
                                            else
                                                builder.uv(0F, 15F, 16F, 16F).texture("#wool").cullFace(face);
                                        })
                                .end()
                                .element()
                                        .from(0F, 0F, 0F)
                                        .to(16F, 1F, 16F)
                                        .allFace((face, builder) ->
                                        {
                                            if(face == Direction.DOWN)
                                                builder.uv(0F, 0F, 16F, 16F).texture("#tint_wool").tintIndex(0).cullFace(face);
                                            else if(face == Direction.UP)
                                                builder.uv(0F, 0F, 16F, 16F).texture("#tint_wool").tintIndex(0);
                                            else
                                                builder.uv(0F, 15F, 16F, 16F).texture("#tint_wool").tintIndex(0).cullFace(face);
                                        })
                                .end()
                )
                .defaultItem()
        ;
    }

    private static String objectName(String family, String name)
    {
        return family == null || family.isEmpty() ? name : family + "/" + name;
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> wallLight(R registrar, WoodType woodType, BlockFactory<B> blockFactory)
    {
        return wallLight(registrar, woodType, blockFactory, "");
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> wallLight(R registrar, WoodType woodType, BlockFactory<B> blockFactory, String family)
    {
        return registrar
                .object(objectName(family, "wall_light"))
                .block(blockFactory)
                .copyInitialPropertiesFrom(() -> Blocks.WALL_TORCH)
                .sound(woodType.soundType())
                .lightLevel(blockState -> !blockState.getOptionalValue(BlockStateProperties.WATERLOGGED).orElse(false) ? 14 : 0)
                .blockState((lookup, entry) -> MultiVariantBuilder
                        .builder(
                                entry.value(),
                                Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))
                        )
                        .with(facingProperties())
                )
                .defaultItem()
        ;
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> floorLight(R registrar, WoodType woodType, BlockFactory<B> blockFactory)
    {
        return registrar
                .object("floor_light")
                .block(blockFactory)
                .copyInitialPropertiesFrom(() -> Blocks.TORCH)
                .sound(woodType.soundType())
                .lightLevel(blockState -> !blockState.getOptionalValue(BlockStateProperties.WATERLOGGED).orElse(false) ? 14 : 0)
                .blockState((lookup, entry) -> MultiVariantBuilder.builder(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))))
                .tag(Tags.Blocks.PLACEMENT_VISUALIZER)
                .defaultItem()
        ;
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> floorLightMulti(R registrar, WoodType woodType, BlockFactory<B> blockFactory, String family)
    {
        return registrar
                .object(objectName(family, "floor_light"))
                .block(blockFactory)
                .copyInitialPropertiesFrom(() -> Blocks.TORCH)
                .sound(woodType.soundType())
                .lightLevel(blockState -> !blockState.getOptionalValue(BlockStateProperties.WATERLOGGED).orElse(false) ? 14 : 0)
                .blockState((lookup, entry) -> MultiVariantBuilder
                        .builder(
                                entry.value(),
                                Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))
                        )
                        .with(facingProperties())
                )
                .tag(Tags.Blocks.PLACEMENT_VISUALIZER)
                .defaultItem()
        ;
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> table(R registrar, WoodType woodType, BlockFactory<B> blockFactory)
    {
        return registrar
                .object("table")
                .block(blockFactory)
                .copyInitialPropertiesFrom(() -> Blocks.OAK_PLANKS)
                .sound(woodType.soundType())
                .blockState((lookup, entry) -> MultiVariantBuilder
                        .builder(entry.value())
                        .with(tableProperties(lookup.lookup(ProviderTypes.MODELS).getModelPath(entry.value())))
                )
                .tag(BlockTags.MINEABLE_WITH_AXE)
                .defaultItem()
        ;
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> tableSmall(R registrar, WoodType woodType, BlockFactory<B> blockFactory, String family)
    {
        return registrar
                .object(objectName(family, "table_small"))
                .block(blockFactory)
                .copyInitialPropertiesFrom(() -> Blocks.OAK_PLANKS)
                .sound(woodType.soundType())
                .blockState((lookup, entry) -> MultiVariantBuilder
                        .builder(
                                entry.value(),
                                Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))
                        )
                        .with(facingProperties())
                )
                .tag(BlockTags.MINEABLE_WITH_AXE, Tags.Blocks.PLACEMENT_VISUALIZER)
                .defaultItem()
        ;
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> tableWide(R registrar, WoodType woodType, BlockFactory<B> blockFactory, String family)
    {
        return registrar
                .object(objectName(family, "table_wide"))
                .block(blockFactory)
                .copyInitialPropertiesFrom(() -> Blocks.OAK_PLANKS)
                .sound(woodType.soundType())
                .blockState((lookup, entry) -> MultiVariantBuilder
                        .builder(
                                entry.value(),
                                Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))
                        )
                        .with(facingProperties())
                )
                .tag(BlockTags.MINEABLE_WITH_AXE, Tags.Blocks.PLACEMENT_VISUALIZER)
                .defaultItem()
        ;
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> tableLarge(R registrar, WoodType woodType, BlockFactory<B> blockFactory, String family)
    {
        return registrar
                .object(objectName(family, "table_large"))
                .block(blockFactory)
                .copyInitialPropertiesFrom(() -> Blocks.OAK_PLANKS)
                .sound(woodType.soundType())
                .blockState((lookup, entry) -> MultiVariantBuilder
                        .builder(
                                entry.value(),
                                Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))
                        )
                        .with(facingProperties())
                )
                .tag(BlockTags.MINEABLE_WITH_AXE, Tags.Blocks.PLACEMENT_VISUALIZER)
                .defaultItem()
        ;
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> stool(R registrar, WoodType woodType, BlockFactory<B> blockFactory)
    {
        return stool(registrar, woodType, blockFactory, "");
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> stool(R registrar, WoodType woodType, BlockFactory<B> blockFactory, String family)
    {
        return registrar
                .object(objectName(family, "stool"))
                .block(blockFactory)
                .copyInitialPropertiesFrom(() -> Blocks.OAK_PLANKS)
                .sound(woodType.soundType())
                .blockState((lookup, entry) -> MultiVariantBuilder
                        .builder(
                                entry.value(),
                                Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))
                        )
                        .with(facingProperties())
                )
                .tag(BlockTags.MINEABLE_WITH_AXE)
                .defaultItem()
        ;
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> cushion(R registrar, WoodType woodType, BlockFactory<B> blockFactory)
    {
        return registrar
                .object("cushion")
                .block(blockFactory)
                .copyInitialPropertiesFrom(() -> Blocks.OAK_PLANKS)
                .sound(woodType.soundType())
                .blockState((lookup, entry) -> MultiVariantBuilder
                        .builder(
                                entry.value(),
                                Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))
                        )
                        .with(facingProperties())
                )
                .tag(BlockTags.MINEABLE_WITH_AXE)
                .defaultItem()
        ;
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> skull(R registrar, WoodType woodType, BlockFactory<B> blockFactory, String family)
    {
        // Skull-shaped seat, behaviourally identical to a cushion.
        return registrar
                .object(objectName(family, "skull"))
                .block(blockFactory)
                .copyInitialPropertiesFrom(() -> Blocks.OAK_PLANKS)
                .sound(woodType.soundType())
                .blockState((lookup, entry) -> MultiVariantBuilder
                        .builder(
                                entry.value(),
                                Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))
                        )
                        .with(facingProperties())
                )
                .tag(BlockTags.MINEABLE_WITH_AXE)
                .defaultItem()
        ;
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> paintingSmall(R registrar, WoodType woodType, BlockFactory<B> blockFactory)
    {
        return paintingSmall(registrar, woodType, blockFactory, "");
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> paintingSmall(R registrar, WoodType woodType, BlockFactory<B> blockFactory, String family)
    {
        var builder = registrar
                .object(objectName(family, "painting_small"))
                .block(blockFactory)
                .copyInitialPropertiesFrom(() -> Blocks.OAK_PLANKS)
                .sound(woodType.soundType())
                .noOcclusion()
                .blockState((lookup, entry) -> MultiVariantBuilder
                        .builder(
                                entry.value(),
                                Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))
                        )
                        .with(facingProperties())
                )
                .tag(BlockTags.MINEABLE_WITH_AXE);

        // The block model is a wall-mounted flat panel (z = 14..16), so its icon renders off-centre; the
        // item model overrides only the GUI transform to add the correction translation.
        builder.item(BlockItem::new)
               .model((provider, lookup, entry) ->
               {
                   var modelBuilder = provider.blockItem(entry.value());

                   modelBuilder.transform(ItemDisplayContext.GUI)
                              .rotation(30F, 225F, 0F)
                              .translation(3.0936F, -1.5468F, 2.6791F)
                              .scale(0.625F);
               })
               .build();

        return builder;
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> paintingWide(R registrar, WoodType woodType, BlockFactory<B> blockFactory)
    {
        return paintingWide(registrar, woodType, blockFactory, "");
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> paintingWide(R registrar, WoodType woodType, BlockFactory<B> blockFactory, String family)
    {
        return registrar
                .object(objectName(family, "painting_wide"))
                .block(blockFactory)
                .copyInitialPropertiesFrom(() -> Blocks.OAK_PLANKS)
                .sound(woodType.soundType())
                .noOcclusion()
                .blockState((lookup, entry) -> MultiVariantBuilder
                        .builder(
                                entry.value(),
                                Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))
                        )
                        .with(facingProperties())
                )
                .tag(BlockTags.MINEABLE_WITH_AXE, Tags.Blocks.PLACEMENT_VISUALIZER)
                .defaultItem()
        ;
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> drawer(R registrar, WoodType woodType, BlockFactory<B> blockFactory)
    {
        return drawer(registrar, woodType, blockFactory, "");
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> drawer(R registrar, WoodType woodType, BlockFactory<B> blockFactory, String family)
    {
        return registrar
                .object(objectName(family, "drawer"))
                .block(blockFactory)
                .copyInitialPropertiesFrom(() -> Blocks.CHEST)
                .sound(woodType.soundType())
                .blockState((lookup, entry) -> MultiVariantBuilder
                        .builder(
                                entry.value(),
                                Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))
                        )
                        .with(facingProperties())
                )
                .tag(BlockTags.MINEABLE_WITH_AXE)
                .defaultItem();
    }

    static <R extends AbstractRegistrar<R>, B extends BaseBlockComponentHolder> BlockBuilder<R, B, R> shelf(R registrar, WoodType woodType, BlockFactory<B> blockFactory)
    {
        return shelf(registrar, woodType, blockFactory, "");
    }

    static <R extends AbstractRegistrar<R>, B extends BaseBlockComponentHolder> BlockBuilder<R, B, R> shelf(R registrar, WoodType woodType, BlockFactory<B> blockFactory, String family)
    {
        return registrar
                .object(objectName(family, "shelf"))
                .block(blockFactory)
                .copyInitialPropertiesFrom(() -> Blocks.OAK_PLANKS)
                .sound(woodType.soundType())
                .blockState((lookup, entry) -> MultiVariantBuilder.builder(entry.value()).with(connectionProperties(entry, ConnectionBlockComponent.SHELF_COMPONENT_TYPE)))
                .tag(BlockTags.MINEABLE_WITH_AXE)
                .item()
                    .model((provider, lookup, entry) -> provider
                            .getBuilder(ModelLocationUtils.getModelLocation(entry.value()))
                            .parent(ModelLocationUtils.getModelLocation(entry.value().getBlock(), "_single"))
                    )
                .build()
        ;
    }

    static <R extends AbstractRegistrar<R>, B extends BaseBlockComponentHolder> BlockBuilder<R, B, R> sofa(R registrar, WoodType woodType, BlockFactory<B> blockFactory)
    {
        return sofa(registrar, woodType, blockFactory, "");
    }

    static <R extends AbstractRegistrar<R>, B extends BaseBlockComponentHolder> BlockBuilder<R, B, R> sofa(R registrar, WoodType woodType, BlockFactory<B> blockFactory, String family)
    {
        return registrar
                .object(objectName(family, "sofa"))
                .block(blockFactory)
                .copyInitialPropertiesFrom(() -> Blocks.OAK_PLANKS)
                .sound(woodType.soundType())
                .blockState((lookup, entry) -> MultiVariantBuilder.builder(entry.value())
                        .with(connectionProperties(entry, ConnectionBlockComponent.SOFA_COMPONENT_TYPE, connectionType -> switch(connectionType) {
                            case INNER_LEFT, INNER_RIGHT -> ModelLocationUtils.getModelLocation(entry.value(), "_corner");
                            default -> ModelLocationUtils.getModelLocation(entry.value(), "_%s".formatted(connectionType.getSerializedName()));
                        }))
                )
                .tag(BlockTags.MINEABLE_WITH_AXE)
                .item()
                    .model((provider, lookup, entry) -> provider
                            .getBuilder(ModelLocationUtils.getModelLocation(entry.value()))
                            .parent(ModelLocationUtils.getModelLocation(entry.value().getBlock(), "_single"))
                    )
                .build()
        ;
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> deskLeft(R registrar, WoodType woodType, BlockFactory<B> blockFactory)
    {
        return deskLeft(registrar, woodType, blockFactory, "");
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> deskLeft(R registrar, WoodType woodType, BlockFactory<B> blockFactory, String family)
    {
        return registrar
                .object(objectName(family, "desk_left"))
                .block(blockFactory)
                .copyInitialPropertiesFrom(() -> Blocks.CHEST)
                .sound(woodType.soundType())
                .noOcclusion()
                .blockState((lookup, entry) -> MultiVariantBuilder
                        .builder(
                                entry.value(),
                                Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))
                        )
                        .with(facingProperties())
                )
                .tag(BlockTags.MINEABLE_WITH_AXE, Tags.Blocks.PLACEMENT_VISUALIZER)
                .defaultItem()
        ;
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> deskRight(R registrar, WoodType woodType, BlockFactory<B> blockFactory)
    {
        return deskRight(registrar, woodType, blockFactory, "");
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> deskRight(R registrar, WoodType woodType, BlockFactory<B> blockFactory, String family)
    {
        return registrar
                .object(objectName(family, "desk_right"))
                .block(blockFactory)
                .copyInitialPropertiesFrom(() -> Blocks.CHEST)
                .sound(woodType.soundType())
                .noOcclusion()
                .blockState((lookup, entry) -> MultiVariantBuilder
                        .builder(
                                entry.value(),
                                Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))
                        )
                        .with(facingProperties())
                )
                .tag(BlockTags.MINEABLE_WITH_AXE, Tags.Blocks.PLACEMENT_VISUALIZER)
                .defaultItem()
        ;
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> chair(R registrar, WoodType woodType, BlockFactory<B> blockFactory)
    {
        return chair(registrar, woodType, blockFactory, "");
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> chair(R registrar, WoodType woodType, BlockFactory<B> blockFactory, String family)
    {
        return registrar
                .object(objectName(family, "chair"))
                .block(blockFactory)
                .copyInitialPropertiesFrom(() -> Blocks.OAK_PLANKS)
                .sound(woodType.soundType())
                .blockState((lookup, entry) -> MultiVariantBuilder
                        .builder(
                                entry.value(),
                                Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))
                        )
                        .with(facingProperties())
                )
                .tag(BlockTags.MINEABLE_WITH_AXE, Tags.Blocks.PLACEMENT_VISUALIZER)
                .defaultItem()
        ;
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> bench(R registrar, WoodType woodType, BlockFactory<B> blockFactory)
    {
        return bench(registrar, woodType, blockFactory, "");
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> bench(R registrar, WoodType woodType, BlockFactory<B> blockFactory, String family)
    {
        return registrar
                .object(objectName(family, "bench"))
                .block(blockFactory)
                .copyInitialPropertiesFrom(() -> Blocks.OAK_PLANKS)
                .sound(woodType.soundType())
                .blockState((lookup, entry) -> MultiVariantBuilder
                        .builder(
                                entry.value(),
                                Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))
                        )
                        .with(facingProperties())
                )
                .tag(BlockTags.MINEABLE_WITH_AXE, Tags.Blocks.PLACEMENT_VISUALIZER)
                .defaultItem()
        ;
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> bookshelf(R registrar, WoodType woodType, BlockFactory<B> blockFactory)
    {
        return bookshelf(registrar, woodType, blockFactory, "");
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> bookshelf(R registrar, WoodType woodType, BlockFactory<B> blockFactory, String family)
    {
        return registrar
                .object(objectName(family, "bookshelf"))
                .block(blockFactory)
                .copyInitialPropertiesFrom(() -> Blocks.CHEST)
                .sound(woodType.soundType())
                .blockState((lookup, entry) -> MultiVariantBuilder
                        .builder(
                                entry.value(),
                                Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))
                        )
                        .with(facingProperties())
                )
                .tag(BlockTags.MINEABLE_WITH_AXE, Tags.Blocks.PLACEMENT_VISUALIZER)
                .defaultItem()
        ;
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> chest(R registrar, WoodType woodType, BlockFactory<B> blockFactory)
    {
        return chest(registrar, woodType, blockFactory, "");
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> chest(R registrar, WoodType woodType, BlockFactory<B> blockFactory, String family)
    {
        return registrar
                .object(objectName(family, "chest"))
                .block(blockFactory)
                .copyInitialPropertiesFrom(() -> Blocks.CHEST)
                .sound(woodType.soundType())
                .blockState((lookup, entry) -> MultiVariantBuilder
                        .builder(
                                entry.value(),
                                Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))
                        )
                        .with(facingProperties())
                )
                .tag(BlockTags.MINEABLE_WITH_AXE, Tags.Blocks.PLACEMENT_VISUALIZER)
                .defaultItem()
        ;
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> dresser(R registrar, WoodType woodType, BlockFactory<B> blockFactory)
    {
        return dresser(registrar, woodType, blockFactory, "");
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> dresser(R registrar, WoodType woodType, BlockFactory<B> blockFactory, String family)
    {
        return registrar
                .object(objectName(family, "dresser"))
                .block(blockFactory)
                .copyInitialPropertiesFrom(() -> Blocks.CHEST)
                .sound(woodType.soundType())
                .noOcclusion()
                .blockState((lookup, entry) -> MultiVariantBuilder
                        .builder(
                                entry.value(),
                                Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))
                        )
                        .with(facingProperties())
                )
                .tag(BlockTags.MINEABLE_WITH_AXE, Tags.Blocks.PLACEMENT_VISUALIZER)
                .defaultItem();
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> wardrobeBottom(R registrar, WoodType woodType, BlockFactory<B> blockFactory)
    {
        return wardrobeBottom(registrar, woodType, blockFactory, "");
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> wardrobeBottom(R registrar, WoodType woodType, BlockFactory<B> blockFactory, String family)
    {
        return registrar
                .object(objectName(family, "wardrobe_bottom"))
                .block(blockFactory)
                .copyInitialPropertiesFrom(() -> Blocks.CHEST)
                .sound(woodType.soundType())
                .blockState((lookup, entry) -> MultiVariantBuilder
                        .builder(
                                entry.value(),
                                Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))
                        )
                        .with(facingProperties())
                )
                .tag(BlockTags.MINEABLE_WITH_AXE, Tags.Blocks.PLACEMENT_VISUALIZER)
                .defaultItem()
        ;
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> wardrobeTop(R registrar, WoodType woodType, BlockFactory<B> blockFactory)
    {
        return wardrobeTop(registrar, woodType, blockFactory, "");
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> wardrobeTop(R registrar, WoodType woodType, BlockFactory<B> blockFactory, String family)
    {
        return registrar
                .object(objectName(family, "wardrobe_top"))
                .block(blockFactory)
                .copyInitialPropertiesFrom(() -> Blocks.CHEST)
                .sound(woodType.soundType())
                .blockState((lookup, entry) -> MultiVariantBuilder
                        .builder(
                                entry.value(),
                                Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))
                        )
                        .with(facingProperties())
                )
                .tag(BlockTags.MINEABLE_WITH_AXE, Tags.Blocks.PLACEMENT_VISUALIZER)
                .noOcclusion()
                .defaultItem()
        ;
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> bedSingle(R registrar, WoodType woodType, BlockFactory<B> blockFactory)
    {
        return bedSingle(registrar, woodType, blockFactory, "");
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> bedSingle(R registrar, WoodType woodType, BlockFactory<B> blockFactory, String family)
    {
        return bedSingle(registrar, woodType, blockFactory, family, null);
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> bedSingle(R registrar, WoodType woodType, BlockFactory<B> blockFactory, String family, @Nullable UnaryOperator<ModelBuilder> itemModel)
    {
        var builder = registrar
                .object(objectName(family, "bed_single"))
                .block(blockFactory)
                // Bed's mapColor() checks the BedBlock.PART property our blocks do not have, so bed
                // properties are defined manually instead of copying from RED_BED.
                .initialProperties(() -> BlockBehaviour.Properties
                        .of()
                        .strength(.2F)
                        .noOcclusion()
                        .ignitedByLava()
                        .pushReaction(PushReaction.DESTROY)
                )
                .sound(woodType.soundType())
                .blockState((lookup, entry) -> MultiVariantBuilder
                        .builder(
                                entry.value(),
                                Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))
                        )
                        .with(facingProperties())
                )
                .tag(BlockTags.MINEABLE_WITH_AXE, Tags.Blocks.PLACEMENT_VISUALIZER, BlockTags.BEDS);

        if(itemModel == null)
        {
            builder.defaultItem();
        }
        else
        {
            builder.item(BlockItem::new)
                   .model((provider, lookup, entry) -> itemModel.apply(provider.blockItem(entry.value())))
                   .build();
        }

        return builder.onRegisterAfter(Registries.POINT_OF_INTEREST_TYPE, block -> registerHomePoiBlock(block, BedComponent::isBedHead));
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> bedDouble(R registrar, WoodType woodType, BlockFactory<B> blockFactory)
    {
        return bedDouble(registrar, woodType, blockFactory, "");
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> bedDouble(R registrar, WoodType woodType, BlockFactory<B> blockFactory, String family)
    {
        return bedDouble(registrar, woodType, blockFactory, family, null);
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> bedDouble(R registrar, WoodType woodType, BlockFactory<B> blockFactory, String family, @Nullable UnaryOperator<ModelBuilder> itemModel)
    {
        var builder = registrar
                .object(objectName(family, "bed_double"))
                .block(blockFactory)
                // Bed's mapColor() checks the BedBlock.PART property our blocks do not have, so bed
                // properties are defined manually instead of copying from RED_BED.
                .initialProperties(() -> BlockBehaviour.Properties
                        .of()
                        .strength(.2F)
                        .noOcclusion()
                        .ignitedByLava()
                        .pushReaction(PushReaction.DESTROY)
                )
                .sound(woodType.soundType())
                .blockState((lookup, entry) -> MultiVariantBuilder
                        .builder(
                                entry.value(),
                                Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))
                        )
                        .with(facingProperties())
                )
                .tag(BlockTags.MINEABLE_WITH_AXE, Tags.Blocks.PLACEMENT_VISUALIZER, BlockTags.BEDS);

        if(itemModel == null)
        {
            builder.defaultItem();
        }
        else
        {
            builder.item(BlockItem::new)
                   .model((provider, lookup, entry) -> itemModel.apply(provider.blockItem(entry.value())))
                   .build();
        }

        return builder.onRegisterAfter(Registries.POINT_OF_INTEREST_TYPE, block -> registerHomePoiBlock(block, BedComponent::isBedHead));
    }

    static UnaryOperator<ModelBuilder> bedItemDisplay(boolean isDouble)
    {
        return builder -> builder
                .transform(ItemDisplayContext.GUI)
                .rotation(30, 225, 0)
                .translation(isDouble ? 0F : 2.5F, isDouble ? -0.75F : 0.25F, 0F)
                .scale(isDouble ? 0.3F : 0.45F)
                .end()
        ;
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> doorSingle(R registrar, WoodType woodType, BlockFactory<B> blockFactory)
    {
        return doorSingle(registrar, woodType, blockFactory, "");
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> doorSingle(R registrar, WoodType woodType, BlockFactory<B> blockFactory, String family)
    {
        return registrar
                .object(objectName(family, "door_single"))
                .block(blockFactory)
                .copyInitialPropertiesFrom(() -> Blocks.OAK_DOOR)
                .sound(woodType.soundType())
                .blockState((lookup, entry) -> MultiVariantBuilder
                        .builder(entry.value())
                        .with(doorProperties(lookup.lookup(ProviderTypes.MODELS).getModelPath(entry.value())))
                )
                .tag(BlockTags.MINEABLE_WITH_AXE, Tags.Blocks.PLACEMENT_VISUALIZER, BlockTags.DOORS)
                .defaultItem()
                .with(builder -> {
                    // TODO: because implementation for builder provider callbacks is whack
                    //  each call to setProvider replaces the last
                    //  meaning this 2nd call to `.tag` replaces the first
                    if(woodType.setType().canOpenByHand())
                        builder.tag(BlockTags.MINEABLE_WITH_AXE, Tags.Blocks.PLACEMENT_VISUALIZER, BlockTags.DOORS, BlockTags.WOODEN_DOORS);
                    else
                        builder.tag(BlockTags.MINEABLE_WITH_AXE, Tags.Blocks.PLACEMENT_VISUALIZER, BlockTags.DOORS, BlockTags.WOODEN_DOORS);
                })
        ;
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> doorDouble(R registrar, WoodType woodType, BlockFactory<B> blockFactory)
    {
        return doorDouble(registrar, woodType, blockFactory, "");
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> doorDouble(R registrar, WoodType woodType, BlockFactory<B> blockFactory, String family)
    {
        return registrar
                .object(objectName(family, "door_double"))
                .block(blockFactory)
                .copyInitialPropertiesFrom(() -> Blocks.OAK_DOOR)
                .sound(woodType.soundType())
                .blockState((lookup, entry) -> MultiVariantBuilder
                        .builder(entry.value())
                        .with(doorProperties(lookup.lookup(ProviderTypes.MODELS).getModelPath(entry.value())))
                )
                .tag(BlockTags.MINEABLE_WITH_AXE, Tags.Blocks.PLACEMENT_VISUALIZER, BlockTags.DOORS)
                .defaultItem()
                .with(builder -> {
                    // TODO: because implementation for builder provider callbacks is whack
                    //  each call to setProvider replaces the last
                    //  meaning this 2nd call to `.tag` replaces the first
                    if(woodType.setType().canOpenByHand())
                        builder.tag(BlockTags.MINEABLE_WITH_AXE, Tags.Blocks.PLACEMENT_VISUALIZER, BlockTags.DOORS, BlockTags.WOODEN_DOORS);
                    else
                        builder.tag(BlockTags.MINEABLE_WITH_AXE, Tags.Blocks.PLACEMENT_VISUALIZER, BlockTags.DOORS, BlockTags.WOODEN_DOORS);
                })
        ;
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> chandelier(R registrar, WoodType woodType, BlockFactory<B> blockFactory)
    {
        return chandelier(registrar, woodType, blockFactory, "");
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> chandelier(R registrar, WoodType woodType, BlockFactory<B> blockFactory, String family)
    {
        return registrar
                .object(objectName(family, "chandelier"))
                .block(blockFactory)
                .copyInitialPropertiesFrom(() -> Blocks.OAK_PLANKS)
                .sound(woodType.soundType())
                .lightLevel(blockState -> !blockState.getOptionalValue(BlockStateProperties.WATERLOGGED).orElse(false) ? 14 : 0)
                .noOcclusion()
                .blockState((lookup, entry) -> MultiVariantBuilder.builder(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))))
                .defaultItem()
        ;
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> lockbox(R registrar, WoodType woodType, BlockFactory<B> blockFactory)
    {
        return lockbox(registrar, woodType, blockFactory, "");
    }

    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> lockbox(R registrar, WoodType woodType, BlockFactory<B> blockFactory, String family)
    {
        return registrar
                .object(objectName(family, "lockbox"))
                .block(blockFactory)
                .copyInitialPropertiesFrom(() -> Blocks.CHEST)
                .sound(woodType.soundType())
                .noOcclusion()
                .blockState((lookup, entry) -> MultiVariantBuilder
                        .builder(
                                entry.value(),
                                Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))
                        )
                        .with(facingProperties())
                )
                .tag(BlockTags.MINEABLE_WITH_AXE)
                .defaultItem()
        ;
    }

    static <R extends AbstractRegistrar<R>, B extends BaseBlockComponentHolder> BlockBuilder<R, B, R> counter(R registrar, WoodType woodType, BlockFactory<B> blockFactory)
    {
        return counter(registrar, woodType, blockFactory, "");
    }

    static <R extends AbstractRegistrar<R>, B extends BaseBlockComponentHolder> BlockBuilder<R, B, R> counter(R registrar, WoodType woodType, BlockFactory<B> blockFactory, String family)
    {
        return registrar
                .object(objectName(family, "counter"))
                .block(blockFactory)
                .copyInitialPropertiesFrom(() -> Blocks.OAK_PLANKS)
                .sound(woodType.soundType())
                .noOcclusion()
                .blockState((lookup, entry) -> MultiVariantBuilder.builder(entry.value())
                        .with(connectionProperties(entry, ConnectionBlockComponent.COUNTER_COMPONENT_TYPE, connectionType -> switch(connectionType) {
                            case INNER_LEFT, INNER_RIGHT, OUTER_LEFT, OUTER_RIGHT -> ModelLocationUtils.getModelLocation(entry.value(), "_corner");
                            default -> ModelLocationUtils.getModelLocation(entry.value(), "_single");
                        }))
                )
                .tag(BlockTags.MINEABLE_WITH_AXE)
                .item()
                    .model((provider, lookup, entry) -> provider
                            .getBuilder(ModelLocationUtils.getModelLocation(entry.value()))
                            .parent(ModelLocationUtils.getModelLocation(entry.value().getBlock(), "_single"))
                    )
                .build()
        ;
    }

    static <R extends AbstractRegistrar<R>, B extends FurnaceBlock> BlockBuilder<R, B, R> oven(R registrar, WoodType woodType, BlockFactory<B> blockFactory)
    {
        return oven(registrar, woodType, blockFactory, "");
    }

    static <R extends AbstractRegistrar<R>, B extends FurnaceBlock> BlockBuilder<R, B, R> oven(R registrar, WoodType woodType, BlockFactory<B> blockFactory, String family)
    {
        return registrar
                .object(objectName(family, "oven"))
                .block(blockFactory)
                // references LIT property before it is registered
                // .copyInitialPropertiesFrom(() -> Blocks.SMOKER)
                .initialProperties(() -> BlockBehaviour.Properties
                        .of()
                        .mapColor(MapColor.STONE)
                        .instrument(NoteBlockInstrument.BASEDRUM)
                        .requiresCorrectToolForDrops()
                        .strength(3.5F)
                        // vanilla uses .getValue() but this is called before our components are registered
                        // meaning LIT property is not registered yet
                        // use optional so it defaults to false when property is missing
                        .lightLevel(blockState -> blockState.getOptionalValue(FurnaceBlockComponent.LIT).orElse(false) ? 13 : 0)
                )
                .sound(woodType.soundType())
                .blockState((lookup, entry) -> MultiVariantBuilder
                        .builder(
                                entry.value(),
                                Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))
                        )
                        .with(facingProperties())
                )
                .tag(BlockTags.MINEABLE_WITH_AXE)
                .defaultItem()
        ;
    }

    @SafeVarargs
    static <R extends AbstractRegistrar<R>> BlockEntityBuilder<R, SmallContainerBlockEntity, R> smallContainer(R registrar, BlockEntry<? extends Block>... blocks)
    {
        return registrar.object("small_container").blockEntity(SmallContainerBlockEntity::new).validBlocks(blocks);
    }

    @SafeVarargs
    static <R extends AbstractRegistrar<R>> BlockEntityBuilder<R, MediumContainerBlockEntity, R> mediumContainer(R registrar, BlockEntry<? extends Block>... blocks)
    {
        return registrar.object("medium_container").blockEntity(MediumContainerBlockEntity::new).validBlocks(blocks);
    }

    @SafeVarargs
    static <R extends AbstractRegistrar<R>> BlockEntityBuilder<R, LargeContainerBlockEntity, R> largeContainer(R registrar, BlockEntry<? extends Block>... blocks)
    {
        return registrar.object("large_container").blockEntity(LargeContainerBlockEntity::new).validBlocks(blocks);
    }

    static RegistryEntry<CreativeModeTab> creativeModeTab(AbstractRegistrar<?> registrar, String title, Supplier<Supplier<ItemStack>> icon)
    {
        return registrar
                .object("items")
                .creativeModeTab()
                .icon(() -> icon.get().get())
                .displayItems((parameters, output) -> registrar
                        .getAll(Registries.ITEM)
                        .stream()
                        .filter(RegistryEntry::isBound)
                        .map(ItemEntry::cast)
                        .forEach(output::accept)
                )
                .lang("en_us", title)
        .register();
    }

    static PropertyDispatch.C3<Direction, DoorHingeSide, Boolean> doorProperties(ResourceLocation model)
    {
        return PropertyDispatch
                .property(HorizontalFacingBlockComponent.FACING, DoorComponent.HINGE, DoorComponent.OPEN)
                .generate((facing, hinge, open) -> doorProperty(facing, hinge, open, model));
    }

    static Variant doorProperty(Direction facing, DoorHingeSide hinge, boolean open, ResourceLocation model)
    {
        var rotation = (int) facing.getOpposite().toYRot();

        if(open)
            rotation += 90;
        if(hinge == DoorHingeSide.RIGHT && open)
            rotation += 180;

        return Variant
                .variant()
                .model(switch(hinge) {
                    case LEFT -> open ? model.withSuffix("_flipped") : model;
                    case RIGHT -> open ? model : model.withSuffix("_flipped");
                })
                .yRot(rotation);
    }

    static PropertyDispatch.C5<Boolean, Boolean, Boolean, Boolean, Boolean> tableProperties(ResourceLocation model)
    {
        return PropertyDispatch
                .property(TableComponent.ROTATED, TableComponent.NORTH, TableComponent.EAST, TableComponent.SOUTH, TableComponent.WEST)
                .generate((rotated, north, east, south, west) -> tableProperty(rotated, north, east, south, west, model));
    }

    static Variant tableProperty(boolean rotated, boolean north, boolean east, boolean south, boolean west, ResourceLocation model)
    {
        var suffix = "";
        var hasAll = north && east && south && west;

        if(north)
            suffix += rotated && !hasAll ? 'e' : 'n';
        if(east)
            suffix += rotated && !hasAll ? 's' : 'e';
        if(south)
            suffix += rotated && !hasAll ? 'w' : 's';
        if(west)
            suffix += rotated && !hasAll ? 'n' : 'w';

        if(!suffix.isEmpty())
        {
            suffix = switch(suffix) {
                default -> suffix;

                case "esn" -> "nes";
                case "swn" -> "nsw";
                case "ewn" -> "new";
                case "sn" -> "ns";
                case "en" -> "ne";
                case "wn" -> "nw";
            };

            model = model.withSuffix("_%s".formatted(suffix));
        }

        return Variant
                .variant()
                .model(model)
                .yRot(rotated ? Variant.Rotation.R270 : Variant.Rotation.R0);
    }

    static <B extends BaseBlockComponentHolder> PropertyDispatch.C2<ConnectionType, Direction> connectionProperties(BlockEntry<B> entry, BlockComponentType<ConnectionBlockComponent> componentType, Function<ConnectionType, ResourceLocation> modelProvider)
    {
        return PropertyDispatch
                .property(entry.value().getRequiredComponent(componentType).getProperty(), HorizontalFacingBlockComponent.FACING)
                .generate((connectionType, facing) -> {
                    var rotation = switch(facing) {
                        default -> 0;
                        case EAST -> 90;
                        case SOUTH -> 180;
                        case WEST -> 270;
                    };

                    return Variant
                            .variant()
                            .model(modelProvider.apply(connectionType))
                            .yRot(switch(connectionType) {
                                default -> rotation;
                                case INNER_RIGHT -> rotation + 90;
                                case OUTER_RIGHT -> rotation - 90;
                            });
                });
    }

    static <B extends BaseBlockComponentHolder> PropertyDispatch.C2<ConnectionType, Direction> connectionProperties(BlockEntry<B> entry, BlockComponentType<ConnectionBlockComponent> componentType)
    {
        return connectionProperties(entry, componentType, connectionType -> ModelLocationUtils.getModelLocation(entry.value(), "_%s".formatted(connectionType.getSerializedName())));
    }

    public static PropertyDispatch<PropertyDispatch.C1<Direction>> facingProperties()
    {
        return PropertyDispatch
                .property(BlockStateProperties.HORIZONTAL_FACING)
                .select(Direction.NORTH, Variant.variant())
                .select(Direction.EAST, Variant.variant().yRot(Variant.Rotation.R90))
                .select(Direction.SOUTH, Variant.variant().yRot(Variant.Rotation.R180))
                .select(Direction.WEST, Variant.variant().yRot(Variant.Rotation.R270))
        ;
    }

    // Beds are wired into the HOME poi type via ExtendPoiTypesEvent (fires once after the registry phase);
    // the listener in FantasyFurnitureImpl drains the blocks recorded here.
    static final List<Block> HOME_POI_BLOCKS = Collections.synchronizedList(new ArrayList<>());

    static void registerHomePoiBlock(Block block, Predicate<BlockState> validBlockState)
    {
        HOME_POI_BLOCKS.add(block);
    }

    public static Set<BlockState> takeHomePoiBlockStates()
    {
        var states = HOME_POI_BLOCKS.stream()
                .flatMap(block -> block.getStateDefinition().getPossibleStates().stream())
                .filter(BedComponent::isBedHead)
                .collect(Collectors.toSet());
        HOME_POI_BLOCKS.clear();
        return states;
    }
}
