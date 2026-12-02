package xyz.apex.minecraft.fantasyfurniture.dunmer.common;

import xyz.apex.minecraft.fantasyfurniture.dunmer.common.block.*;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.state.PropertyDispatch;
import net.minecraft.data.models.model.ModelLocationUtils;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.state.MultiVariantBuilder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.state.Variant;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CarpetBlock;
import net.minecraft.world.level.block.state.properties.WoodType;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.dunmer.common.block.entity.DunmerCookingSpitBlockEntity;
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
import xyz.apex.minecraft.fantasyfurniture.common.block.component.FurnaceBlockComponent;
import xyz.apex.minecraft.fantasyfurniture.common.FantasyFurniture;
import xyz.apex.minecraft.fantasyfurniture.common.FurnitureSets;
import xyz.apex.minecraft.fantasyfurniture.common.block.entity.BookshelfBlockEntity;
import xyz.apex.minecraft.fantasyfurniture.common.block.entity.LargeContainerBlockEntity;
import xyz.apex.minecraft.fantasyfurniture.common.block.entity.MediumContainerBlockEntity;
import xyz.apex.minecraft.fantasyfurniture.common.block.entity.SmallContainerBlockEntity;
import xyz.apex.minecraft.fantasyfurniture.common.recipe.FurnitureStationRecipe;

@ApiStatus.NonExtendable
public interface DunmerFurnitureSet
{
    Logger LOGGER = LogManager.getLogger();
    String ID = "fantasyfurniture_dunmer";

    DunmerFurnitureSet INSTANCE = Services.singleton(DunmerFurnitureSet.class);

    Registrar REGISTRAR = Registrar.create(ID);
    Component JEI_NAME = Component.translatable("gui.jei.category.furniture_set.dunmer");

    WoodType WOOD_TYPE = FurnitureSets.woodType(REGISTRAR, builder -> builder.copyFrom(WoodType.OAK));

    // Model frame multiblocks: positions are in the model frame (FACING = NORTH, no rotation),
    // root at the origin (negative offsets allowed).
    MultiBlockType MB_2TALL = MultiBlockType.builder().renderAtOriginOnly().modelFrame().withPositions(new BlockPos(0, 0, 0), new BlockPos(0, 1, 0)).build();
    MultiBlockType MB_2WIDE = MultiBlockType.builder().renderAtOriginOnly().modelFrame().withPositions(new BlockPos(0, 0, 0), new BlockPos(-1, 0, 0)).build();
    MultiBlockType MB_2x2 = MultiBlockType.builder().renderAtOriginOnly().modelFrame().withPositions(new BlockPos(0, 0, 0), new BlockPos(-1, 0, 0), new BlockPos(0, 0, 1), new BlockPos(-1, 0, 1)).build();
    MultiBlockType MB_2x2x1 = MultiBlockType.builder().renderAtOriginOnly().modelFrame().withPositions(new BlockPos(0, 0, 0), new BlockPos(-1, 0, 0), new BlockPos(0, 1, 0), new BlockPos(-1, 1, 0)).build();
    MultiBlockType MB_BED_SINGLE = MultiBlockType.builder().renderAtOriginOnly().modelFrame().withPositions(new BlockPos(0, 0, 0), new BlockPos(0, 0, 1)).build();
    MultiBlockType MB_BED_DOUBLE = MultiBlockType.builder().renderAtOriginOnly().modelFrame().withPositions(new BlockPos(0, 0, 0), new BlockPos(-1, 0, 0), new BlockPos(0, 0, 1), new BlockPos(-1, 0, 1)).build();

    Ingredient PLANKS_MATERIAL = Ingredient.of(net.minecraft.tags.ItemTags.PLANKS);
    Ingredient STONE_MATERIAL = Ingredient.of(net.minecraft.tags.ItemTags.STONE_CRAFTING_MATERIALS);

    BlockEntry<Block> WOOL = FurnitureSets.wool(REGISTRAR, Block::new).lang("en_us", "Dunmer Wool").recipe(DunmerFurnitureSet::dunmerFurnitureStationRecipe).register();
    BlockEntry<CarpetBlock> CARPET = FurnitureSets.carpet(REGISTRAR, CarpetBlock::new, WOOL).lang("en_us", "Dunmer Carpet").recipe(DunmerFurnitureSet::dunmerFurnitureStationRecipe).register();
    BlockEntry<DunmerWallLightBlock> WALL_LIGHT = FurnitureSets.wallLight(REGISTRAR, WOOD_TYPE, DunmerWallLightBlock::new).lang("en_us", "Dunmer Wall Light").recipe(DunmerFurnitureSet::dunmerFurnitureStationRecipe).renderType(() -> RenderType::cutout).register();
    BlockEntry<DunmerFloorLightBlock> FLOOR_LIGHT = FurnitureSets.floorLight(REGISTRAR, WOOD_TYPE, DunmerFloorLightBlock::new).lang("en_us", "Dunmer Floor Light").recipe(DunmerFurnitureSet::dunmerFurnitureStationRecipe).register();
    BlockEntry<DunmerTableSmallBlock> TABLE_SMALL = FurnitureSets.tableSmall(REGISTRAR, WOOD_TYPE, DunmerTableSmallBlock::new, "").lang("en_us", "Dunmer Table Small").recipe(DunmerFurnitureSet::dunmerFurnitureStationRecipe).register();
    BlockEntry<DunmerTableWideBlock> TABLE_WIDE = FurnitureSets.tableWide(REGISTRAR, WOOD_TYPE, DunmerTableWideBlock::new, "").lang("en_us", "Dunmer Table Wide").recipe(DunmerFurnitureSet::dunmerFurnitureStationRecipe).register();
    BlockEntry<DunmerTableLargeBlock> TABLE_LARGE = FurnitureSets.tableLarge(REGISTRAR, WOOD_TYPE, DunmerTableLargeBlock::new, "").lang("en_us", "Dunmer Table Large").recipe(DunmerFurnitureSet::dunmerFurnitureStationRecipe).register();
    BlockEntry<DunmerStoolBlock> STOOL = FurnitureSets.stool(REGISTRAR, WOOD_TYPE, DunmerStoolBlock::new).lang("en_us", "Dunmer Stool").recipe(DunmerFurnitureSet::dunmerFurnitureStationRecipe).register();
    BlockEntry<DunmerCushionBlock> CUSHION = FurnitureSets.cushion(REGISTRAR, WOOD_TYPE, DunmerCushionBlock::new).lang("en_us", "Dunmer Cushion").recipe(DunmerFurnitureSet::dunmerFurnitureStationRecipe).register();
    BlockEntry<DunmerPaintingSmallBlock> PAINTING_SMALL = FurnitureSets.paintingSmall(REGISTRAR, WOOD_TYPE, DunmerPaintingSmallBlock::new).lang("en_us", "Dunmer Painting Small").recipe(DunmerFurnitureSet::dunmerFurnitureStationRecipe).register();
    BlockEntry<DunmerPaintingWideBlock> PAINTING_WIDE = FurnitureSets.paintingWide(REGISTRAR, WOOD_TYPE, DunmerPaintingWideBlock::new).lang("en_us", "Dunmer Painting Wide").recipe(DunmerFurnitureSet::dunmerFurnitureStationRecipe).register();
    BlockEntry<DunmerDrawerBlock> DRAWER = FurnitureSets.drawer(REGISTRAR, WOOD_TYPE, DunmerDrawerBlock::new).lang("en_us", "Dunmer Drawer").recipe(DunmerFurnitureSet::dunmerFurnitureStationRecipe).register();
    BlockEntry<DunmerShelfBlock> SHELF = FurnitureSets.shelf(REGISTRAR, WOOD_TYPE, DunmerShelfBlock::new).lang("en_us", "Dunmer Shelf").recipe(DunmerFurnitureSet::dunmerFurnitureStationRecipe).register();
    BlockEntry<DunmerSofaBlock> SOFA = FurnitureSets.sofa(REGISTRAR, WOOD_TYPE, DunmerSofaBlock::new).lang("en_us", "Dunmer Sofa").recipe(DunmerFurnitureSet::dunmerFurnitureStationRecipe).register();
    BlockEntry<DunmerDeskLeftBlock> DESK_LEFT = FurnitureSets.deskLeft(REGISTRAR, WOOD_TYPE, DunmerDeskLeftBlock::new).lang("en_us", "Dunmer Desk Left").recipe(DunmerFurnitureSet::dunmerFurnitureStationRecipe).register();
    BlockEntry<DunmerDeskRightBlock> DESK_RIGHT = FurnitureSets.deskRight(REGISTRAR, WOOD_TYPE, DunmerDeskRightBlock::new).lang("en_us", "Dunmer Desk Right").recipe(DunmerFurnitureSet::dunmerFurnitureStationRecipe).register();
    BlockEntry<DunmerChairBlock> CHAIR = FurnitureSets.chair(REGISTRAR, WOOD_TYPE, DunmerChairBlock::new).lang("en_us", "Dunmer Chair").recipe(DunmerFurnitureSet::dunmerFurnitureStationRecipe).register();
    BlockEntry<DunmerBenchBlock> BENCH = FurnitureSets.bench(REGISTRAR, WOOD_TYPE, DunmerBenchBlock::new).lang("en_us", "Dunmer Bench").recipe(DunmerFurnitureSet::dunmerFurnitureStationRecipe).register();
    BlockEntry<DunmerBookshelfBlock> BOOKSHELF = FurnitureSets.bookshelf(REGISTRAR, WOOD_TYPE, DunmerBookshelfBlock::new).lang("en_us", "Dunmer Bookshelf").recipe(DunmerFurnitureSet::dunmerFurnitureStationRecipe).register();
    BlockEntry<DunmerChestBlock> CHEST = FurnitureSets.chest(REGISTRAR, WOOD_TYPE, DunmerChestBlock::new).lang("en_us", "Dunmer Chest").recipe(DunmerFurnitureSet::dunmerFurnitureStationRecipe).register();
    BlockEntry<DunmerDresserBlock> DRESSER = FurnitureSets.dresser(REGISTRAR, WOOD_TYPE, DunmerDresserBlock::new).lang("en_us", "Dunmer Dresser").recipe(DunmerFurnitureSet::dunmerFurnitureStationRecipe).register();
    // Wardrobe renders cutout: transparent shelf edges share planes with the wall panels and must not write depth there.
    BlockEntry<DunmerWardrobeBottomBlock> WARDROBE_BOTTOM = FurnitureSets.wardrobeBottom(REGISTRAR, WOOD_TYPE, DunmerWardrobeBottomBlock::new).lang("en_us", "Dunmer Wardrobe Bottom").recipe(DunmerFurnitureSet::dunmerFurnitureStationRecipe).renderType(() -> RenderType::cutout).register();
    BlockEntry<DunmerWardrobeTopBlock> WARDROBE_TOP = FurnitureSets.wardrobeTop(REGISTRAR, WOOD_TYPE, DunmerWardrobeTopBlock::new).lang("en_us", "Dunmer Wardrobe Top").recipe(DunmerFurnitureSet::dunmerFurnitureStationRecipe).renderType(() -> RenderType::cutout).register();
    BlockEntry<DunmerBedSingleBlock> BED_SINGLE = FurnitureSets.bedSingle(REGISTRAR, WOOD_TYPE, DunmerBedSingleBlock::new, "", FurnitureSets.bedItemDisplay(false)).lang("en_us", "Dunmer Bed Single").recipe(DunmerFurnitureSet::dunmerFurnitureStationRecipe).register();
    BlockEntry<DunmerBedDoubleBlock> BED_DOUBLE = FurnitureSets.bedDouble(REGISTRAR, WOOD_TYPE, DunmerBedDoubleBlock::new, "", FurnitureSets.bedItemDisplay(true)).lang("en_us", "Dunmer Bed Double").recipe(DunmerFurnitureSet::dunmerFurnitureStationRecipe).register();
    BlockEntry<DunmerChandelierLightBlock> CHANDELIER = FurnitureSets.chandelier(REGISTRAR, WOOD_TYPE, DunmerChandelierLightBlock::new).lang("en_us", "Dunmer Chandelier").recipe(DunmerFurnitureSet::dunmerFurnitureStationRecipe).renderType(() -> RenderType::cutout).register();
    BlockEntry<DunmerDoorSingleBlock> DOOR_SINGLE = FurnitureSets.doorSingle(REGISTRAR, WOOD_TYPE, DunmerDoorSingleBlock::new).lang("en_us", "Dunmer Door Single").recipe(DunmerFurnitureSet::dunmerFurnitureStationRecipe).register();
    BlockEntry<DunmerDoorDoubleBlock> DOOR_DOUBLE = FurnitureSets.doorDouble(REGISTRAR, WOOD_TYPE, DunmerDoorDoubleBlock::new).lang("en_us", "Dunmer Door Double").recipe(DunmerFurnitureSet::dunmerFurnitureStationRecipe).register();
    BlockEntry<DunmerLockboxBlock> LOCKBOX = FurnitureSets.lockbox(REGISTRAR, WOOD_TYPE, DunmerLockboxBlock::new).lang("en_us", "Dunmer Lockbox").recipe(DunmerFurnitureSet::dunmerFurnitureStationRecipe).register();
    BlockEntry<DunmerCounterBlock> COUNTER = FurnitureSets.counter(REGISTRAR, WOOD_TYPE, DunmerCounterBlock::new).lang("en_us", "Dunmer Counter").recipe(DunmerFurnitureSet::dunmerFurnitureStationRecipe).register();
    BlockEntry<DunmerCookingSpitBlock> COOKING_SPIT = FurnitureSets.oven(REGISTRAR, WOOD_TYPE, DunmerCookingSpitBlock::new)
            .blockState((lookup, entry) -> MultiVariantBuilder.builder(entry.value(), Variant.variant())
                    .with(FurnitureSets.facingProperties())
                    .with(PropertyDispatch.property(FurnaceBlockComponent.LIT).generate(lit -> Variant.variant()
                            .model(ModelLocationUtils.getModelLocation(entry.value()).withSuffix(lit ? "_lit" : "")))))
            .lang("en_us", "Dunmer Cooking Spit")
            .recipe(DunmerFurnitureSet::dunmerFurnitureStationRecipe)
            .renderType(() -> RenderType::cutout)
            .register();

    BlockEntityEntry<SmallContainerBlockEntity> SMALL_CONTAINER_BLOCK_ENTITY = FurnitureSets.smallContainer(REGISTRAR, DRAWER, LOCKBOX, DESK_LEFT, DESK_RIGHT).lang("en_us", "Dunmer Small Container").register();
    BlockEntityEntry<MediumContainerBlockEntity> MEDIUM_CONTAINER_BLOCK_ENTITY = FurnitureSets.mediumContainer(REGISTRAR, DRESSER, COUNTER).lang("en_us", "Dunmer Medium Container").register();
    BlockEntityEntry<LargeContainerBlockEntity> LARGE_CONTAINER_BLOCK_ENTITY = FurnitureSets.largeContainer(REGISTRAR, CHEST, WARDROBE_BOTTOM).lang("en_us", "Dunmer Large Container").register();
    BlockEntityEntry<BookshelfBlockEntity> BOOKSHELF_BLOCK_ENTITY = REGISTRAR.object("bookshelf").blockEntity(BookshelfBlockEntity::new).validBlocks(BOOKSHELF).lang("en_us", "Dunmer Bookshelf").register();
    BlockEntityEntry<DunmerCookingSpitBlockEntity> COOKING_SPIT_BLOCK_ENTITY = REGISTRAR.object("cooking_spit").blockEntity(DunmerCookingSpitBlockEntity::new).validBlocks(COOKING_SPIT).lang("en_us", "Dunmer Cooking Spit").register();

    RegistryEntry<CreativeModeTab> CREATIVE_MODE_TAB = FurnitureSets.creativeModeTab(REGISTRAR, "Dunmer Furniture-Set", () -> BED_SINGLE::asStack);

    BlockEntry<DunmerPotteryBlock> POTTERY_0 = REGISTRAR.object("pottery_0").block(DunmerPotteryBlock::new)
            .copyInitialPropertiesFrom(() -> Blocks.OAK_PLANKS).strength(2.5F).noOcclusion()
            .renderType(() -> net.minecraft.client.renderer.RenderType::cutout)
            .blockState((lookup, entry) -> MultiVariantBuilder.builder(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))).with(FurnitureSets.facingProperties()))
            .defaultItem().lang("en_us", "Dunmer Pottery 1").recipe(DunmerFurnitureSet::dunmerFurnitureStationRecipe).register();

    BlockEntry<DunmerPotteryBlock> POTTERY_1 = REGISTRAR.object("pottery_1").block(DunmerPotteryBlock::new)
            .copyInitialPropertiesFrom(() -> Blocks.OAK_PLANKS).strength(2.5F).noOcclusion()
            .renderType(() -> net.minecraft.client.renderer.RenderType::cutout)
            .blockState((lookup, entry) -> MultiVariantBuilder.builder(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))).with(FurnitureSets.facingProperties()))
            .defaultItem().lang("en_us", "Dunmer Pottery 2").recipe(DunmerFurnitureSet::dunmerFurnitureStationRecipe).register();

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

        ProviderTypes.LANGUAGES.addListener(ID, (provider, lookup) -> provider
                .enUS()
                    .add(descriptionKey, "Fantasy's Furniture - Dunmer")
                    .add(((TranslatableContents) JEI_NAME.getContents()).getKey(), "Dunmer Furniture Set")
                .end()
        );

        ProviderTypes.registerDefaultMcMetaGenerator(ID, Component.translatable(descriptionKey));
    }

    private static <B extends Block> void dunmerFurnitureStationRecipe(RecipeProvider provider, ProviderLookup lookup, BlockEntry<B> entry)
    {
        FurnitureStationRecipe.builder(RecipeCategory.MISC, PLANKS_MATERIAL, STONE_MATERIAL, entry)
                .unlockedBy("has_planks", provider.has(Items.OAK_PLANKS))
                .unlockedBy("has_stone", provider.has(Items.STONE))
                .group("furniture_set/dunmer")
                .save(provider, entry.getRegistryName());
    }
}
