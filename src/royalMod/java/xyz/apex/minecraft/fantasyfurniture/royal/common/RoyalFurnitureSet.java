package xyz.apex.minecraft.fantasyfurniture.royal.common;

import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.models.model.ModelLocationUtils;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.PushReaction;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.common.FantasyFurniture;
import xyz.apex.minecraft.fantasyfurniture.common.FurnitureSets;
import xyz.apex.minecraft.fantasyfurniture.common.block.entity.BookshelfBlockEntity;
import xyz.apex.minecraft.fantasyfurniture.common.block.entity.LargeContainerBlockEntity;
import xyz.apex.minecraft.fantasyfurniture.common.block.entity.MediumContainerBlockEntity;
import xyz.apex.minecraft.fantasyfurniture.common.block.entity.SmallContainerBlockEntity;
import xyz.apex.minecraft.fantasyfurniture.common.recipe.FurnitureStationRecipe;
import xyz.apex.minecraft.fantasyfurniture.internal.Services;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.DyeColorBlockComponent;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.hook.CreativeModeTabHooks;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.multiblock.MultiBlockType;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.Registrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.entry.BlockEntityEntry;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.entry.BlockEntry;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.entry.ItemEntry;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.entry.RegistryEntry;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.ProviderLookup;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.ProviderTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.RecipeProvider;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.state.MultiVariantBuilder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.state.PropertyDispatch;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.state.Variant;
import xyz.apex.minecraft.fantasyfurniture.royal.common.block.*;
import xyz.apex.minecraft.fantasyfurniture.royal.common.block.entity.RoyalOvenBlockEntity;
import xyz.apex.minecraft.fantasyfurniture.royal.common.item.RoyalCrownItem;
import xyz.apex.minecraft.fantasyfurniture.royal.common.item.RoyalDyedBlockItem;


@ApiStatus.NonExtendable
public interface RoyalFurnitureSet
{
    Logger LOGGER = LogManager.getLogger();
    String ID = "fantasyfurniture_royal";

    RoyalFurnitureSet INSTANCE = Services.singleton(RoyalFurnitureSet.class);

    Registrar REGISTRAR = Registrar.create(ID);
    Component JEI_NAME = Component.translatable("gui.jei.category.furniture_set.royal");

    WoodType WOOD_TYPE = FurnitureSets.woodType(REGISTRAR, builder -> builder.copyFrom(WoodType.OAK));

    // Model frame multiblocks: positions are in the model frame (FACING = NORTH, no rotation),
    // root at the origin (negative offsets allowed).
    MultiBlockType MB_2TALL = MultiBlockType.builder().renderAtOriginOnly().modelFrame().withPositions(new BlockPos(0, 0, 0), new BlockPos(0, 1, 0)).build();
    MultiBlockType MB_2WIDE = MultiBlockType.builder().renderAtOriginOnly().modelFrame().withPositions(new BlockPos(0, 0, 0), new BlockPos(-1, 0, 0)).build();
    // Two by two (table large): pattern root is the +x/-z corner of the drawn model.
    MultiBlockType MB_2x2 = MultiBlockType.builder().renderAtOriginOnly().modelFrame().withPositions(new BlockPos(0, 0, 0), new BlockPos(-1, 0, 0), new BlockPos(0, 0, 1), new BlockPos(-1, 0, 1)).build();
    MultiBlockType MB_2x2x1 = MultiBlockType.builder().renderAtOriginOnly().modelFrame().withPositions(new BlockPos(0, 0, 0), new BlockPos(-1, 0, 0), new BlockPos(0, 1, 0), new BlockPos(-1, 1, 0)).build();
    // Beds: the pillow end is the pattern root (head index 0, or 0 and 1 for doubles).
    MultiBlockType MB_BED_SINGLE = MultiBlockType.builder().renderAtOriginOnly().modelFrame().withPositions(new BlockPos(0, 0, 0), new BlockPos(0, 0, 1)).build();
    MultiBlockType MB_BED_DOUBLE = MultiBlockType.builder().renderAtOriginOnly().modelFrame().withPositions(new BlockPos(0, 0, 0), new BlockPos(-1, 0, 0), new BlockPos(0, 0, 1), new BlockPos(-1, 0, 1)).build();

    Ingredient PLANKS_MATERIAL = Ingredient.of(
            Blocks.OAK_PLANKS.asItem(), Blocks.SPRUCE_PLANKS.asItem(), Blocks.BIRCH_PLANKS.asItem(), Blocks.JUNGLE_PLANKS.asItem(),
            Blocks.ACACIA_PLANKS.asItem(), Blocks.DARK_OAK_PLANKS.asItem(), Blocks.MANGROVE_PLANKS.asItem(), Blocks.CHERRY_PLANKS.asItem()
    );
    Ingredient STONE_MATERIAL = Ingredient.of(Blocks.STONE.asItem(), Blocks.COBBLESTONE.asItem());

    // region: Blocks
    // Wool and carpet are dyed through their block state dye color; the two-layer
    // frame + tint-mask models present the dyeable inner area (see FurnitureSets.woolDyeable).
    BlockEntry<RoyalWoolBlock> WOOL = FurnitureSets.woolDyeable(REGISTRAR, RoyalWoolBlock::new).lang("en_us", "Royal Wool").recipe(RoyalFurnitureSet::royalFurnitureStationRecipe).register();
    BlockEntry<RoyalCarpetBlock> CARPET = FurnitureSets.carpetDyeable(REGISTRAR, RoyalCarpetBlock::new, WOOL).lang("en_us", "Royal Carpet").recipe(RoyalFurnitureSet::royalFurnitureStationRecipe).register();

    BlockEntry<RoyalWallLightBlock> WALL_LIGHT = FurnitureSets.wallLight(REGISTRAR, WOOD_TYPE, RoyalWallLightBlock::new).lang("en_us", "Royal Wall Light").recipe(RoyalFurnitureSet::royalFurnitureStationRecipe).renderType(() -> RenderType::cutout).register();
    BlockEntry<RoyalFloorLightBlock> FLOOR_LIGHT = FurnitureSets.floorLightMulti(REGISTRAR, WOOD_TYPE, RoyalFloorLightBlock::new, "").lang("en_us", "Royal Floor Light").recipe(RoyalFurnitureSet::royalFurnitureStationRecipe).register();

    BlockEntry<RoyalTableSmallBlock> TABLE_SMALL = FurnitureSets.tableSmall(REGISTRAR, WOOD_TYPE, RoyalTableSmallBlock::new, "").lang("en_us", "Royal Table Small").recipe(RoyalFurnitureSet::royalFurnitureStationRecipe).register();
    BlockEntry<RoyalTableWideBlock> TABLE_WIDE = FurnitureSets.tableWide(REGISTRAR, WOOD_TYPE, RoyalTableWideBlock::new, "").lang("en_us", "Royal Table Wide").recipe(RoyalFurnitureSet::royalFurnitureStationRecipe).register();
    BlockEntry<RoyalTableLargeBlock> TABLE_LARGE = FurnitureSets.tableLarge(REGISTRAR, WOOD_TYPE, RoyalTableLargeBlock::new, "").lang("en_us", "Royal Table Large").recipe(RoyalFurnitureSet::royalFurnitureStationRecipe).register();

    BlockEntry<RoyalStoolBlock> STOOL = FurnitureSets.stool(REGISTRAR, WOOD_TYPE, RoyalStoolBlock::new).lang("en_us", "Royal Stool").recipe(RoyalFurnitureSet::royalFurnitureStationRecipe).register();
    BlockEntry<RoyalCushionBlock> CUSHION = FurnitureSets.cushion(REGISTRAR, WOOD_TYPE, RoyalCushionBlock::new).lang("en_us", "Royal Cushion").recipe(RoyalFurnitureSet::royalFurnitureStationRecipe).register();

    BlockEntry<RoyalPaintingSmallBlock> PAINTING_SMALL = FurnitureSets.paintingSmall(REGISTRAR, WOOD_TYPE, RoyalPaintingSmallBlock::new).lang("en_us", "Royal Painting Small").recipe(RoyalFurnitureSet::royalFurnitureStationRecipe).register();
    BlockEntry<RoyalPaintingWideBlock> PAINTING_WIDE = FurnitureSets.paintingWide(REGISTRAR, WOOD_TYPE, RoyalPaintingWideBlock::new).lang("en_us", "Royal Painting Wide").recipe(RoyalFurnitureSet::royalFurnitureStationRecipe).register();

    // Drawer and dresser item models reuse the placed block model, so the item icon shows the
    // complete visible top, including the tinted top panel.
    BlockEntry<RoyalDrawerBlock> DRAWER = FurnitureSets.drawer(REGISTRAR, WOOD_TYPE, RoyalDrawerBlock::new, "").lang("en_us", "Royal Drawer").recipe(RoyalFurnitureSet::royalFurnitureStationRecipe).register();
    BlockEntry<RoyalShelfBlock> SHELF = FurnitureSets.shelf(REGISTRAR, WOOD_TYPE, RoyalShelfBlock::new).lang("en_us", "Royal Shelf").recipe(RoyalFurnitureSet::royalFurnitureStationRecipe).register();
    BlockEntry<RoyalSofaBlock> SOFA = FurnitureSets.sofa(REGISTRAR, WOOD_TYPE, RoyalSofaBlock::new).lang("en_us", "Royal Sofa").recipe(RoyalFurnitureSet::royalFurnitureStationRecipe).register();

    BlockEntry<RoyalDeskLeftBlock> DESK_LEFT = FurnitureSets.deskLeft(REGISTRAR, WOOD_TYPE, RoyalDeskLeftBlock::new).lang("en_us", "Royal Desk Left").recipe(RoyalFurnitureSet::royalFurnitureStationRecipe).register();
    BlockEntry<RoyalDeskRightBlock> DESK_RIGHT = FurnitureSets.deskRight(REGISTRAR, WOOD_TYPE, RoyalDeskRightBlock::new).lang("en_us", "Royal Desk Right").recipe(RoyalFurnitureSet::royalFurnitureStationRecipe).register();
    BlockEntry<RoyalChairBlock> CHAIR = FurnitureSets.chair(REGISTRAR, WOOD_TYPE, RoyalChairBlock::new).lang("en_us", "Royal Chair").recipe(RoyalFurnitureSet::royalFurnitureStationRecipe).register();

    BlockEntry<RoyalBenchBlock> BENCH = FurnitureSets.bench(REGISTRAR, WOOD_TYPE, RoyalBenchBlock::new).lang("en_us", "Royal Bench").recipe(RoyalFurnitureSet::royalFurnitureStationRecipe).register();
    BlockEntry<RoyalBookshelfBlock> BOOKSHELF = FurnitureSets.bookshelf(REGISTRAR, WOOD_TYPE, RoyalBookshelfBlock::new).lang("en_us", "Royal Bookshelf").recipe(RoyalFurnitureSet::royalFurnitureStationRecipe).register();

    BlockEntry<RoyalChestBlock> CHEST = FurnitureSets.chest(REGISTRAR, WOOD_TYPE, RoyalChestBlock::new).lang("en_us", "Royal Chest").recipe(RoyalFurnitureSet::royalFurnitureStationRecipe).register();
    BlockEntry<RoyalDresserBlock> DRESSER = FurnitureSets.dresser(REGISTRAR, WOOD_TYPE, RoyalDresserBlock::new, "").lang("en_us", "Royal Dresser").recipe(RoyalFurnitureSet::royalFurnitureStationRecipe).register();

    BlockEntry<RoyalWardrobeBottomBlock> WARDROBE_BOTTOM = FurnitureSets.wardrobeBottom(REGISTRAR, WOOD_TYPE, RoyalWardrobeBottomBlock::new).lang("en_us", "Royal Wardrobe Bottom").recipe(RoyalFurnitureSet::royalFurnitureStationRecipe).register();
    BlockEntry<RoyalWardrobeTopBlock> WARDROBE_TOP = FurnitureSets.wardrobeTop(REGISTRAR, WOOD_TYPE, RoyalWardrobeTopBlock::new).lang("en_us", "Royal Wardrobe Top").recipe(RoyalFurnitureSet::royalFurnitureStationRecipe).register();

    BlockEntry<RoyalBedSingleBlock> BED_SINGLE = FurnitureSets.bedSingle(REGISTRAR, WOOD_TYPE, RoyalBedSingleBlock::new, "", FurnitureSets.bedItemDisplay(false))
            .lang("en_us", "Royal Bed Single")
            .recipe(RoyalFurnitureSet::royalFurnitureStationRecipe)
            .register();
    BlockEntry<RoyalBedDoubleBlock> BED_DOUBLE = FurnitureSets.bedDouble(REGISTRAR, WOOD_TYPE, RoyalBedDoubleBlock::new, "", FurnitureSets.bedItemDisplay(true))
            .lang("en_us", "Royal Bed Double")
            .recipe(RoyalFurnitureSet::royalFurnitureStationRecipe)
            .register();

    BlockEntry<RoyalChandelierLightBlock> CHANDELIER = FurnitureSets.chandelier(REGISTRAR, WOOD_TYPE, RoyalChandelierLightBlock::new).lang("en_us", "Royal Chandelier").recipe(RoyalFurnitureSet::royalFurnitureStationRecipe).renderType(() -> RenderType::cutout).register();

    BlockEntry<RoyalDoorSingleBlock> DOOR_SINGLE = FurnitureSets.doorSingle(REGISTRAR, WOOD_TYPE, RoyalDoorSingleBlock::new).lang("en_us", "Royal Door Single").recipe(RoyalFurnitureSet::royalFurnitureStationRecipe).register();
    BlockEntry<RoyalDoorDoubleBlock> DOOR_DOUBLE = FurnitureSets.doorDouble(REGISTRAR, WOOD_TYPE, RoyalDoorDoubleBlock::new).lang("en_us", "Royal Door Double").recipe(RoyalFurnitureSet::royalFurnitureStationRecipe).register();

    BlockEntry<RoyalLockboxBlock> LOCKBOX = FurnitureSets.lockbox(REGISTRAR, WOOD_TYPE, RoyalLockboxBlock::new).lang("en_us", "Royal Lockbox").recipe(RoyalFurnitureSet::royalFurnitureStationRecipe).register();
    BlockEntry<RoyalCounterBlock> COUNTER = FurnitureSets.counter(REGISTRAR, WOOD_TYPE, RoyalCounterBlock::new).lang("en_us", "Royal Counter").recipe(RoyalFurnitureSet::royalFurnitureStationRecipe).register();
    BlockEntry<RoyalOvenBlock> OVEN = FurnitureSets.oven(REGISTRAR, WOOD_TYPE, RoyalOvenBlock::new).lang("en_us", "Royal Oven").recipe(RoyalFurnitureSet::royalFurnitureStationRecipe).renderType(() -> RenderType::cutout).register();

    // region: Royal decorations
    BlockEntry<RoyalCrownBlock> CROWN = REGISTRAR
            .object("crown")
            .block(RoyalCrownBlock::new)
            .copyInitialPropertiesFrom(() -> Blocks.WHITE_WOOL)
            .strength(.8F)
            .sound(SoundType.WOOL)
            .blockState((lookup, entry) -> RoyalFurnitureSet.facingBlockState(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))))
            .item(RoyalCrownItem::new)
            .model((provider, lookup, entry) -> provider
                    .blockItem(entry.value())
                    .transform(ItemDisplayContext.HEAD)
                    .translation(0F, 16.25F, -0.25F)
                    .scale(1.7F)
                    .end())
            .recipe(RoyalFurnitureSet::royalItemFurnitureStationRecipe)
            .build()
            .lang("en_us", "Royal Crown")
            .register();
    BlockEntry<RoyalCushionedCrownBlock> CUSHIONED_CROWN = REGISTRAR
            .object("cushioned_crown")
            .block(RoyalCushionedCrownBlock::new)
            .copyInitialPropertiesFrom(() -> Blocks.WHITE_WOOL)
            .strength(.8F)
            .sound(SoundType.WOOL)
            .blockState((lookup, entry) -> RoyalFurnitureSet.facingBlockState(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))))
            .defaultItem(RoyalDyedBlockItem::new)
            .recipe(RoyalFurnitureSet::royalFurnitureStationRecipe)
            .register();

    BlockEntry<RoyalCandelabraBlock> CANDELABRA = REGISTRAR
            .object("candelabra")
            .block(RoyalCandelabraBlock::new)
            .copyInitialPropertiesFrom(() -> Blocks.OAK_PLANKS)
            .sound(WOOD_TYPE.soundType())
            .lightLevel(14)
            .blockState((lookup, entry) -> RoyalFurnitureSet.facingBlockState(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))))
            .defaultItem()
            .recipe(RoyalFurnitureSet::royalFurnitureStationRecipe)
            .register();

    BlockEntry<RoyalChalicesBlock> CHALICES = REGISTRAR
            .object("chalices")
            .block(RoyalChalicesBlock::new)
            .copyInitialPropertiesFrom(() -> Blocks.OAK_PLANKS)
            .sound(WOOD_TYPE.soundType())
            .blockState((lookup, entry) -> RoyalFurnitureSet.stackedBlockState(entry.value(), RoyalChalicesBlock.CHALICES, count -> Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()).withSuffix("_" + count))))
            .defaultItem(RoyalDyedBlockItem::new)
            .recipe(RoyalFurnitureSet::royalFurnitureStationRecipe)
            .register();

    BlockEntry<RoyalFoodBlock> FOOD_0 = REGISTRAR
            .object("food_0")
            .block(RoyalFoodBlock::new)
            .copyInitialPropertiesFrom(() -> Blocks.CAKE)
            .strength(2.5F)
            .sound(SoundType.WOOL)
            .pushReaction(PushReaction.NORMAL)
            .blockState((lookup, entry) -> RoyalFurnitureSet.facingBlockState(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))))
            .defaultItem()
            .recipe(RoyalFurnitureSet::royalFurnitureStationRecipe)
            .register();
    BlockEntry<RoyalFoodBlock> FOOD_1 = REGISTRAR
            .object("food_1")
            .block(RoyalFoodBlock::new)
            .copyInitialPropertiesFrom(() -> Blocks.CAKE)
            .strength(2.5F)
            .sound(SoundType.WOOL)
            .pushReaction(PushReaction.NORMAL)
            .blockState((lookup, entry) -> RoyalFurnitureSet.facingBlockState(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))))
            .defaultItem()
            .recipe(RoyalFurnitureSet::royalFurnitureStationRecipe)
            .register();

    BlockEntry<RoyalPlatterBlock> PLATTER = REGISTRAR
            .object("platter")
            .block(RoyalPlatterBlock::new)
            .copyInitialPropertiesFrom(() -> Blocks.IRON_BLOCK)
            .strength(2.5F)
            .sound(SoundType.METAL)
            .requiresCorrectToolForDrops()
            .blockState((lookup, entry) -> RoyalFurnitureSet.stackedBlockState(entry.value(), RoyalPlatterBlock.PLATTER, count -> Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()).withSuffix("_" + count))))
            .defaultItem()
            .recipe(RoyalFurnitureSet::royalFurnitureStationRecipe)
            .register();

    BlockEntry<RoyalFloorCushionBlock> FLOOR_CUSHION = REGISTRAR
            .object("floor_cushion")
            .block(RoyalFloorCushionBlock::new)
            .copyInitialPropertiesFrom(() -> Blocks.OAK_PLANKS)
            .strength(2.5F)
            .sound(SoundType.WOOD)
            .blockState((lookup, entry) -> RoyalFurnitureSet.facingBlockState(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))))
            .defaultItem(RoyalDyedBlockItem::new)
            .recipe(RoyalFurnitureSet::royalFurnitureStationRecipe)
            .register();

    // Single-tall mirror (block and model both "small").
    BlockEntry<RoyalWallMirrorSmallBlock> WALL_MIRROR_SMALL = REGISTRAR
            .object("wall_mirror_small")
            .block(RoyalWallMirrorSmallBlock::new)
            .copyInitialPropertiesFrom(() -> Blocks.OAK_PLANKS)
            .strength(2.5F)
            .sound(SoundType.WOOD)
            .blockState((lookup, entry) -> RoyalFurnitureSet.facingBlockState(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))))
            .defaultItem(RoyalDyedBlockItem::new)
            .lang("en_us", "Small Wall Mirror")
            .recipe(RoyalFurnitureSet::royalFurnitureStationRecipe)
            .register();
    // Two-tall mirror (block and model both "large"), root at the top block.
    BlockEntry<RoyalWallMirrorLargeBlock> WALL_MIRROR_LARGE = REGISTRAR
            .object("wall_mirror_large")
            .block(RoyalWallMirrorLargeBlock::new)
            .copyInitialPropertiesFrom(() -> Blocks.OAK_PLANKS)
            .strength(2.5F)
            .sound(SoundType.WOOD)
            .blockState((lookup, entry) -> RoyalFurnitureSet.facingBlockState(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))))
            .defaultItem(RoyalDyedBlockItem::new)
            .lang("en_us", "Large Wall Mirror")
            .recipe(RoyalFurnitureSet::royalFurnitureStationRecipe)
            .register();
    // endregion

    // endregion

    // Block entities: shared common implementations, registered against this set's blocks.
    BlockEntityEntry<SmallContainerBlockEntity> SMALL_CONTAINER_BLOCK_ENTITY = FurnitureSets.smallContainer(REGISTRAR, DRAWER, LOCKBOX, DESK_LEFT, DESK_RIGHT).lang("en_us", "Royal Small Container").register();
    BlockEntityEntry<MediumContainerBlockEntity> MEDIUM_CONTAINER_BLOCK_ENTITY = FurnitureSets.mediumContainer(REGISTRAR, DRESSER, COUNTER).lang("en_us", "Royal Medium Container").register();
    BlockEntityEntry<LargeContainerBlockEntity> LARGE_CONTAINER_BLOCK_ENTITY = FurnitureSets.largeContainer(REGISTRAR, CHEST, WARDROBE_BOTTOM).lang("en_us", "Royal Large Container").register();
    BlockEntityEntry<BookshelfBlockEntity> BOOKSHELF_BLOCK_ENTITY = REGISTRAR.object("bookshelf").blockEntity(BookshelfBlockEntity::new).validBlocks(BOOKSHELF).lang("en_us", "Royal Bookshelf").register();
    BlockEntityEntry<RoyalOvenBlockEntity> OVEN_BLOCK_ENTITY = REGISTRAR.object("oven").blockEntity(RoyalOvenBlockEntity::new).validBlocks(OVEN).lang("en_us", "Royal Oven").register();

    RegistryEntry<CreativeModeTab> CREATIVE_MODE_TAB = FurnitureSets.creativeModeTab(REGISTRAR, "Royal Furniture-Set", () -> BED_SINGLE::asStack);

    default void bootstrap()
    {
        CreativeModeTabHooks.get().modify(FantasyFurniture.CREATIVE_MODE_TAB.getRegistryKey(), output -> REGISTRAR
                .getAll(Registries.ITEM)
                .stream()
                .filter(RegistryEntry::isBound)
                .map(ItemEntry::cast)
                .forEach(output::accept)
        );

        REGISTRAR.register();
        registerGenerators();
    }

    private void registerGenerators()
    {
        var descriptionKey = "pack.%s.description".formatted(ID);

        ProviderTypes.LANGUAGES.addListener(ID, (provider, lookup) ->
        {
            var builder = provider
                    .enUS()
                        .add(descriptionKey, "Fantasy's Furniture - Royal")
                        .add(((TranslatableContents) JEI_NAME.getContents()).getKey(), "Royal Furniture Set")
                        .add("item.%s.crown".formatted(ID), "Royal Crown");

            // Dyeable tooltip key for every dyeable block of this set:
            // text.dyeable.<block description id> = "Dyeable".
            REGISTRAR.getAll(Registries.BLOCK)
                    .stream()
                    .map(RegistryEntry::value)
                    .filter(block -> DyeColorBlockComponent.hasDyeColor(block.defaultBlockState()))
                    .forEach(block -> builder.add(DyeColorBlockComponent.TRANSLATION_KEY_PREFIX + block.getDescriptionId(), "Dyeable"));

            builder.end();
        });

        ProviderTypes.registerDefaultMcMetaGenerator(ID, Component.translatable(descriptionKey));
    }

    static MultiVariantBuilder facingBlockState(Block block, Variant base)
    {
        return MultiVariantBuilder
                .builder(block, base)
                .with(FurnitureSets.facingProperties());
    }

    static MultiVariantBuilder stackedBlockState(
            Block block,
            IntegerProperty property,
            java.util.function.Function<Integer, Variant> variantFactory
    )
    {
        return MultiVariantBuilder
                .builder(block)
                .with(PropertyDispatch.property(property).generate(variantFactory));
    }

    static void royalFurnitureStationRecipe(RecipeProvider provider, ProviderLookup lookup, BlockEntry<?> entry)
    {
        saveRoyalFurnitureStationRecipe(provider, entry, entry.getRegistryName());
    }

    static void royalItemFurnitureStationRecipe(RecipeProvider provider, ProviderLookup lookup, ItemEntry<?> entry)
    {
        saveRoyalFurnitureStationRecipe(provider, entry, entry.getRegistryName());
    }

    private static void saveRoyalFurnitureStationRecipe(RecipeProvider provider, ItemLike result, ResourceLocation registryName)
    {
        FurnitureStationRecipe.builder(RecipeCategory.MISC, PLANKS_MATERIAL, STONE_MATERIAL, result)
                .unlockedBy("has_planks", provider.has(Items.OAK_PLANKS))
                .unlockedBy("has_stone", provider.has(Items.STONE))
                .group("furniture_set/royal")
                .save(provider, registryName);
    }
}
