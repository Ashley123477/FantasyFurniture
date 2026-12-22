package xyz.apex.minecraft.fantasyfurniture.bone.common;

import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.model.ModelBuilder;
import net.minecraft.world.item.ItemDisplayContext;
import xyz.apex.minecraft.fantasyfurniture.bone.common.block.*;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.state.PropertyDispatch;
import net.minecraft.data.models.model.ModelLocationUtils;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.state.MultiVariantBuilder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.state.Variant;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CarpetBlock;
import net.minecraft.world.level.block.state.properties.DoorHingeSide;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.bone.common.block.BoneBedDoubleBlock;
import xyz.apex.minecraft.fantasyfurniture.bone.common.block.BoneBedSingleBlock;
import xyz.apex.minecraft.fantasyfurniture.bone.common.block.BoneBenchBlock;
import xyz.apex.minecraft.fantasyfurniture.bone.common.block.BoneBookshelfBlock;
import xyz.apex.minecraft.fantasyfurniture.bone.common.block.BoneChairBlock;
import xyz.apex.minecraft.fantasyfurniture.bone.common.block.BoneChandelierLightBlock;
import xyz.apex.minecraft.fantasyfurniture.bone.common.block.BoneChestBlock;
import xyz.apex.minecraft.fantasyfurniture.bone.common.block.BoneCounterBlock;
import xyz.apex.minecraft.fantasyfurniture.bone.common.block.BoneDeskLeftBlock;
import xyz.apex.minecraft.fantasyfurniture.bone.common.block.BoneDeskRightBlock;
import xyz.apex.minecraft.fantasyfurniture.bone.common.block.BoneDoorDoubleBlock;
import xyz.apex.minecraft.fantasyfurniture.bone.common.block.BoneDoorSingleBlock;
import xyz.apex.minecraft.fantasyfurniture.bone.common.block.BoneDrawerBlock;
import xyz.apex.minecraft.fantasyfurniture.bone.common.block.BoneDresserBlock;
import xyz.apex.minecraft.fantasyfurniture.bone.common.block.BoneFloorLightBlock;
import xyz.apex.minecraft.fantasyfurniture.bone.common.block.BoneLockboxBlock;
import xyz.apex.minecraft.fantasyfurniture.bone.common.block.BoneOvenBlock;
import xyz.apex.minecraft.fantasyfurniture.bone.common.block.BonePaintingSmallBlock;
import xyz.apex.minecraft.fantasyfurniture.bone.common.block.BonePaintingWideBlock;
import xyz.apex.minecraft.fantasyfurniture.bone.common.block.BoneShelfBlock;
import xyz.apex.minecraft.fantasyfurniture.bone.common.block.BoneSofaBlock;
import xyz.apex.minecraft.fantasyfurniture.bone.common.block.BoneSkullBlock;
import xyz.apex.minecraft.fantasyfurniture.bone.common.block.BoneStoolBlock;
import xyz.apex.minecraft.fantasyfurniture.bone.common.block.BoneTableLargeBlock;
import xyz.apex.minecraft.fantasyfurniture.bone.common.block.BoneTableSmallBlock;
import xyz.apex.minecraft.fantasyfurniture.bone.common.block.BoneTableWideBlock;
import xyz.apex.minecraft.fantasyfurniture.bone.common.block.BoneWallLightBlock;
import xyz.apex.minecraft.fantasyfurniture.bone.common.block.BoneWardrobeBottomBlock;
import xyz.apex.minecraft.fantasyfurniture.bone.common.block.BoneWardrobeTopBlock;
import xyz.apex.minecraft.fantasyfurniture.bone.common.block.entity.BoneOvenBlockEntity;
import xyz.apex.minecraft.fantasyfurniture.internal.Services;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.HorizontalFacingBlockComponent;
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
import xyz.apex.minecraft.fantasyfurniture.common.FantasyFurniture;
import xyz.apex.minecraft.fantasyfurniture.common.FurnitureSets;
import xyz.apex.minecraft.fantasyfurniture.common.block.component.DoorComponent;
import xyz.apex.minecraft.fantasyfurniture.common.block.entity.BookshelfBlockEntity;
import xyz.apex.minecraft.fantasyfurniture.common.block.entity.LargeContainerBlockEntity;
import xyz.apex.minecraft.fantasyfurniture.common.block.entity.MediumContainerBlockEntity;
import xyz.apex.minecraft.fantasyfurniture.common.block.entity.SmallContainerBlockEntity;
import xyz.apex.minecraft.fantasyfurniture.common.recipe.FurnitureStationRecipe;

@ApiStatus.NonExtendable
public interface BoneFurnitureSet
{
    Logger LOGGER = LogManager.getLogger();
    String ID = "fantasyfurniture_bone";

    BoneFurnitureSet INSTANCE = Services.singleton(BoneFurnitureSet.class);

    Registrar REGISTRAR = Registrar.create(ID);
    Component JEI_NAME = Component.translatable("gui.jei.category.furniture_set.bone");

    WoodType WOOD_TYPE = FurnitureSets.woodType(REGISTRAR, builder -> builder.copyFrom(WoodType.OAK));

    // offsets are for a north facing block
    MultiBlockType MB_2TALL = MultiBlockType.builder().renderAtOriginOnly().modelFrame().withPositions(new BlockPos(0, 0, 0), new BlockPos(0, 1, 0)).build();
    MultiBlockType MB_2WIDE = MultiBlockType.builder().renderAtOriginOnly().modelFrame().withPositions(new BlockPos(0, 0, 0), new BlockPos(-1, 0, 0)).build();
    MultiBlockType MB_2x2 = MultiBlockType.builder().renderAtOriginOnly().modelFrame().withPositions(new BlockPos(0, 0, 0), new BlockPos(-1, 0, 0), new BlockPos(0, 0, 1), new BlockPos(-1, 0, 1)).build();
    MultiBlockType MB_2x2x1 = MultiBlockType.builder().renderAtOriginOnly().modelFrame().withPositions(new BlockPos(0, 0, 0), new BlockPos(-1, 0, 0), new BlockPos(0, 1, 0), new BlockPos(-1, 1, 0)).build();
    MultiBlockType MB_BED_SINGLE = MultiBlockType.builder().renderAtOriginOnly().modelFrame().withPositions(new BlockPos(0, 0, 0), new BlockPos(0, 0, 1)).build();
    MultiBlockType MB_BED_DOUBLE = MultiBlockType.builder().renderAtOriginOnly().modelFrame().withPositions(new BlockPos(0, 0, 0), new BlockPos(-1, 0, 0), new BlockPos(0, 0, 1), new BlockPos(-1, 0, 1)).build();

    Ingredient PLANKS_MATERIAL = Ingredient.of(net.minecraft.tags.ItemTags.PLANKS);
    Ingredient STONE_MATERIAL = Ingredient.of(net.minecraft.tags.ItemTags.STONE_CRAFTING_MATERIALS);

    static PropertyDispatch.C3<Direction, DoorHingeSide, Boolean> boneDoorProperties(ProviderLookup lookup, BlockEntry<?> entry)
    {
        return PropertyDispatch
                .property(HorizontalFacingBlockComponent.FACING, DoorComponent.HINGE, DoorComponent.OPEN)
                .generate((facing, hinge, open) -> boneDoorProperty(facing, hinge, open, lookup.lookup(ProviderTypes.MODELS).getModelPath(entry.value())));
    }

    static Variant boneDoorProperty(Direction facing, DoorHingeSide hinge, boolean open, ResourceLocation model)
    {
        var rotation = (int) facing.getOpposite().toYRot();

        if(open)
            rotation += 90;
        if(hinge == DoorHingeSide.RIGHT && open)
            rotation += 180;

        return Variant
                .variant()
                .model(hinge == DoorHingeSide.LEFT ? model : model.withSuffix("_flipped"))
                .yRot(rotation);
    }

    // region: Skeleton
    BlockEntry<Block> SKELETON_WOOL = FurnitureSets.wool(REGISTRAR, Block::new, "skeleton").lang("en_us", "Bone Wool").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<CarpetBlock> SKELETON_CARPET = FurnitureSets.carpet(REGISTRAR, CarpetBlock::new, SKELETON_WOOL, "skeleton").lang("en_us", "Bone Carpet").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneWallLightBlock> SKELETON_WALL_LIGHT = FurnitureSets.wallLight(REGISTRAR, WOOD_TYPE, BoneWallLightBlock::new, "skeleton").lang("en_us", "Bone Wall Light").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).renderType(() -> RenderType::cutout).register();
    BlockEntry<BoneFloorLightBlock> SKELETON_FLOOR_LIGHT = FurnitureSets.floorLightMulti(REGISTRAR, WOOD_TYPE, BoneFloorLightBlock::new, "skeleton").lang("en_us", "Bone Floor Light").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneTableSmallBlock> SKELETON_TABLE_SMALL = FurnitureSets.tableSmall(REGISTRAR, WOOD_TYPE, BoneTableSmallBlock::new, "skeleton").lang("en_us", "Bone Table Small").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneTableWideBlock> SKELETON_TABLE_WIDE = FurnitureSets.tableWide(REGISTRAR, WOOD_TYPE, BoneTableWideBlock::new, "skeleton").lang("en_us", "Bone Table Wide").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneTableLargeBlock> SKELETON_TABLE_LARGE = FurnitureSets.tableLarge(REGISTRAR, WOOD_TYPE, BoneTableLargeBlock::new, "skeleton").lang("en_us", "Bone Table Large").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneStoolBlock> SKELETON_STOOL = FurnitureSets.stool(REGISTRAR, WOOD_TYPE, BoneStoolBlock::new, "skeleton").lang("en_us", "Bone Stool").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneSkullBlock> SKELETON_SKULL = FurnitureSets.skull(REGISTRAR, WOOD_TYPE, BoneSkullBlock::new, "skeleton").lang("en_us", "Bone Skull").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BonePaintingSmallBlock> SKELETON_PAINTING_SMALL = FurnitureSets.paintingSmall(REGISTRAR, WOOD_TYPE, BonePaintingSmallBlock::new, "skeleton").lang("en_us", "Bone Painting Small").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).renderType(() -> RenderType::cutout).register();
    BlockEntry<BonePaintingWideBlock> SKELETON_PAINTING_WIDE = FurnitureSets.paintingWide(REGISTRAR, WOOD_TYPE, BonePaintingWideBlock::new, "skeleton").lang("en_us", "Bone Painting Wide").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).renderType(() -> RenderType::cutout).register();
    BlockEntry<BoneDrawerBlock> SKELETON_DRAWER = FurnitureSets.drawer(REGISTRAR, WOOD_TYPE, BoneDrawerBlock::new, "skeleton").lang("en_us", "Bone Drawer").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneShelfBlock> SKELETON_SHELF = FurnitureSets.shelf(REGISTRAR, WOOD_TYPE, BoneShelfBlock::new, "skeleton").lang("en_us", "Bone Shelf").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneSofaBlock> SKELETON_SOFA = FurnitureSets.sofa(REGISTRAR, WOOD_TYPE, BoneSofaBlock::new, "skeleton").lang("en_us", "Bone Sofa").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneDeskLeftBlock> SKELETON_DESK_LEFT = FurnitureSets.deskLeft(REGISTRAR, WOOD_TYPE, BoneDeskLeftBlock::new, "skeleton").lang("en_us", "Bone Desk Left").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneDeskRightBlock> SKELETON_DESK_RIGHT = FurnitureSets.deskRight(REGISTRAR, WOOD_TYPE, BoneDeskRightBlock::new, "skeleton").lang("en_us", "Bone Desk Right").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneChairBlock> SKELETON_CHAIR = FurnitureSets.chair(REGISTRAR, WOOD_TYPE, BoneChairBlock::new, "skeleton").lang("en_us", "Bone Chair").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneBenchBlock> SKELETON_BENCH = FurnitureSets.bench(REGISTRAR, WOOD_TYPE, BoneBenchBlock::new, "skeleton").lang("en_us", "Bone Bench").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneBookshelfBlock> SKELETON_BOOKSHELF = FurnitureSets.bookshelf(REGISTRAR, WOOD_TYPE, BoneBookshelfBlock::new, "skeleton").lang("en_us", "Bone Bookshelf").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneChestBlock> SKELETON_CHEST = FurnitureSets.chest(REGISTRAR, WOOD_TYPE, BoneChestBlock::new, "skeleton").lang("en_us", "Bone Chest").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneDresserBlock> SKELETON_DRESSER = FurnitureSets.dresser(REGISTRAR, WOOD_TYPE, BoneDresserBlock::new, "skeleton").lang("en_us", "Bone Dresser").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneWardrobeBottomBlock> SKELETON_WARDROBE_BOTTOM = FurnitureSets.wardrobeBottom(REGISTRAR, WOOD_TYPE, BoneWardrobeBottomBlock::new, "skeleton").noOcclusion().lang("en_us", "Bone Wardrobe Bottom").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneWardrobeTopBlock> SKELETON_WARDROBE_TOP = FurnitureSets.wardrobeTop(REGISTRAR, WOOD_TYPE, BoneWardrobeTopBlock::new, "skeleton").lang("en_us", "Bone Wardrobe Top").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneBedSingleBlock> SKELETON_BED_SINGLE = FurnitureSets.bedSingle(REGISTRAR, WOOD_TYPE, BoneBedSingleBlock::new, "skeleton").lang("en_us", "Bone Bed Single").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneBedDoubleBlock> SKELETON_BED_DOUBLE = FurnitureSets.bedDouble(REGISTRAR, WOOD_TYPE, BoneBedDoubleBlock::new, "skeleton").lang("en_us", "Bone Bed Double").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneChandelierLightBlock> SKELETON_CHANDELIER = FurnitureSets.chandelier(REGISTRAR, WOOD_TYPE, BoneChandelierLightBlock::new, "skeleton").lang("en_us", "Bone Chandelier").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).renderType(() -> RenderType::cutout).register();
    BlockEntry<BoneDoorSingleBlock> SKELETON_DOOR_SINGLE = FurnitureSets.doorSingle(REGISTRAR, WOOD_TYPE, BoneDoorSingleBlock::new, "skeleton").blockState((lookup, entry) -> MultiVariantBuilder.builder(entry.value()).with(boneDoorProperties(lookup, entry))).lang("en_us", "Bone Door Single").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneDoorDoubleBlock> SKELETON_DOOR_DOUBLE = FurnitureSets.doorDouble(REGISTRAR, WOOD_TYPE, BoneDoorDoubleBlock::new, "skeleton").blockState((lookup, entry) -> MultiVariantBuilder.builder(entry.value()).with(boneDoorProperties(lookup, entry))).lang("en_us", "Bone Door Double").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneLockboxBlock> SKELETON_LOCKBOX = FurnitureSets.lockbox(REGISTRAR, WOOD_TYPE, BoneLockboxBlock::new, "skeleton").lang("en_us", "Bone Lockbox").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneCounterBlock> SKELETON_COUNTER = FurnitureSets.counter(REGISTRAR, WOOD_TYPE, BoneCounterBlock::new, "skeleton").lang("en_us", "Bone Counter").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneOvenBlock> SKELETON_OVEN = FurnitureSets.oven(REGISTRAR, WOOD_TYPE, BoneOvenBlock::new, "skeleton").lang("en_us", "Bone Oven").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    // endregion

    // region: Wither
    BlockEntry<Block> WITHER_WOOL = FurnitureSets.wool(REGISTRAR, Block::new, "wither").lang("en_us", "Wither Bone Wool").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<CarpetBlock> WITHER_CARPET = FurnitureSets.carpet(REGISTRAR, CarpetBlock::new, WITHER_WOOL, "wither").lang("en_us", "Wither Bone Carpet").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneWallLightBlock> WITHER_WALL_LIGHT = FurnitureSets.wallLight(REGISTRAR, WOOD_TYPE, BoneWallLightBlock::new, "wither").lang("en_us", "Wither Bone Wall Light").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).renderType(() -> RenderType::cutout).register();
    BlockEntry<BoneFloorLightBlock> WITHER_FLOOR_LIGHT = FurnitureSets.floorLightMulti(REGISTRAR, WOOD_TYPE, BoneFloorLightBlock::new, "wither").lang("en_us", "Wither Bone Floor Light").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneTableSmallBlock> WITHER_TABLE_SMALL = FurnitureSets.tableSmall(REGISTRAR, WOOD_TYPE, BoneTableSmallBlock::new, "wither").lang("en_us", "Wither Bone Table Small").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneTableWideBlock> WITHER_TABLE_WIDE = FurnitureSets.tableWide(REGISTRAR, WOOD_TYPE, BoneTableWideBlock::new, "wither").lang("en_us", "Wither Bone Table Wide").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneTableLargeBlock> WITHER_TABLE_LARGE = FurnitureSets.tableLarge(REGISTRAR, WOOD_TYPE, BoneTableLargeBlock::new, "wither").lang("en_us", "Wither Bone Table Large").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneStoolBlock> WITHER_STOOL = FurnitureSets.stool(REGISTRAR, WOOD_TYPE, BoneStoolBlock::new, "wither").lang("en_us", "Wither Bone Stool").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneSkullBlock> WITHER_SKULL = FurnitureSets.skull(REGISTRAR, WOOD_TYPE, BoneSkullBlock::new, "wither").lang("en_us", "Wither Bone Skull").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BonePaintingSmallBlock> WITHER_PAINTING_SMALL = FurnitureSets.paintingSmall(REGISTRAR, WOOD_TYPE, BonePaintingSmallBlock::new, "wither").lang("en_us", "Wither Bone Painting Small").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).renderType(() -> RenderType::cutout).register();
    BlockEntry<BonePaintingWideBlock> WITHER_PAINTING_WIDE = FurnitureSets.paintingWide(REGISTRAR, WOOD_TYPE, BonePaintingWideBlock::new, "wither").lang("en_us", "Wither Bone Painting Wide").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).renderType(() -> RenderType::cutout).register();
    BlockEntry<BoneDrawerBlock> WITHER_DRAWER = FurnitureSets.drawer(REGISTRAR, WOOD_TYPE, BoneDrawerBlock::new, "wither").lang("en_us", "Wither Bone Drawer").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneShelfBlock> WITHER_SHELF = FurnitureSets.shelf(REGISTRAR, WOOD_TYPE, BoneShelfBlock::new, "wither").lang("en_us", "Wither Bone Shelf").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneSofaBlock> WITHER_SOFA = FurnitureSets.sofa(REGISTRAR, WOOD_TYPE, BoneSofaBlock::new, "wither").lang("en_us", "Wither Bone Sofa").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneDeskLeftBlock> WITHER_DESK_LEFT = FurnitureSets.deskLeft(REGISTRAR, WOOD_TYPE, BoneDeskLeftBlock::new, "wither").lang("en_us", "Wither Bone Desk Left").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneDeskRightBlock> WITHER_DESK_RIGHT = FurnitureSets.deskRight(REGISTRAR, WOOD_TYPE, BoneDeskRightBlock::new, "wither").lang("en_us", "Wither Bone Desk Right").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneChairBlock> WITHER_CHAIR = FurnitureSets.chair(REGISTRAR, WOOD_TYPE, BoneChairBlock::new, "wither").lang("en_us", "Wither Bone Chair").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneBenchBlock> WITHER_BENCH = FurnitureSets.bench(REGISTRAR, WOOD_TYPE, BoneBenchBlock::new, "wither").lang("en_us", "Wither Bone Bench").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneBookshelfBlock> WITHER_BOOKSHELF = FurnitureSets.bookshelf(REGISTRAR, WOOD_TYPE, BoneBookshelfBlock::new, "wither").lang("en_us", "Wither Bone Bookshelf").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneChestBlock> WITHER_CHEST = FurnitureSets.chest(REGISTRAR, WOOD_TYPE, BoneChestBlock::new, "wither").lang("en_us", "Wither Bone Chest").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneDresserBlock> WITHER_DRESSER = FurnitureSets.dresser(REGISTRAR, WOOD_TYPE, BoneDresserBlock::new, "wither").lang("en_us", "Wither Bone Dresser").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneWardrobeBottomBlock> WITHER_WARDROBE_BOTTOM = FurnitureSets.wardrobeBottom(REGISTRAR, WOOD_TYPE, BoneWardrobeBottomBlock::new, "wither").noOcclusion().lang("en_us", "Wither Bone Wardrobe Bottom").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneWardrobeTopBlock> WITHER_WARDROBE_TOP = FurnitureSets.wardrobeTop(REGISTRAR, WOOD_TYPE, BoneWardrobeTopBlock::new, "wither").lang("en_us", "Wither Bone Wardrobe Top").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneBedSingleBlock> WITHER_BED_SINGLE = FurnitureSets.bedSingle(REGISTRAR, WOOD_TYPE, BoneBedSingleBlock::new, "wither").lang("en_us", "Wither Bone Bed Single").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneBedDoubleBlock> WITHER_BED_DOUBLE = FurnitureSets.bedDouble(REGISTRAR, WOOD_TYPE, BoneBedDoubleBlock::new, "wither").lang("en_us", "Wither Bone Bed Double").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneChandelierLightBlock> WITHER_CHANDELIER = FurnitureSets.chandelier(REGISTRAR, WOOD_TYPE, BoneChandelierLightBlock::new, "wither").lang("en_us", "Wither Bone Chandelier").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).renderType(() -> RenderType::cutout).register();
    BlockEntry<BoneDoorSingleBlock> WITHER_DOOR_SINGLE = FurnitureSets.doorSingle(REGISTRAR, WOOD_TYPE, BoneDoorSingleBlock::new, "wither").blockState((lookup, entry) -> MultiVariantBuilder.builder(entry.value()).with(boneDoorProperties(lookup, entry))).lang("en_us", "Wither Bone Door Single").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneDoorDoubleBlock> WITHER_DOOR_DOUBLE = FurnitureSets.doorDouble(REGISTRAR, WOOD_TYPE, BoneDoorDoubleBlock::new, "wither").blockState((lookup, entry) -> MultiVariantBuilder.builder(entry.value()).with(boneDoorProperties(lookup, entry))).lang("en_us", "Wither Bone Door Double").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneLockboxBlock> WITHER_LOCKBOX = FurnitureSets.lockbox(REGISTRAR, WOOD_TYPE, BoneLockboxBlock::new, "wither").lang("en_us", "Wither Bone Lockbox").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneCounterBlock> WITHER_COUNTER = FurnitureSets.counter(REGISTRAR, WOOD_TYPE, BoneCounterBlock::new, "wither").lang("en_us", "Wither Bone Counter").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneOvenBlock> WITHER_OVEN = FurnitureSets.oven(REGISTRAR, WOOD_TYPE, BoneOvenBlock::new, "wither").lang("en_us", "Wither Bone Oven").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    // endregion

    BlockEntityEntry<SmallContainerBlockEntity> SMALL_CONTAINER_BLOCK_ENTITY = FurnitureSets.smallContainer(REGISTRAR, SKELETON_DRAWER, WITHER_DRAWER, SKELETON_LOCKBOX, WITHER_LOCKBOX, SKELETON_DESK_LEFT, WITHER_DESK_LEFT, SKELETON_DESK_RIGHT, WITHER_DESK_RIGHT).lang("en_us", "Bone Small Container").register();
    BlockEntityEntry<MediumContainerBlockEntity> MEDIUM_CONTAINER_BLOCK_ENTITY = FurnitureSets.mediumContainer(REGISTRAR, SKELETON_DRESSER, WITHER_DRESSER, SKELETON_COUNTER, WITHER_COUNTER).lang("en_us", "Bone Medium Container").register();
    BlockEntityEntry<LargeContainerBlockEntity> LARGE_CONTAINER_BLOCK_ENTITY = FurnitureSets.largeContainer(REGISTRAR, SKELETON_CHEST, WITHER_CHEST, SKELETON_WARDROBE_BOTTOM, WITHER_WARDROBE_BOTTOM).lang("en_us", "Bone Large Container").register();
    BlockEntityEntry<BookshelfBlockEntity> BOOKSHELF_BLOCK_ENTITY = REGISTRAR.object("bookshelf").blockEntity(BookshelfBlockEntity::new).validBlocks(SKELETON_BOOKSHELF, WITHER_BOOKSHELF).lang("en_us", "Bone Bookshelf").register();
    BlockEntityEntry<BoneOvenBlockEntity> OVEN_BLOCK_ENTITY = REGISTRAR.object("oven").blockEntity(BoneOvenBlockEntity::new).validBlocks(SKELETON_OVEN, WITHER_OVEN).lang("en_us", "Bone Oven").register();

    RegistryEntry<CreativeModeTab> CREATIVE_MODE_TAB = FurnitureSets.creativeModeTab(REGISTRAR, "Bone Furniture-Set", () -> SKELETON_BED_SINGLE::asStack);

    BlockEntry<BoneCandlesBlock> CANDLES = REGISTRAR.object("candles").block(BoneCandlesBlock::new)
            .copyInitialPropertiesFrom(() -> Blocks.OAK_PLANKS).strength(2.5F).noOcclusion()
            .renderType(() -> net.minecraft.client.renderer.RenderType::cutout)
            .blockState((lookup, entry) -> MultiVariantBuilder.builder(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))).with(FurnitureSets.facingProperties()))
            .lightLevel(state -> !state.getOptionalValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.WATERLOGGED).orElse(false) && state.getOptionalValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.LIT).orElse(false) ? 13 : 0).tag(net.minecraft.tags.BlockTags.CANDLES).defaultItem().lang("en_us", "Bone Candles").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();

    BlockEntry<BoneChalicesBlock> SKELETON_CHALICES = REGISTRAR.object("skeleton_chalices").block(BoneChalicesBlock::new)
            .copyInitialPropertiesFrom(() -> Blocks.OAK_PLANKS).strength(2.5F).noOcclusion()
            .renderType(() -> net.minecraft.client.renderer.RenderType::cutout)
            .blockState((lookup, entry) -> MultiVariantBuilder.builder(entry.value()).with(FurnitureSets.facingProperties()).with(PropertyDispatch.property(BoneChalicesBlock.CHALICES).generate(count -> Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()).withSuffix("_" + count)))))
            .defaultItem().lang("en_us", "Bone Chalices").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();

    BlockEntry<BoneChalicesBlock> WITHER_CHALICES = REGISTRAR.object("wither_chalices").block(BoneChalicesBlock::new)
            .copyInitialPropertiesFrom(() -> Blocks.OAK_PLANKS).strength(2.5F).noOcclusion()
            .renderType(() -> net.minecraft.client.renderer.RenderType::cutout)
            .blockState((lookup, entry) -> MultiVariantBuilder.builder(entry.value()).with(FurnitureSets.facingProperties()).with(PropertyDispatch.property(BoneChalicesBlock.CHALICES).generate(count -> Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()).withSuffix("_" + count)))))
            .defaultItem().lang("en_us", "Wither Bone Chalices").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();

    BlockEntry<BonePileBlock> SKELETON_PILE = REGISTRAR.object("skeleton_pile").block(BonePileBlock::new)
            .copyInitialPropertiesFrom(() -> Blocks.OAK_PLANKS).strength(2.5F).noOcclusion()
            .renderType(() -> net.minecraft.client.renderer.RenderType::cutout)
            .blockState((lookup, entry) -> MultiVariantBuilder.builder(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))).with(FurnitureSets.facingProperties()))
            .defaultItem().lang("en_us", "Bone Pile").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();

    BlockEntry<BonePileBlock> WITHER_PILE = REGISTRAR.object("wither_pile").block(BonePileBlock::new)
            .copyInitialPropertiesFrom(() -> Blocks.OAK_PLANKS).strength(2.5F).noOcclusion()
            .renderType(() -> net.minecraft.client.renderer.RenderType::cutout)
            .blockState((lookup, entry) -> MultiVariantBuilder.builder(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))).with(FurnitureSets.facingProperties()))
            .defaultItem().lang("en_us", "Wither Bone Pile").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();

    BlockEntry<BoneSkullBlossomsBlock> SKELETON_SKULL_BLOSSOMS = REGISTRAR.object("skeleton_skull_blossoms").block(BoneSkullBlossomsBlock::new)
            .initialProperties(() -> Block.Properties.of().mapColor(MapColor.STONE)).strength(2.5F).noOcclusion()
            .blockState((lookup, entry) -> MultiVariantBuilder.builder(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))).with(FurnitureSets.facingProperties()))
            .item().model((provider, lookup, entry) -> skullBlossomsItemModel(provider.entity(entry.value())))
            .build().lang("en_us", "Skull Blossoms").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntry<BoneSkullBlossomsBlock> WITHER_SKULL_BLOSSOMS = REGISTRAR.object("wither_skull_blossoms").block(BoneSkullBlossomsBlock::new)
            .initialProperties(() -> Block.Properties.of().mapColor(MapColor.STONE)).strength(2.5F).noOcclusion()
            .blockState((lookup, entry) -> MultiVariantBuilder.builder(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))).with(FurnitureSets.facingProperties()))
            .item().model((provider, lookup, entry) -> skullBlossomsItemModel(provider.entity(entry.value())))
            .build().lang("en_us", "Wither Skull Blossoms").recipe(BoneFurnitureSet::boneFurnitureStationRecipe).register();
    BlockEntityEntry<xyz.apex.minecraft.fantasyfurniture.bone.common.block.entity.BoneSkullBlossomsBlockEntity> SKULL_BLOSSOMS_BLOCK_ENTITY = REGISTRAR.object("skull_blossoms").blockEntity(xyz.apex.minecraft.fantasyfurniture.bone.common.block.entity.BoneSkullBlossomsBlockEntity::new).validBlocks(SKELETON_SKULL_BLOSSOMS, WITHER_SKULL_BLOSSOMS).register();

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
                    .add(descriptionKey, "Fantasy's Furniture - Bone")
                    .add(((TranslatableContents) JEI_NAME.getContents()).getKey(), "Bone Furniture Set")
                .end()
        );

        ProviderTypes.registerDefaultMcMetaGenerator(ID, Component.translatable(descriptionKey));
    }

    // model is about 1.4 blocks tall
    private static ModelBuilder skullBlossomsItemModel(ModelBuilder model)
    {
        model.transform(ItemDisplayContext.THIRD_PERSON_LEFT_HAND).rotation(75F, 45F, 0F).translation(0F, 2.5F, 0F).scale(.375F).end();
        model.transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND).rotation(75F, 45F, 0F).translation(0F, 2.5F, 0F).scale(.375F).end();
        model.transform(ItemDisplayContext.FIRST_PERSON_LEFT_HAND).rotation(0F, 225F, 0F).translation(0F, -3F, 0F).scale(.4F).end();
        model.transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND).rotation(0F, 45F, 0F).translation(0F, -3F, 0F).scale(.4F).end();
        model.transform(ItemDisplayContext.GROUND).translation(0F, 3F, 0F).scale(.25F).end();
        model.transform(ItemDisplayContext.FIXED).rotation(0F, 180F, 0F).translation(0F, -1.5F, 0F).scale(.5F).end();
        return model.transform(ItemDisplayContext.GUI).rotation(30F, -135F, 0F).translation(0F, -1.5F, 0F).scale(.55F).end();
    }

    private static <B extends Block> void boneFurnitureStationRecipe(RecipeProvider provider, ProviderLookup lookup, BlockEntry<B> entry)
    {
        FurnitureStationRecipe.builder(RecipeCategory.MISC, PLANKS_MATERIAL, STONE_MATERIAL, entry)
                .unlockedBy("has_planks", provider.has(Items.OAK_PLANKS))
                .unlockedBy("has_stone", provider.has(Items.STONE))
                .group("furniture_set/bone")
                .save(provider, entry.getRegistryName());
    }
}
