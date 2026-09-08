package xyz.apex.minecraft.fantasyfurniture.necrolord.common;

import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.models.model.ModelLocationUtils;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CarpetBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.WoodType;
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
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.state.Variant;
import xyz.apex.minecraft.fantasyfurniture.necrolord.common.block.*;
import xyz.apex.minecraft.fantasyfurniture.necrolord.common.block.entity.NecrolordOvenBlockEntity;

@ApiStatus.NonExtendable
public interface NecrolordFurnitureSet
{
    Logger LOGGER = LogManager.getLogger();
    String ID = "fantasyfurniture_necrolord";

    NecrolordFurnitureSet INSTANCE = Services.singleton(NecrolordFurnitureSet.class);

    Registrar REGISTRAR = Registrar.create(ID);
    Component JEI_NAME = Component.translatable("gui.jei.category.furniture_set.necrolord");

    WoodType WOOD_TYPE = FurnitureSets.woodType(REGISTRAR, builder -> builder.copyFrom(WoodType.OAK));

    // Model frame multiblocks: positions are in the model frame (FACING = NORTH, no rotation),
    // root at the origin (negative offsets allowed).
    MultiBlockType MB_2TALL = MultiBlockType.builder().renderAtOriginOnly().modelFrame().withPositions(new BlockPos(0, 0, 0), new BlockPos(0, 1, 0)).build();
    MultiBlockType MB_2WIDE = MultiBlockType.builder().renderAtOriginOnly().modelFrame().withPositions(new BlockPos(0, 0, 0), new BlockPos(-1, 0, 0)).build();
    // Two by two (table large): pattern root is the +x/-z corner of the drawn model.
    MultiBlockType MB_2x2 = MultiBlockType.builder().renderAtOriginOnly().modelFrame().withPositions(new BlockPos(0, 0, 0), new BlockPos(-1, 0, 0), new BlockPos(0, 0, 1), new BlockPos(-1, 0, 1)).build();
    MultiBlockType MB_2x2x1 = MultiBlockType.builder().renderAtOriginOnly().modelFrame().withPositions(new BlockPos(0, 0, 0), new BlockPos(-1, 0, 0), new BlockPos(0, 1, 0), new BlockPos(-1, 1, 0)).build();
    // Beds: the pillow end is the far end of the pattern (head index 1, or 2 and 3 for doubles).
    MultiBlockType MB_BED_SINGLE = MultiBlockType.builder().renderAtOriginOnly().modelFrame().withPositions(new BlockPos(0, 0, 0), new BlockPos(0, 0, 1)).build();
    MultiBlockType MB_BED_DOUBLE = MultiBlockType.builder().renderAtOriginOnly().modelFrame().withPositions(new BlockPos(0, 0, 0), new BlockPos(-1, 0, 0), new BlockPos(0, 0, 1), new BlockPos(-1, 0, 1)).build();

    Ingredient PLANKS_MATERIAL = Ingredient.of(
            Blocks.OAK_PLANKS.asItem(), Blocks.SPRUCE_PLANKS.asItem(), Blocks.BIRCH_PLANKS.asItem(), Blocks.JUNGLE_PLANKS.asItem(),
            Blocks.ACACIA_PLANKS.asItem(), Blocks.DARK_OAK_PLANKS.asItem(), Blocks.MANGROVE_PLANKS.asItem(), Blocks.CHERRY_PLANKS.asItem()
    );
    Ingredient STONE_MATERIAL = Ingredient.of(Blocks.STONE.asItem(), Blocks.COBBLESTONE.asItem());

    // region: Blocks
    BlockEntry<Block> WOOL = FurnitureSets.wool(REGISTRAR, Block::new).lang("en_us", "Necrolord Wool").recipe(NecrolordFurnitureSet::necrolordFurnitureStationRecipe).register();
    BlockEntry<CarpetBlock> CARPET = FurnitureSets.carpet(REGISTRAR, CarpetBlock::new, WOOL).lang("en_us", "Necrolord Carpet").recipe(NecrolordFurnitureSet::necrolordFurnitureStationRecipe).register();

    BlockEntry<NecrolordWallLightBlock> WALL_LIGHT = FurnitureSets.wallLight(REGISTRAR, WOOD_TYPE, NecrolordWallLightBlock::new).lang("en_us", "Necrolord Wall Light").recipe(NecrolordFurnitureSet::necrolordFurnitureStationRecipe).renderType(() -> RenderType::cutout).register();
    // Two-tall floor light, root at the bottom.
    BlockEntry<NecrolordFloorLightBlock> FLOOR_LIGHT = FurnitureSets.floorLightMulti(REGISTRAR, WOOD_TYPE, NecrolordFloorLightBlock::new, "").lang("en_us", "Necrolord Floor Light").recipe(NecrolordFurnitureSet::necrolordFurnitureStationRecipe).register();

    BlockEntry<NecrolordTableSmallBlock> TABLE_SMALL = FurnitureSets.tableSmall(REGISTRAR, WOOD_TYPE, NecrolordTableSmallBlock::new, "").lang("en_us", "Necrolord Table Small").recipe(NecrolordFurnitureSet::necrolordFurnitureStationRecipe).register();
    BlockEntry<NecrolordTableWideBlock> TABLE_WIDE = FurnitureSets.tableWide(REGISTRAR, WOOD_TYPE, NecrolordTableWideBlock::new, "").lang("en_us", "Necrolord Table Wide").recipe(NecrolordFurnitureSet::necrolordFurnitureStationRecipe).register();
    BlockEntry<NecrolordTableLargeBlock> TABLE_LARGE = FurnitureSets.tableLarge(REGISTRAR, WOOD_TYPE, NecrolordTableLargeBlock::new, "").lang("en_us", "Necrolord Table Large").recipe(NecrolordFurnitureSet::necrolordFurnitureStationRecipe).register();

    BlockEntry<NecrolordStoolBlock> STOOL = FurnitureSets.stool(REGISTRAR, WOOD_TYPE, NecrolordStoolBlock::new).lang("en_us", "Necrolord Stool").recipe(NecrolordFurnitureSet::necrolordFurnitureStationRecipe).register();
    BlockEntry<NecrolordCushionBlock> CUSHION = FurnitureSets.cushion(REGISTRAR, WOOD_TYPE, NecrolordCushionBlock::new).lang("en_us", "Necrolord Cushion").recipe(NecrolordFurnitureSet::necrolordFurnitureStationRecipe).register();

    BlockEntry<NecrolordPaintingSmallBlock> PAINTING_SMALL = FurnitureSets.paintingSmall(REGISTRAR, WOOD_TYPE, NecrolordPaintingSmallBlock::new).lang("en_us", "Necrolord Painting Small").recipe(NecrolordFurnitureSet::necrolordFurnitureStationRecipe).register();
    BlockEntry<NecrolordPaintingWideBlock> PAINTING_WIDE = FurnitureSets.paintingWide(REGISTRAR, WOOD_TYPE, NecrolordPaintingWideBlock::new).lang("en_us", "Necrolord Painting Wide").recipe(NecrolordFurnitureSet::necrolordFurnitureStationRecipe).register();

    BlockEntry<NecrolordDrawerBlock> DRAWER = FurnitureSets.drawer(REGISTRAR, WOOD_TYPE, NecrolordDrawerBlock::new, "").lang("en_us", "Necrolord Drawer").recipe(NecrolordFurnitureSet::necrolordFurnitureStationRecipe).register();
    BlockEntry<NecrolordShelfBlock> SHELF = FurnitureSets.shelf(REGISTRAR, WOOD_TYPE, NecrolordShelfBlock::new).lang("en_us", "Necrolord Shelf").recipe(NecrolordFurnitureSet::necrolordFurnitureStationRecipe).register();
    BlockEntry<NecrolordSofaBlock> SOFA = FurnitureSets.sofa(REGISTRAR, WOOD_TYPE, NecrolordSofaBlock::new).lang("en_us", "Necrolord Sofa").recipe(NecrolordFurnitureSet::necrolordFurnitureStationRecipe).register();

    BlockEntry<NecrolordDeskLeftBlock> DESK_LEFT = FurnitureSets.deskLeft(REGISTRAR, WOOD_TYPE, NecrolordDeskLeftBlock::new).lang("en_us", "Necrolord Desk Left").recipe(NecrolordFurnitureSet::necrolordFurnitureStationRecipe).register();
    BlockEntry<NecrolordDeskRightBlock> DESK_RIGHT = FurnitureSets.deskRight(REGISTRAR, WOOD_TYPE, NecrolordDeskRightBlock::new).lang("en_us", "Necrolord Desk Right").recipe(NecrolordFurnitureSet::necrolordFurnitureStationRecipe).register();
    BlockEntry<NecrolordChairBlock> CHAIR = FurnitureSets.chair(REGISTRAR, WOOD_TYPE, NecrolordChairBlock::new).lang("en_us", "Necrolord Chair").recipe(NecrolordFurnitureSet::necrolordFurnitureStationRecipe).register();

    BlockEntry<NecrolordBenchBlock> BENCH = FurnitureSets.bench(REGISTRAR, WOOD_TYPE, NecrolordBenchBlock::new).lang("en_us", "Necrolord Bench").recipe(NecrolordFurnitureSet::necrolordFurnitureStationRecipe).register();
    BlockEntry<NecrolordBookshelfBlock> BOOKSHELF = FurnitureSets.bookshelf(REGISTRAR, WOOD_TYPE, NecrolordBookshelfBlock::new).lang("en_us", "Necrolord Bookshelf").recipe(NecrolordFurnitureSet::necrolordFurnitureStationRecipe).register();

    BlockEntry<NecrolordChestBlock> CHEST = FurnitureSets.chest(REGISTRAR, WOOD_TYPE, NecrolordChestBlock::new).lang("en_us", "Necrolord Chest").recipe(NecrolordFurnitureSet::necrolordFurnitureStationRecipe).register();
    BlockEntry<NecrolordDresserBlock> DRESSER = FurnitureSets.dresser(REGISTRAR, WOOD_TYPE, NecrolordDresserBlock::new).lang("en_us", "Necrolord Dresser").recipe(NecrolordFurnitureSet::necrolordFurnitureStationRecipe).register();

    BlockEntry<NecrolordWardrobeBottomBlock> WARDROBE_BOTTOM = FurnitureSets.wardrobeBottom(REGISTRAR, WOOD_TYPE, NecrolordWardrobeBottomBlock::new).lang("en_us", "Necrolord Wardrobe Bottom").recipe(NecrolordFurnitureSet::necrolordFurnitureStationRecipe).register();
    BlockEntry<NecrolordWardrobeTopBlock> WARDROBE_TOP = FurnitureSets.wardrobeTop(REGISTRAR, WOOD_TYPE, NecrolordWardrobeTopBlock::new).lang("en_us", "Necrolord Wardrobe Top").recipe(NecrolordFurnitureSet::necrolordFurnitureStationRecipe).register();

    BlockEntry<NecrolordBedSingleBlock> BED_SINGLE = FurnitureSets.bedSingle(REGISTRAR, WOOD_TYPE, NecrolordBedSingleBlock::new, "", FurnitureSets.bedItemDisplay(false))
            .lang("en_us", "Necrolord Bed Single")
            .recipe(NecrolordFurnitureSet::necrolordFurnitureStationRecipe)
            .register();
    BlockEntry<NecrolordBedDoubleBlock> BED_DOUBLE = FurnitureSets.bedDouble(REGISTRAR, WOOD_TYPE, NecrolordBedDoubleBlock::new, "", FurnitureSets.bedItemDisplay(true))
            .lang("en_us", "Necrolord Bed Double")
            .recipe(NecrolordFurnitureSet::necrolordFurnitureStationRecipe)
            .register();

    BlockEntry<NecrolordChandelierLightBlock> CHANDELIER = FurnitureSets.chandelier(REGISTRAR, WOOD_TYPE, NecrolordChandelierLightBlock::new).lang("en_us", "Necrolord Chandelier").recipe(NecrolordFurnitureSet::necrolordFurnitureStationRecipe).renderType(() -> RenderType::cutout).register();

    BlockEntry<NecrolordDoorSingleBlock> DOOR_SINGLE = FurnitureSets.doorSingle(REGISTRAR, WOOD_TYPE, NecrolordDoorSingleBlock::new).lang("en_us", "Necrolord Door Single").recipe(NecrolordFurnitureSet::necrolordFurnitureStationRecipe).register();
    BlockEntry<NecrolordDoorDoubleBlock> DOOR_DOUBLE = FurnitureSets.doorDouble(REGISTRAR, WOOD_TYPE, NecrolordDoorDoubleBlock::new).lang("en_us", "Necrolord Door Double").recipe(NecrolordFurnitureSet::necrolordFurnitureStationRecipe).register();

    BlockEntry<NecrolordLockboxBlock> LOCKBOX = FurnitureSets.lockbox(REGISTRAR, WOOD_TYPE, NecrolordLockboxBlock::new).lang("en_us", "Necrolord Lockbox").recipe(NecrolordFurnitureSet::necrolordFurnitureStationRecipe).register();
    BlockEntry<NecrolordCounterBlock> COUNTER = FurnitureSets.counter(REGISTRAR, WOOD_TYPE, NecrolordCounterBlock::new).lang("en_us", "Necrolord Counter").recipe(NecrolordFurnitureSet::necrolordFurnitureStationRecipe).register();
    // Firebox interior is static soul-fire baked into the model (no lit model), so the
    // block smolders constantly: LIT-gated light would leave the interior dark.
    BlockEntry<NecrolordOvenBlock> OVEN = FurnitureSets.oven(
                    REGISTRAR,
                    WOOD_TYPE,
                    NecrolordOvenBlock::new
            )
            .sound(SoundType.STONE)
            .tag(BlockTags.MINEABLE_WITH_PICKAXE)
            .lang("en_us", "Necrolord Oven")
            .recipe(NecrolordFurnitureSet::necrolordFurnitureStationRecipe)
            .renderType(() -> RenderType::cutout)
            .register();

    BlockEntry<NecrolordCandelabraBlock> CANDELABRA = REGISTRAR
            .object("candelabra")
            .block(NecrolordCandelabraBlock::new)
            .copyInitialPropertiesFrom(() -> Blocks.OAK_PLANKS)
            .sound(WOOD_TYPE.soundType())
            .lightLevel(14)
            .blockState((lookup, entry) -> NecrolordFurnitureSet.facingBlockState(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))))
            .defaultItem()
            .recipe(NecrolordFurnitureSet::necrolordFurnitureStationRecipe)
            .register();
    // endregion

    BlockEntityEntry<SmallContainerBlockEntity> SMALL_CONTAINER_BLOCK_ENTITY = FurnitureSets.smallContainer(REGISTRAR, DRAWER, LOCKBOX, DESK_LEFT, DESK_RIGHT).lang("en_us", "Necrolord Small Container").register();
    BlockEntityEntry<MediumContainerBlockEntity> MEDIUM_CONTAINER_BLOCK_ENTITY = FurnitureSets.mediumContainer(REGISTRAR, DRESSER, COUNTER).lang("en_us", "Necrolord Medium Container").register();
    BlockEntityEntry<LargeContainerBlockEntity> LARGE_CONTAINER_BLOCK_ENTITY = FurnitureSets.largeContainer(REGISTRAR, CHEST, WARDROBE_BOTTOM).lang("en_us", "Necrolord Large Container").register();
    BlockEntityEntry<BookshelfBlockEntity> BOOKSHELF_BLOCK_ENTITY = REGISTRAR.object("bookshelf").blockEntity(BookshelfBlockEntity::new).validBlocks(BOOKSHELF).lang("en_us", "Necrolord Bookshelf").register();
    BlockEntityEntry<NecrolordOvenBlockEntity> OVEN_BLOCK_ENTITY = REGISTRAR.object("oven").blockEntity(NecrolordOvenBlockEntity::new).validBlocks(OVEN).lang("en_us", "Necrolord Oven").register();

    RegistryEntry<CreativeModeTab> CREATIVE_MODE_TAB = FurnitureSets.creativeModeTab(REGISTRAR, "Necrolord Furniture-Set", () -> BED_SINGLE::asStack);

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
                            .add(descriptionKey, "Fantasy's Furniture - Necrolord")
                            .add(((TranslatableContents) JEI_NAME.getContents()).getKey(), "Necrolord Furniture Set");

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

    static void necrolordFurnitureStationRecipe(RecipeProvider provider, ProviderLookup lookup, BlockEntry<?> entry)
    {
        FurnitureStationRecipe.builder(RecipeCategory.MISC, PLANKS_MATERIAL, STONE_MATERIAL, entry)
                .unlockedBy("has_planks", provider.has(Items.OAK_PLANKS))
                .unlockedBy("has_stone", provider.has(Items.STONE))
                .group("furniture_set/necrolord")
                .save(provider, entry.getRegistryName());
    }
}