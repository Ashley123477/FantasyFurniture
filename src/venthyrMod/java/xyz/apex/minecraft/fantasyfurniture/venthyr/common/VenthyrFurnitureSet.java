package xyz.apex.minecraft.fantasyfurniture.venthyr.common;

import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.models.model.ModelLocationUtils;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CarpetBlock;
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
import xyz.apex.minecraft.fantasyfurniture.internal.core.Tags;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.hook.CreativeModeTabHooks;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.multiblock.MultiBlockType;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.AbstractRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.Registrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.builder.BlockBuilder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.entry.BlockEntityEntry;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.entry.BlockEntry;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.entry.ItemEntry;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.entry.RegistryEntry;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.factory.BlockFactory;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.ProviderLookup;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.ProviderTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.RecipeProvider;

import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.state.MultiVariantBuilder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.state.PropertyDispatch;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.state.Variant;
import xyz.apex.minecraft.fantasyfurniture.venthyr.common.block.*;
import xyz.apex.minecraft.fantasyfurniture.venthyr.common.block.entity.VenthyrOvenBlockEntity;
import xyz.apex.minecraft.fantasyfurniture.venthyr.common.block.entity.VenthyrWidowBloomBlockEntity;
import xyz.apex.minecraft.fantasyfurniture.venthyr.common.item.VenthyrWidowBloomBlockItem;

@ApiStatus.NonExtendable
public interface VenthyrFurnitureSet
{
    Logger LOGGER = LogManager.getLogger();
    String ID = "fantasyfurniture_venthyr";

    VenthyrFurnitureSet INSTANCE = Services.singleton(VenthyrFurnitureSet.class);

    Registrar REGISTRAR = Registrar.create(ID);
    Component JEI_NAME = Component.translatable("gui.jei.category.furniture_set.venthyr");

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

    Ingredient PLANKS_MATERIAL = Ingredient.of(net.minecraft.tags.ItemTags.PLANKS);
    Ingredient STONE_MATERIAL = Ingredient.of(net.minecraft.tags.ItemTags.STONE_CRAFTING_MATERIALS);

    // region: Blocks
    BlockEntry<Block> WOOL = FurnitureSets.wool(REGISTRAR, Block::new).lang("en_us", "Venthyr Wool").recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe).register();
    BlockEntry<CarpetBlock> CARPET = FurnitureSets.carpet(REGISTRAR, CarpetBlock::new, WOOL).lang("en_us", "Venthyr Carpet").recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe).register();

    BlockEntry<VenthyrWallLightBlock> WALL_LIGHT = FurnitureSets.wallLight(REGISTRAR, WOOD_TYPE, VenthyrWallLightBlock::new).lang("en_us", "Venthyr Wall Light").recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe).renderType(() -> RenderType::cutout).register();
    BlockEntry<VenthyrFloorLightBlock> FLOOR_LIGHT = FurnitureSets.floorLight(REGISTRAR, WOOD_TYPE, VenthyrFloorLightBlock::new).lang("en_us", "Venthyr Floor Light").recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe).register();

    BlockEntry<VenthyrTableSmallBlock> TABLE_SMALL = FurnitureSets.tableSmall(REGISTRAR, WOOD_TYPE, VenthyrTableSmallBlock::new, "").lang("en_us", "Venthyr Table Small").recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe).register();
    BlockEntry<VenthyrTableWideBlock> TABLE_WIDE = FurnitureSets.tableWide(REGISTRAR, WOOD_TYPE, VenthyrTableWideBlock::new, "").lang("en_us", "Venthyr Table Wide").recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe).register();
    BlockEntry<VenthyrTableLargeBlock> TABLE_LARGE = FurnitureSets.tableLarge(REGISTRAR, WOOD_TYPE, VenthyrTableLargeBlock::new, "").lang("en_us", "Venthyr Table Large").recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe).register();
    // Venthyr-only fancy tables: same blocks as the plain tables, distinct models.
    BlockEntry<VenthyrTableSmallFancyBlock> TABLE_SMALL_FANCY = VenthyrFurnitureSet.fancyTable(REGISTRAR, WOOD_TYPE, "table_small_fancy", VenthyrTableSmallFancyBlock::new).lang("en_us", "Venthyr Table Small Fancy").recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe).register();
    BlockEntry<VenthyrTableWideFancyBlock> TABLE_WIDE_FANCY = VenthyrFurnitureSet.fancyTable(REGISTRAR, WOOD_TYPE, "table_wide_fancy", VenthyrTableWideFancyBlock::new).lang("en_us", "Venthyr Table Wide Fancy").recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe).register();
    BlockEntry<VenthyrTableLargeFancyBlock> TABLE_LARGE_FANCY = VenthyrFurnitureSet.fancyTable(REGISTRAR, WOOD_TYPE, "table_large_fancy", VenthyrTableLargeFancyBlock::new).lang("en_us", "Venthyr Table Large Fancy").recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe).register();

    BlockEntry<VenthyrStoolBlock> STOOL = FurnitureSets.stool(REGISTRAR, WOOD_TYPE, VenthyrStoolBlock::new).lang("en_us", "Venthyr Stool").recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe).register();
    BlockEntry<VenthyrCushionBlock> CUSHION = FurnitureSets.cushion(REGISTRAR, WOOD_TYPE, VenthyrCushionBlock::new).lang("en_us", "Venthyr Cushion").recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe).register();

    BlockEntry<VenthyrPaintingSmallBlock> PAINTING_SMALL = FurnitureSets.paintingSmall(REGISTRAR, WOOD_TYPE, VenthyrPaintingSmallBlock::new).lang("en_us", "Venthyr Painting Small").recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe).register();
    BlockEntry<VenthyrPaintingWideBlock> PAINTING_WIDE = FurnitureSets.paintingWide(REGISTRAR, WOOD_TYPE, VenthyrPaintingWideBlock::new).lang("en_us", "Venthyr Painting Wide").recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe).register();

    BlockEntry<VenthyrDrawerBlock> DRAWER = FurnitureSets.drawer(REGISTRAR, WOOD_TYPE, VenthyrDrawerBlock::new, "").lang("en_us", "Venthyr Drawer").recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe).register();
    BlockEntry<VenthyrShelfBlock> SHELF = FurnitureSets.shelf(REGISTRAR, WOOD_TYPE, VenthyrShelfBlock::new).lang("en_us", "Venthyr Shelf").recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe).register();
    BlockEntry<VenthyrSofaBlock> SOFA = FurnitureSets.sofa(REGISTRAR, WOOD_TYPE, VenthyrSofaBlock::new).lang("en_us", "Venthyr Sofa").recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe).register();

    BlockEntry<VenthyrDeskLeftBlock> DESK_LEFT = FurnitureSets.deskLeft(REGISTRAR, WOOD_TYPE, VenthyrDeskLeftBlock::new).lang("en_us", "Venthyr Desk Left").recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe).register();
    BlockEntry<VenthyrDeskRightBlock> DESK_RIGHT = FurnitureSets.deskRight(REGISTRAR, WOOD_TYPE, VenthyrDeskRightBlock::new).lang("en_us", "Venthyr Desk Right").recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe).register();
    BlockEntry<VenthyrChairBlock> CHAIR = FurnitureSets.chair(REGISTRAR, WOOD_TYPE, VenthyrChairBlock::new).lang("en_us", "Venthyr Chair").recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe).register();

    BlockEntry<VenthyrBenchBlock> BENCH = FurnitureSets.bench(REGISTRAR, WOOD_TYPE, VenthyrBenchBlock::new).lang("en_us", "Venthyr Bench").recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe).register();
    BlockEntry<VenthyrBookshelfBlock> BOOKSHELF = FurnitureSets.bookshelf(REGISTRAR, WOOD_TYPE, VenthyrBookshelfBlock::new).lang("en_us", "Venthyr Bookshelf").recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe).register();

    BlockEntry<VenthyrChestBlock> CHEST = FurnitureSets.chest(REGISTRAR, WOOD_TYPE, VenthyrChestBlock::new).lang("en_us", "Venthyr Chest").recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe).register();
    BlockEntry<VenthyrDresserBlock> DRESSER = FurnitureSets.dresser(REGISTRAR, WOOD_TYPE, VenthyrDresserBlock::new).lang("en_us", "Venthyr Dresser").recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe).register();

    BlockEntry<VenthyrWardrobeBottomBlock> WARDROBE_BOTTOM = FurnitureSets.wardrobeBottom(REGISTRAR, WOOD_TYPE, VenthyrWardrobeBottomBlock::new).lang("en_us", "Venthyr Wardrobe Bottom").recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe).register();
    BlockEntry<VenthyrWardrobeTopBlock> WARDROBE_TOP = FurnitureSets.wardrobeTop(REGISTRAR, WOOD_TYPE, VenthyrWardrobeTopBlock::new).lang("en_us", "Venthyr Wardrobe Top").recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe).register();

    BlockEntry<VenthyrBedSingleBlock> BED_SINGLE = FurnitureSets.bedSingle(REGISTRAR, WOOD_TYPE, VenthyrBedSingleBlock::new, "", FurnitureSets.bedItemDisplay(false))
            .lang("en_us", "Venthyr Bed Single")
            .recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe)
            .register();
    BlockEntry<VenthyrBedDoubleBlock> BED_DOUBLE = FurnitureSets.bedDouble(REGISTRAR, WOOD_TYPE, VenthyrBedDoubleBlock::new, "", FurnitureSets.bedItemDisplay(true))
            .lang("en_us", "Venthyr Bed Double")
            .recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe)
            .register();

    BlockEntry<VenthyrChandelierLightBlock> CHANDELIER = FurnitureSets.chandelier(REGISTRAR, WOOD_TYPE, VenthyrChandelierLightBlock::new).lang("en_us", "Venthyr Chandelier").recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe).renderType(() -> RenderType::cutout).register();

    BlockEntry<VenthyrDoorSingleBlock> DOOR_SINGLE = FurnitureSets.doorSingle(REGISTRAR, WOOD_TYPE, VenthyrDoorSingleBlock::new).lang("en_us", "Venthyr Door Single").recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe).register();
    BlockEntry<VenthyrDoorDoubleBlock> DOOR_DOUBLE = FurnitureSets.doorDouble(REGISTRAR, WOOD_TYPE, VenthyrDoorDoubleBlock::new).lang("en_us", "Venthyr Door Double").recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe).register();

    BlockEntry<VenthyrLockboxBlock> LOCKBOX = FurnitureSets.lockbox(REGISTRAR, WOOD_TYPE, VenthyrLockboxBlock::new).lang("en_us", "Venthyr Lockbox").recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe).register();
    BlockEntry<VenthyrCounterBlock> COUNTER = FurnitureSets.counter(REGISTRAR, WOOD_TYPE, VenthyrCounterBlock::new).lang("en_us", "Venthyr Counter").recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe).register();
    BlockEntry<VenthyrOvenBlock> OVEN = FurnitureSets.oven(REGISTRAR, WOOD_TYPE, VenthyrOvenBlock::new)
            .sound(SoundType.STONE)
            .tag(BlockTags.MINEABLE_WITH_PICKAXE)
            .lang("en_us", "Venthyr Oven")
            .recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe)
            .renderType(() -> RenderType::cutout)
            .register();

    // region: Venthyr decorations
    // The widow bloom is wearable (head slot) as well as placeable. Its item model is the
    // builtin/entity marker, rendered by a custom client item renderer extension.
    BlockEntry<VenthyrWidowBloomBlock> WIDOW_BLOOM = REGISTRAR
            .object("widow_bloom")
            .block(VenthyrWidowBloomBlock::new)
            .copyInitialPropertiesFrom(() -> Blocks.STONE)
            .strength(2.5F)
            .tag(BlockTags.MINEABLE_WITH_PICKAXE)
            .blockState((lookup, entry) -> MultiVariantBuilder
                    .builder(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value())))
                    .with(FurnitureSets.facingProperties())
            )
            .item(VenthyrWidowBloomBlockItem::new)
            .model((provider, lookup, entry) -> provider.entity(entry.value())
                    .transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND)
                    .rotation(75F, 45F, 0F)
                    .translation(0F, 3F, 4F)
                    .scale(.375F)
                    .end()
                    .transform(ItemDisplayContext.THIRD_PERSON_LEFT_HAND)
                    .rotation(75F, 45F, 0F)
                    .translation(0F, 3F, 4F)
                    .scale(.375F)
                    .end()
                    .transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND)
                    .rotation(0F, 135F, 0F)
                    .translation(0F, 7F, 0F)
                    .scale(.4F)
                    .end()
                    .transform(ItemDisplayContext.FIRST_PERSON_LEFT_HAND)
                    .rotation(0F, 135F, 0F)
                    .translation(0F, 7F, 0F)
                    .scale(.4F)
                    .end()
                    .transform(ItemDisplayContext.HEAD)
                    .translation(0F, 30F, 0F)
                    .end()
                    .transform(ItemDisplayContext.GROUND)
                    .translation(0F, 6F, 0F)
                    .scale(.25F)
                    .end()
                    .transform(ItemDisplayContext.FIXED)
                    .rotation(-90F, 0F, 0F)
                    .translation(0F, 0F, -23F)
                    .end()
                    .transform(ItemDisplayContext.GUI)
                    .rotation(30F, -135F, 0F)
                    .translation(0F, 3F, 0F)
                    .scale(.5F)
                    .end()
            )
            .recipe(VenthyrFurnitureSet::venthyrItemFurnitureStationRecipe)
            .build()
            .lang("en_us", "Widowbloom Vase")
            .register();

    BlockEntry<VenthyrChalicesBlock> CHALICES = REGISTRAR
            .object("chalices")
            .block(VenthyrChalicesBlock::new)
            .copyInitialPropertiesFrom(() -> Blocks.IRON_BLOCK)
            .strength(2.5F)
            .sound(SoundType.METAL)
            .requiresCorrectToolForDrops()
            .tag(BlockTags.MINEABLE_WITH_PICKAXE)
            .blockState((lookup, entry) -> VenthyrFurnitureSet.stackedBlockState(entry.value(), VenthyrChalicesBlock.CHALICES, count -> Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()).withSuffix("_" + count))))
            .defaultItem()
            .lang("en_us", "Venthyr Chalices")
            .recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe)
            .register();

    BlockEntry<VenthyrTomesBlock> TOMES = REGISTRAR
            .object("tomes")
            .block(VenthyrTomesBlock::new)
            .copyInitialPropertiesFrom(() -> Blocks.OAK_PLANKS)
            .strength(2.5F)
            .sound(SoundType.WOOD)
            .blockState((lookup, entry) -> VenthyrFurnitureSet.stackedBlockState(entry.value(), VenthyrTomesBlock.TOMES, count -> Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()).withSuffix("_" + count))))
            .defaultItem()
            .lang("en_us", "Venthyr Tomes")
            .recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe)
            .register();

    BlockEntry<VenthyrTeaCupsBlock> TEA_CUPS = REGISTRAR
            .object("tea_cups")
            .block(VenthyrTeaCupsBlock::new)
            .copyInitialPropertiesFrom(() -> Blocks.OAK_PLANKS)
            .strength(2.5F)
            .sound(SoundType.WOOD)
            .blockState((lookup, entry) -> VenthyrFurnitureSet.stackedBlockState(entry.value(), VenthyrTeaCupsBlock.TEA_CUPS, count -> Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()).withSuffix("_" + count))))
            .defaultItem()
            .lang("en_us", "Venthyr Tea Cups")
            .recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe)
            .register();

    BlockEntry<VenthyrPlatterBlock> PLATTER = REGISTRAR
            .object("platter")
            .block(VenthyrPlatterBlock::new)
            .copyInitialPropertiesFrom(() -> Blocks.IRON_BLOCK)
            .strength(2.5F)
            .sound(SoundType.METAL)
            .requiresCorrectToolForDrops()
            .blockState((lookup, entry) -> VenthyrFurnitureSet.stackedBlockState(entry.value(), VenthyrPlatterBlock.PLATTER, count -> Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()).withSuffix("_" + count))))
            .defaultItem()
            .lang("en_us", "Venthyr Platter")
            .recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe)
            .register();

    BlockEntry<VenthyrFoodBlock> FOOD_0 = REGISTRAR
            .object("food_0")
            .block(VenthyrFoodBlock::new)
            .copyInitialPropertiesFrom(() -> Blocks.CAKE)
            .strength(2.5F)
            .sound(SoundType.WOOL)
            .pushReaction(PushReaction.NORMAL)
            .blockState((lookup, entry) -> VenthyrFurnitureSet.facingBlockState(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))))
            .defaultItem()
            .lang("en_us", "Venthyr Food 1")
            .recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe)
            .register();
    BlockEntry<VenthyrFoodBlock> FOOD_1 = REGISTRAR
            .object("food_1")
            .block(VenthyrFoodBlock::new)
            .copyInitialPropertiesFrom(() -> Blocks.CAKE)
            .strength(2.5F)
            .sound(SoundType.WOOL)
            .pushReaction(PushReaction.NORMAL)
            .blockState((lookup, entry) -> VenthyrFurnitureSet.facingBlockState(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))))
            .defaultItem()
            .lang("en_us", "Venthyr Food 2")
            .recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe)
            .register();

    BlockEntry<VenthyrTeaSetBlock> TEA_SET = REGISTRAR
            .object("tea_set")
            .block(VenthyrTeaSetBlock::new)
            .copyInitialPropertiesFrom(() -> Blocks.OAK_PLANKS)
            .sound(WOOD_TYPE.soundType())
            .blockState((lookup, entry) -> VenthyrFurnitureSet.facingBlockState(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))))
            .defaultItem()
            .lang("en_us", "Venthyr Tea Set")
            .recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe)
            .register();

    BlockEntry<VenthyrBannerBlock> BANNER = REGISTRAR
            .object("banner")
            .block(VenthyrBannerBlock::new)
            .copyInitialPropertiesFrom(() -> Blocks.OAK_PLANKS)
            .sound(WOOD_TYPE.soundType())
            .blockState((lookup, entry) -> VenthyrFurnitureSet.facingBlockState(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))))
            .defaultItem()
            .lang("en_us", "Venthyr Banner")
            .recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe)
            .register();

    BlockEntry<VenthyrCandlesBlock> CANDLES = REGISTRAR
            .object("candles")
            .block(VenthyrCandlesBlock::new)
            .copyInitialPropertiesFrom(() -> Blocks.OAK_PLANKS)
            .strength(.1F)
            .sound(SoundType.CANDLE)
            .lightLevel(state -> !state.getOptionalValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.WATERLOGGED).orElse(false) && state.getOptionalValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.LIT).orElse(false) ? 13 : 0)
            .tag(BlockTags.CANDLES)
            .blockState((lookup, entry) -> VenthyrFurnitureSet.facingBlockState(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))))
            .defaultItem()
            .lang("en_us", "Venthyr Candles")
            .recipe(VenthyrFurnitureSet::venthyrFurnitureStationRecipe)
            .register();
    // endregion

    // endregion

    // Block entities: shared common implementations, registered against this set's blocks.
    BlockEntityEntry<SmallContainerBlockEntity> SMALL_CONTAINER_BLOCK_ENTITY = FurnitureSets.smallContainer(REGISTRAR, DRAWER, LOCKBOX, DESK_LEFT, DESK_RIGHT).lang("en_us", "Venthyr Small Container").register();
    BlockEntityEntry<MediumContainerBlockEntity> MEDIUM_CONTAINER_BLOCK_ENTITY = FurnitureSets.mediumContainer(REGISTRAR, DRESSER, COUNTER).lang("en_us", "Venthyr Medium Container").register();
    BlockEntityEntry<LargeContainerBlockEntity> LARGE_CONTAINER_BLOCK_ENTITY = FurnitureSets.largeContainer(REGISTRAR, CHEST, WARDROBE_BOTTOM).lang("en_us", "Venthyr Large Container").register();
    BlockEntityEntry<BookshelfBlockEntity> BOOKSHELF_BLOCK_ENTITY = REGISTRAR.object("bookshelf").blockEntity(BookshelfBlockEntity::new).validBlocks(BOOKSHELF).lang("en_us", "Venthyr Bookshelf").register();
    BlockEntityEntry<VenthyrOvenBlockEntity> OVEN_BLOCK_ENTITY = REGISTRAR.object("oven").blockEntity(VenthyrOvenBlockEntity::new).validBlocks(OVEN).lang("en_us", "Venthyr Oven").register();
    BlockEntityEntry<VenthyrWidowBloomBlockEntity> WIDOW_BLOOM_BLOCK_ENTITY = REGISTRAR
            .object("widow_bloom")
            .blockEntity(VenthyrWidowBloomBlockEntity::new)
            .validBlocks(WIDOW_BLOOM)
            .lang("en_us", "Widowbloom Vase")
            .register();

    RegistryEntry<CreativeModeTab> CREATIVE_MODE_TAB = FurnitureSets.creativeModeTab(REGISTRAR, "Venthyr Furniture-Set", () -> BED_SINGLE::asStack);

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
                            .add(descriptionKey, "Fantasy's Furniture - Venthyr")
                            .add(((TranslatableContents) JEI_NAME.getContents()).getKey(), "Venthyr Furniture Set");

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

    static void venthyrFurnitureStationRecipe(RecipeProvider provider, ProviderLookup lookup, BlockEntry<?> entry)
    {
        saveVenthyrFurnitureStationRecipe(provider, entry, entry.getRegistryName());
    }

    static void venthyrItemFurnitureStationRecipe(RecipeProvider provider, ProviderLookup lookup, ItemEntry<?> entry)
    {
        saveVenthyrFurnitureStationRecipe(provider, entry, entry.getRegistryName());
    }

    private static void saveVenthyrFurnitureStationRecipe(RecipeProvider provider, ItemLike result, ResourceLocation registryName)
    {
        FurnitureStationRecipe.builder(RecipeCategory.MISC, PLANKS_MATERIAL, STONE_MATERIAL, result)
                .unlockedBy("has_planks", provider.has(Items.OAK_PLANKS))
                .unlockedBy("has_stone", provider.has(Items.STONE))
                .group("furniture_set/venthyr")
                .save(provider, registryName);
    }

    // A fancy table: plain table behavior under a flat *_fancy object name.
    static <R extends AbstractRegistrar<R>, B extends Block> BlockBuilder<R, B, R> fancyTable(
            R registrar,
            WoodType woodType,
            String name,
            BlockFactory<B> blockFactory
    )
    {
        return registrar
                .object(name)
                .block(blockFactory)
                .copyInitialPropertiesFrom(() -> Blocks.OAK_PLANKS)
                .sound(woodType.soundType())
                .blockState((lookup, entry) -> MultiVariantBuilder
                        .builder(
                                entry.value(),
                                Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))
                        )
                        .with(FurnitureSets.facingProperties())
                )
                .tag(BlockTags.MINEABLE_WITH_AXE, Tags.Blocks.PLACEMENT_VISUALIZER)
                .defaultItem()
        ;
    }
}
