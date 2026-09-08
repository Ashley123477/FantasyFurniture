package xyz.apex.minecraft.fantasyfurniture.decorations.common;

import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.models.model.ModelLocationUtils;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChainBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.common.FantasyFurniture;
import xyz.apex.minecraft.fantasyfurniture.common.FurnitureSets;
import xyz.apex.minecraft.fantasyfurniture.common.recipe.FurnitureStationRecipe;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.block.DecorationsBrewingCauldronBlock;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.block.DecorationsBowlBlock;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.block.DecorationsBoltOfClothBlock;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.block.DecorationsBerryBasketBlock;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.block.DecorationsBookStackBlock;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.block.DecorationsCoinStackBlock;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.block.DecorationsCookieJarBlock;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.block.DecorationsFairyLightsBlock;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.block.DecorationsFairyLightsDyeableBlock;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.block.DecorationsFloatingTomesBlock;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.block.DecorationsFloatingTomesDyeableBlock;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.block.DecorationsGravestoneBlock;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.block.DecorationsHangingHerbsBlock;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.block.DecorationsMuffinsBlock;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.block.DecorationsMushroomsBlock;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.block.DecorationsPaperStackBlock;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.block.DecorationsPotionBottlesBlock;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.block.DecorationsPotionBottlesDyeableBlock;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.block.DecorationsPresentsBlock;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.block.DecorationsPresentsDyeableBlock;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.block.DecorationsSpiderWebBlock;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.block.DecorationsSpiderWebWideBlock;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.block.DecorationsStackablePumpkinsBlock;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.block.DecorationsSnowballsBlock;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.block.DecorationsStockingBlock;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.block.DecorationsTankardsBlock;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.block.entity.DecorationsCookieJarBlockEntity;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.block.entity.DecorationsStockingBlockEntity;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.client.screen.DecorationsCookieJarMenuScreen;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.client.screen.DecorationsStockingMenuScreen;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.item.DecorationsDyedBlockItem;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.menu.DecorationsCookieJarMenu;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.menu.DecorationsStockingMenu;
import xyz.apex.minecraft.fantasyfurniture.internal.Services;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.DyeColorBlockComponent;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.hook.CreativeModeTabHooks;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.multiblock.MultiBlockType;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.Registrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.entry.BlockEntityEntry;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.entry.BlockEntry;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.entry.ItemEntry;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.entry.MenuEntry;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.entry.RegistryEntry;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.ProviderLookup;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.ProviderTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.RecipeProvider;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.state.MultiVariantBuilder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.state.PropertyDispatch;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.state.Variant;

// Shared, set-agnostic furniture pieces.
@ApiStatus.NonExtendable
public interface DecorationsFurnitureSet
{
    Logger LOGGER = LogManager.getLogger();
    String ID = "fantasyfurniture_decorations";

    DecorationsFurnitureSet INSTANCE = Services.singleton(DecorationsFurnitureSet.class);

    Registrar REGISTRAR = Registrar.create(ID);
    Component JEI_NAME = Component.translatable("gui.jei.category.furniture_set.decorations");

    Ingredient PLANKS_MATERIAL = Ingredient.of(
            Blocks.OAK_PLANKS.asItem(), Blocks.SPRUCE_PLANKS.asItem(), Blocks.BIRCH_PLANKS.asItem(), Blocks.JUNGLE_PLANKS.asItem(),
            Blocks.ACACIA_PLANKS.asItem(), Blocks.DARK_OAK_PLANKS.asItem(), Blocks.MANGROVE_PLANKS.asItem(), Blocks.CHERRY_PLANKS.asItem()
    );
    Ingredient STONE_MATERIAL = Ingredient.of(Blocks.STONE.asItem(), Blocks.COBBLESTONE.asItem());

    BlockEntry<DecorationsBowlBlock> BOWL_EMPTY = REGISTRAR.object("bowl_empty")
            .block(DecorationsBowlBlock::new)
            .initialProperties(() -> Block.Properties.of().strength(2.5F).noOcclusion())
            .sound(SoundType.WOOD)
            .renderType(() -> RenderType::cutout)
            .blockState((lookup, entry) -> DecorationsFurnitureSet.facingBlockState(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))))
            .lang("en_us", "Bowl")
            .recipe(DecorationsFurnitureSet::decorationsFurnitureStationRecipe)
            .defaultItem()
            .register();

    BlockEntry<DecorationsBowlBlock> BOWL_BERRTROOT_SOUP = REGISTRAR.object("bowl_beetroot_soup")
            .block(DecorationsBowlBlock::new)
            .initialProperties(() -> Block.Properties.of().strength(2.5F).noOcclusion())
            .sound(SoundType.WOOD)
            .renderType(() -> RenderType::cutout)
            .blockState((lookup, entry) -> DecorationsFurnitureSet.facingBlockState(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))))
            .lang("en_us", "Beetroot Soup Bowl")
            .recipe(DecorationsFurnitureSet::decorationsFurnitureStationRecipe)
            .defaultItem()
            .register();

    BlockEntry<DecorationsBowlBlock> BOWL_MUSHROOM_STEW = REGISTRAR.object("bowl_mushroom_stew")
            .block(DecorationsBowlBlock::new)
            .initialProperties(() -> Block.Properties.of().strength(2.5F).noOcclusion())
            .sound(SoundType.WOOD)
            .renderType(() -> RenderType::cutout)
            .blockState((lookup, entry) -> DecorationsFurnitureSet.facingBlockState(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))))
            .lang("en_us", "Mushroom Stew Bowl")
            .recipe(DecorationsFurnitureSet::decorationsFurnitureStationRecipe)
            .defaultItem()
            .register();

    BlockEntry<DecorationsCoinStackBlock> COIN_STOCK_GOLD = REGISTRAR.object("coin_stack_gold")
            .block(DecorationsCoinStackBlock::new)
            .initialProperties(() -> Block.Properties.of().strength(2.5F).noOcclusion())
            .sound(SoundType.METAL)
            .renderType(() -> RenderType::cutout)
            .blockState((lookup, entry) -> DecorationsFurnitureSet.facingBlockState(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))))
            .lang("en_us", "Gold Coin Stack")
            .recipe(DecorationsFurnitureSet::decorationsFurnitureStationRecipe)
            .defaultItem()
            .register();

    BlockEntry<DecorationsCoinStackBlock> COIN_STOCK_IRON = REGISTRAR.object("coin_stack_iron")
            .block(DecorationsCoinStackBlock::new)
            .initialProperties(() -> Block.Properties.of().strength(2.5F).noOcclusion())
            .sound(SoundType.METAL)
            .renderType(() -> RenderType::cutout)
            .blockState((lookup, entry) -> DecorationsFurnitureSet.facingBlockState(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))))
            .lang("en_us", "Iron Coin Stack")
            .recipe(DecorationsFurnitureSet::decorationsFurnitureStationRecipe)
            .defaultItem()
            .register();

    BlockEntry<DecorationsPaperStackBlock> PAPER_STACK = REGISTRAR.object("paper_stack")
            .block(DecorationsPaperStackBlock::new)
            .initialProperties(() -> Block.Properties.of().strength(2.5F).noOcclusion())
            .sound(SoundType.WOOD)
            .renderType(() -> RenderType::cutout)
            .blockState((lookup, entry) -> DecorationsFurnitureSet.facingBlockState(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))))
            .lang("en_us", "Paper Stack")
            .recipe(DecorationsFurnitureSet::decorationsFurnitureStationRecipe)
            .defaultItem()
            .register();

    BlockEntry<DecorationsBoltOfClothBlock> BOLTS_OF_CLOTH = REGISTRAR.object("bolts_of_cloth")
            .block(DecorationsBoltOfClothBlock::new)
            .initialProperties(() -> Block.Properties.of().strength(.8F).noOcclusion())
            .sound(SoundType.WOOL)
            .renderType(() -> RenderType::cutout)
            .blockState((lookup, entry) -> DecorationsFurnitureSet.facingBlockState(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))))
            .lang("en_us", "Bolts of Cloth")
            .recipe(DecorationsFurnitureSet::decorationsFurnitureStationRecipe)
            .defaultItem()
            .register();

    BlockEntry<DecorationsBerryBasketBlock> BERRY_BASKET_EMPTY = REGISTRAR.object("berry_basket_empty")
            .block(DecorationsBerryBasketBlock::new)
            .initialProperties(() -> Block.Properties.of().strength(2.5F).noOcclusion())
            .sound(SoundType.WOOD)
            .renderType(() -> RenderType::cutout)
            .blockState((lookup, entry) -> DecorationsFurnitureSet.facingBlockState(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))))
            .lang("en_us", "Basket")
            .recipe(DecorationsFurnitureSet::decorationsFurnitureStationRecipe)
            .defaultItem()
            .register();

    BlockEntry<DecorationsBerryBasketBlock> BERRY_BASKET_SWEETBERRY = REGISTRAR.object("berry_basket_sweetberry")
            .block(DecorationsBerryBasketBlock::new)
            .initialProperties(() -> Block.Properties.of().strength(2.5F).noOcclusion())
            .sound(SoundType.WOOD)
            .renderType(() -> RenderType::cutout)
            .blockState((lookup, entry) -> DecorationsFurnitureSet.facingBlockState(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))))
            .lang("en_us", "Sweetberry Basket")
            .recipe(DecorationsFurnitureSet::decorationsFurnitureStationRecipe)
            .defaultItem()
            .register();

    BlockEntry<DecorationsBerryBasketBlock> BERRY_BASKET_BLUEBERRY = REGISTRAR.object("berry_basket_blueberry")
            .block(DecorationsBerryBasketBlock::new)
            .initialProperties(() -> Block.Properties.of().strength(2.5F).noOcclusion())
            .sound(SoundType.WOOD)
            .renderType(() -> RenderType::cutout)
            .blockState((lookup, entry) -> DecorationsFurnitureSet.facingBlockState(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))))
            .lang("en_us", "Blueberry Basket")
            .recipe(DecorationsFurnitureSet::decorationsFurnitureStationRecipe)
            .defaultItem()
            .register();

    BlockEntry<DecorationsBerryBasketBlock> BERRY_BASKET_STRAWBERRY = REGISTRAR.object("berry_basket_strawberry")
            .block(DecorationsBerryBasketBlock::new)
            .initialProperties(() -> Block.Properties.of().strength(2.5F).noOcclusion())
            .sound(SoundType.WOOD)
            .renderType(() -> RenderType::cutout)
            .blockState((lookup, entry) -> DecorationsFurnitureSet.facingBlockState(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))))
            .lang("en_us", "Strawberry Basket")
            .recipe(DecorationsFurnitureSet::decorationsFurnitureStationRecipe)
            .defaultItem()
            .register();

    BlockEntry<DecorationsGravestoneBlock> GRAVESTONE = REGISTRAR.object("gravestone")
            .block(DecorationsGravestoneBlock::new)
            .initialProperties(() -> Block.Properties.of().strength(.3F).noOcclusion())
            .sound(SoundType.STONE)
            .renderType(() -> RenderType::cutout)
            .blockState((lookup, entry) -> DecorationsFurnitureSet.facingBlockState(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))))
            .lang("en_us", "Gravestone")
            .recipe(DecorationsFurnitureSet::decorationsFurnitureStationRecipe)
            .defaultItem()
            .register();

    BlockEntry<DecorationsHangingHerbsBlock> HANGING_HERBS = REGISTRAR.object("hanging_herbs")
            .block(DecorationsHangingHerbsBlock::new)
            .initialProperties(() -> Block.Properties.of().strength(.3F).noOcclusion())
            .sound(SoundType.WOOD)
            .renderType(() -> RenderType::cutout)
            .blockState((lookup, entry) -> DecorationsFurnitureSet.facingBlockState(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))))
            .lang("en_us", "Hanging Herbs")
            .recipe(DecorationsFurnitureSet::decorationsFurnitureStationRecipe)
            .defaultItem()
            .register();

    BlockEntry<ChainBlock> BRONZE_CHAIN = REGISTRAR.object("bronze_chain")
            .block(properties -> new ChainBlock(properties))
            .initialProperties(() -> Block.Properties.of().strength(5F, 6F).noOcclusion())
            .sound(SoundType.CHAIN)
            .renderType(() -> RenderType::cutout)
            .blockState((lookup, entry) -> MultiVariantBuilder
                    .builder(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value())))
                    .with(PropertyDispatch.property(BlockStateProperties.AXIS)
                            .select(Direction.Axis.X, Variant.variant().xRot(Variant.Rotation.R90).yRot(Variant.Rotation.R90))
                            .select(Direction.Axis.Y, Variant.variant())
                            .select(Direction.Axis.Z, Variant.variant().xRot(Variant.Rotation.R90))
                    )
            )
            .lang("en_us", "Bronze Chain")
            .recipe(DecorationsFurnitureSet::decorationsFurnitureStationRecipe)
            .defaultItem()
            .register();

    BlockEntry<DecorationsBookStackBlock> BOOK_STACK = REGISTRAR.object("book_stack")
            .block(DecorationsBookStackBlock::new)
            .initialProperties(() -> Block.Properties.of().strength(2.5F).noOcclusion())
            .sound(SoundType.WOOD)
            .renderType(() -> RenderType::cutout)
            .blockState((lookup, entry) -> DecorationsFurnitureSet.stackedBlockState(entry.value(), DecorationsBookStackBlock.BOOKS, count -> Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()).withSuffix("_" + count))))
            .lang("en_us", "Book Stack")
            .recipe(DecorationsFurnitureSet::decorationsFurnitureStationRecipe)
            .defaultItem()
            .register();

    BlockEntry<DecorationsTankardsBlock> TANKARD_EMPTY = REGISTRAR.object("tankards_empty")
            .block(DecorationsTankardsBlock::new)
            .initialProperties(() -> Block.Properties.of().strength(2.5F).noOcclusion())
            .sound(SoundType.WOOD)
            .renderType(() -> RenderType::cutout)
            .blockState((lookup, entry) -> DecorationsFurnitureSet.stackedBlockState(entry.value(), DecorationsTankardsBlock.TANKARDS, count -> Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()).withSuffix("_" + count))))
            .lang("en_us", "Tankards")
            .recipe(DecorationsFurnitureSet::decorationsFurnitureStationRecipe)
            .defaultItem()
            .register();

    BlockEntry<DecorationsTankardsBlock> TANKARD_HONEYMEAD = REGISTRAR.object("tankards_honeymead")
            .block(DecorationsTankardsBlock::new)
            .initialProperties(() -> Block.Properties.of().strength(2.5F).noOcclusion())
            .sound(SoundType.WOOD)
            .renderType(() -> RenderType::cutout)
            .blockState((lookup, entry) -> DecorationsFurnitureSet.stackedBlockState(entry.value(), DecorationsTankardsBlock.TANKARDS, count -> Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()).withSuffix("_" + count))))
            .lang("en_us", "Honeyed Tankards")
            .recipe(DecorationsFurnitureSet::decorationsFurnitureStationRecipe)
            .defaultItem()
            .register();

    BlockEntry<DecorationsTankardsBlock> TANKARD_MILK = REGISTRAR.object("tankards_milk")
            .block(DecorationsTankardsBlock::new)
            .initialProperties(() -> Block.Properties.of().strength(2.5F).noOcclusion())
            .sound(SoundType.WOOD)
            .renderType(() -> RenderType::cutout)
            .blockState((lookup, entry) -> DecorationsFurnitureSet.stackedBlockState(entry.value(), DecorationsTankardsBlock.TANKARDS, count -> Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()).withSuffix("_" + count))))
            .lang("en_us", "Milk Tankards")
            .recipe(DecorationsFurnitureSet::decorationsFurnitureStationRecipe)
            .defaultItem()
            .register();

    BlockEntry<DecorationsTankardsBlock> TANKARD_SWEETBERRY = REGISTRAR.object("tankards_sweetberry")
            .block(DecorationsTankardsBlock::new)
            .initialProperties(() -> Block.Properties.of().strength(2.5F).noOcclusion())
            .sound(SoundType.WOOD)
            .renderType(() -> RenderType::cutout)
            .blockState((lookup, entry) -> DecorationsFurnitureSet.stackedBlockState(entry.value(), DecorationsTankardsBlock.TANKARDS, count -> Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()).withSuffix("_" + count))))
            .lang("en_us", "Sweetberry Tankards")
            .recipe(DecorationsFurnitureSet::decorationsFurnitureStationRecipe)
            .defaultItem()
            .register();

    BlockEntry<DecorationsMushroomsBlock> MUSHROOMS_RED = REGISTRAR.object("mushrooms_red")
            .block(properties -> new DecorationsMushroomsBlock(properties, true))
            .initialProperties(() -> Block.Properties.of().strength(0.0F).noOcclusion().randomTicks().instabreak().offsetType(BlockBehaviour.OffsetType.XZ))
            .sound(SoundType.GRASS)
            .noCollision()
            .mapColor(MapColor.COLOR_RED)
            .renderType(() -> RenderType::cutout)
            .blockState((lookup, entry) -> DecorationsFurnitureSet.stackedBlockState(entry.value(), DecorationsMushroomsBlock.MUSHROOMS, count -> Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()).withSuffix("_" + count))))
            .lang("en_us", "Red Mushrooms")
            .recipe(DecorationsFurnitureSet::decorationsFurnitureStationRecipe)
            .defaultItem()
            .register();

    BlockEntry<DecorationsMushroomsBlock> MUSHROOMS_BROWN = REGISTRAR.object("mushrooms_brown")
            .block(properties -> new DecorationsMushroomsBlock(properties, false))
            .initialProperties(() -> Block.Properties.of().strength(0.0F).noOcclusion().randomTicks().instabreak().offsetType(BlockBehaviour.OffsetType.XZ))
            .sound(SoundType.GRASS)
            .noCollision()
            .mapColor(MapColor.COLOR_BROWN)
            .renderType(() -> RenderType::cutout)
            .blockState((lookup, entry) -> DecorationsFurnitureSet.stackedBlockState(entry.value(), DecorationsMushroomsBlock.MUSHROOMS, count -> Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()).withSuffix("_" + count))))
            .lang("en_us", "Brown Mushrooms")
            .recipe(DecorationsFurnitureSet::decorationsFurnitureStationRecipe)
            .defaultItem()
            .register();

    BlockEntry<DecorationsMuffinsBlock> MUFFINS_BLUEBERRY = REGISTRAR.object("muffins_blueberry")
            .block(DecorationsMuffinsBlock::new)
            .initialProperties(() -> Block.Properties.of().strength(.5F).noOcclusion())
            .sound(SoundType.WOOL)
            .pushReaction(PushReaction.NORMAL)
            .renderType(() -> RenderType::cutout)
            .blockState((lookup, entry) -> DecorationsFurnitureSet.stackedBlockState(entry.value(), DecorationsMuffinsBlock.MUFFINS, count -> Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()).withSuffix("_" + count))))
            .lang("en_us", "Blueberry Muffins")
            .recipe(DecorationsFurnitureSet::decorationsFurnitureStationRecipe)
            .defaultItem()
            .register();

    BlockEntry<DecorationsMuffinsBlock> MUFFINS_CHOCOLATE = REGISTRAR.object("muffins_chocolate")
            .block(DecorationsMuffinsBlock::new)
            .initialProperties(() -> Block.Properties.of().strength(.5F).noOcclusion())
            .sound(SoundType.WOOL)
            .pushReaction(PushReaction.NORMAL)
            .renderType(() -> RenderType::cutout)
            .blockState((lookup, entry) -> DecorationsFurnitureSet.stackedBlockState(entry.value(), DecorationsMuffinsBlock.MUFFINS, count -> Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()).withSuffix("_" + count))))
            .lang("en_us", "Chocolate Muffins")
            .recipe(DecorationsFurnitureSet::decorationsFurnitureStationRecipe)
            .defaultItem()
            .register();

    BlockEntry<DecorationsMuffinsBlock> MUFFINS_SWEETBERRY = REGISTRAR.object("muffins_sweetberry")
            .block(DecorationsMuffinsBlock::new)
            .initialProperties(() -> Block.Properties.of().strength(.5F).noOcclusion())
            .sound(SoundType.WOOL)
            .pushReaction(PushReaction.NORMAL)
            .renderType(() -> RenderType::cutout)
            .blockState((lookup, entry) -> DecorationsFurnitureSet.stackedBlockState(entry.value(), DecorationsMuffinsBlock.MUFFINS, count -> Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()).withSuffix("_" + count))))
            .lang("en_us", "Sweetberry Muffins")
            .recipe(DecorationsFurnitureSet::decorationsFurnitureStationRecipe)
            .defaultItem()
            .register();

    BlockEntry<DecorationsStackablePumpkinsBlock> STACKABLE_PUMPKINS = REGISTRAR.object("stackable_pumpkins")
            .block(DecorationsStackablePumpkinsBlock::new)
            .initialProperties(() -> Block.Properties.of().strength(1F).noOcclusion().mapColor(MapColor.COLOR_ORANGE))
            .sound(SoundType.WOOD)
            .renderType(() -> RenderType::cutout)
            .blockState((lookup, entry) -> DecorationsFurnitureSet.stackedBlockState(entry.value(), DecorationsStackablePumpkinsBlock.PUMPKINS, count -> Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()).withSuffix("_" + count))))
            .lang("en_us", "Stackable Pumpkins")
            .recipe(DecorationsFurnitureSet::decorationsFurnitureStationRecipe)
            .defaultItem()
            .register();

    BlockEntry<DecorationsSnowballsBlock> SNOWBALLS = REGISTRAR.object("snowballs")
            .block(DecorationsSnowballsBlock::new)
            .initialProperties(() -> Block.Properties.of().strength(1.5F).noOcclusion())
            .sound(SoundType.SNOW)
            .renderType(() -> RenderType::cutout)
            .blockState((lookup, entry) -> DecorationsFurnitureSet.stackedBlockState(entry.value(), DecorationsSnowballsBlock.SNOWBALLS, count -> Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()).withSuffix("_" + count))))
            .lang("en_us", "Snowballs")
            .recipe(DecorationsFurnitureSet::decorationsFurnitureStationRecipe)
            .defaultItem()
            .register();

    BlockEntry<DecorationsPotionBottlesBlock> POTION_BOTTLES = REGISTRAR.object("potion_bottles")
            .block(DecorationsPotionBottlesBlock::new)
            .initialProperties(() -> Block.Properties.of().strength(.3F).noOcclusion())
            .sound(SoundType.GLASS)
            .requiresCorrectToolForDrops()
            .renderType(() -> RenderType::cutout)
            .blockState((lookup, entry) -> DecorationsFurnitureSet.stackedBlockState(entry.value(), DecorationsPotionBottlesBlock.POTIONS, count -> Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()).withSuffix("_" + count))))
            .lang("en_us", "Potion Bottles")
            .recipe(DecorationsFurnitureSet::decorationsFurnitureStationRecipe)
            .defaultItem()
            .register();

    BlockEntry<DecorationsPotionBottlesDyeableBlock> DYEABLE_POTION_BOTTLES = REGISTRAR.object("potion_bottles_dyeable")
            .block(DecorationsPotionBottlesDyeableBlock::new)
            .initialProperties(() -> Block.Properties.of().strength(.3F).noOcclusion())
            .sound(SoundType.GLASS)
            .requiresCorrectToolForDrops()
            .renderType(() -> RenderType::cutout)
            .blockState((lookup, entry) -> DecorationsFurnitureSet.stackedBlockState(entry.value(), DecorationsPotionBottlesBlock.POTIONS, count -> Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()).withSuffix("_" + count))))
            .lang("en_us", "Potion Bottles")
            .recipe(DecorationsFurnitureSet::decorationsFurnitureStationRecipe)
            .defaultItem(DecorationsDyedBlockItem::new)
            .register();

    BlockEntry<DecorationsFloatingTomesDyeableBlock> FLOATING_TOMES = REGISTRAR.object("floating_tomes")
            .block(DecorationsFloatingTomesDyeableBlock::new)
            .initialProperties(() -> Block.Properties.of().strength(2.5F).noOcclusion())
            .sound(SoundType.WOOD)
            .renderType(() -> RenderType::cutout)
            .blockState((lookup, entry) -> DecorationsFurnitureSet.stackedBlockState(entry.value(), DecorationsFloatingTomesBlock.TOMES, count -> Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()).withSuffix("_" + count))))
            .lang("en_us", "Floating Tomes")
            .recipe(DecorationsFurnitureSet::decorationsFurnitureStationRecipe)
            .defaultItem(DecorationsDyedBlockItem::new)
            .register();

    BlockEntry<DecorationsFairyLightsDyeableBlock> FAIRY_LIGHTS_1 = REGISTRAR.object("fairy_lights_1")
            .block(DecorationsFairyLightsDyeableBlock::new)
            .initialProperties(() -> Block.Properties.of().strength(2.5F).noOcclusion())
            .sound(SoundType.WOOD)
            .lightLevel(8)
            .renderType(() -> RenderType::cutout)
            .blockState((lookup, entry) -> DecorationsFurnitureSet.facingBlockState(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))))
            .lang("en_us", "Fairy Lights (1)")
            .recipe(DecorationsFurnitureSet::decorationsFurnitureStationRecipe)
            .defaultItem(DecorationsDyedBlockItem::new)
            .register();

    BlockEntry<DecorationsFairyLightsBlock> FAIRY_LIGHTS_2 = REGISTRAR.object("fairy_lights_2")
            .block(DecorationsFairyLightsBlock::new)
            .initialProperties(() -> Block.Properties.of().strength(2.5F).noOcclusion())
            .sound(SoundType.WOOD)
            .lightLevel(8)
            .renderType(() -> RenderType::cutout)
            .blockState((lookup, entry) -> DecorationsFurnitureSet.facingBlockState(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))))
            .lang("en_us", "Fairy Lights (2)")
            .recipe(DecorationsFurnitureSet::decorationsFurnitureStationRecipe)
            .defaultItem()
            .register();

    BlockEntry<DecorationsPresentsBlock> PRESENTS_STACK_1 = REGISTRAR.object("presents_stack_1")
            .block(DecorationsPresentsBlock::new)
            .initialProperties(() -> Block.Properties.of().strength(2.5F).noOcclusion())
            .sound(SoundType.WOOD)
            .renderType(() -> RenderType::cutout)
            .blockState((lookup, entry) -> DecorationsFurnitureSet.stackedBlockState(entry.value(), DecorationsPresentsBlock.PRESENTS, count -> Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()).withSuffix("_" + count))))
            .lang("en_us", "Presents Stack (1)")
            .recipe(DecorationsFurnitureSet::decorationsFurnitureStationRecipe)
            .defaultItem()
            .register();

    BlockEntry<DecorationsPresentsDyeableBlock> PRESENTS_STACK_2 = REGISTRAR.object("presents_stack_2")
            .block(DecorationsPresentsDyeableBlock::new)
            .initialProperties(() -> Block.Properties.of().strength(2.5F).noOcclusion())
            .sound(SoundType.WOOD)
            .renderType(() -> RenderType::cutout)
            .blockState((lookup, entry) -> DecorationsFurnitureSet.stackedBlockState(entry.value(), DecorationsPresentsBlock.PRESENTS, count -> Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()).withSuffix("_" + count))))
            .lang("en_us", "Presents Stack (2)")
            .recipe(DecorationsFurnitureSet::decorationsFurnitureStationRecipe)
            .defaultItem(DecorationsDyedBlockItem::new)
            .register();

    // Two-wide multiblock: extension block in the negative X half of the model frame (used by the wide spider web).
    MultiBlockType MB_2WIDE = MultiBlockType
            .builder()
            .renderAtOriginOnly()
            .modelFrame()
            .withPositions(new BlockPos(0, 0, 0), new BlockPos(-1, 0, 0))
            .build();

    MenuEntry<DecorationsCookieJarMenu> COOKIE_JAR_MENU = REGISTRAR.object("cookie_jar")
            .menu(DecorationsCookieJarMenu::forNetwork, () -> () -> DecorationsCookieJarMenuScreen::new);

    MenuEntry<DecorationsStockingMenu> STOCKING_MENU = REGISTRAR.object("stocking")
            .menu(DecorationsStockingMenu::forNetwork, () -> () -> DecorationsStockingMenuScreen::new);

    BlockEntry<DecorationsCookieJarBlock> COOKIE_JAR = REGISTRAR.object("cookie_jar")
            .block(DecorationsCookieJarBlock::new)
            .initialProperties(() -> Block.Properties.of().strength(2.5F).noOcclusion())
            .sound(SoundType.WOOD)
            .requiresCorrectToolForDrops()
            .renderType(() -> RenderType::cutout)
            .blockState((lookup, entry) -> MultiVariantBuilder
                    .builder(entry.value(), Variant.variant())
                    .with(FurnitureSets.facingProperties())
                    .with(PropertyDispatch.property(DecorationsCookieJarBlock.FILL_STAGE)
                            .select(DecorationsCookieJarBlock.FillStage.EMPTY, Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()).withSuffix("_empty")))
                            .select(DecorationsCookieJarBlock.FillStage.HALF, Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()).withSuffix("_half")))
                            .select(DecorationsCookieJarBlock.FillStage.FULL, Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()).withSuffix("_full"))))
            )
            .lang("en_us", "Cookie Jar")
            .recipe(DecorationsFurnitureSet::decorationsFurnitureStationRecipe)
            .defaultItem()
            .register();

    BlockEntry<DecorationsStockingBlock> STOCKING = REGISTRAR.object("stocking")
            .block(DecorationsStockingBlock::new)
            .initialProperties(() -> Block.Properties.of().strength(2.5F).noOcclusion())
            .sound(SoundType.WOOD)
            .renderType(() -> RenderType::cutout)
            .blockState((lookup, entry) -> DecorationsFurnitureSet.facingBlockState(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))))
            .lang("en_us", "Stocking")
            .recipe(DecorationsFurnitureSet::decorationsFurnitureStationRecipe)
            .defaultItem(DecorationsDyedBlockItem::new)
            .register();

    BlockEntry<DecorationsBrewingCauldronBlock> BREWING_CAULDRON = REGISTRAR.object("brewing_cauldron")
            .block(DecorationsBrewingCauldronBlock::new)
            .initialProperties(() -> Block.Properties.of().strength(.3F).noOcclusion())
            .sound(SoundType.STONE)
            .mapColor(MapColor.STONE)
            .requiresCorrectToolForDrops()
            .renderType(() -> RenderType::cutout)
            .blockState((lookup, entry) -> DecorationsFurnitureSet.facingBlockState(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))))
            .lang("en_us", "Brewing Cauldron")
            .recipe(DecorationsFurnitureSet::decorationsFurnitureStationRecipe)
            .defaultItem(DecorationsDyedBlockItem::new)
            .register();

    BlockEntry<DecorationsSpiderWebBlock> SPIDER_WEB_SMALL = REGISTRAR.object("spider_web_small")
            .block(DecorationsSpiderWebBlock::new)
            .initialProperties(() -> Block.Properties.of().strength(4F).noOcclusion())
            .sound(SoundType.WOOD)
            .noCollision()
            .mapColor(MapColor.TERRACOTTA_WHITE) // 1.21.1 has no MapColor.WHITE; TERRACOTTA_WHITE is the vanilla cobweb white
            .renderType(() -> RenderType::cutout)
            .blockState((lookup, entry) -> DecorationsFurnitureSet.facingBlockState(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))))
            .lang("en_us", "Spider Web")
            .recipe(DecorationsFurnitureSet::decorationsFurnitureStationRecipe)
            .defaultItem()
            .register();

    BlockEntry<DecorationsSpiderWebWideBlock> SPIDER_WEB_WIDE = REGISTRAR.object("spider_web_wide")
            .block(DecorationsSpiderWebWideBlock::new)
            .initialProperties(() -> Block.Properties.of().strength(4F).noOcclusion())
            .sound(SoundType.WOOD)
            .noCollision()
            .mapColor(MapColor.TERRACOTTA_WHITE) // 1.21.1 has no MapColor.WHITE; TERRACOTTA_WHITE is the vanilla cobweb white
            .renderType(() -> RenderType::cutout)
            .blockState((lookup, entry) -> DecorationsFurnitureSet.facingBlockState(entry.value(), Variant.variant().model(ModelLocationUtils.getModelLocation(entry.value()))))
            .lang("en_us", "Spider Web Wide")
            .recipe(DecorationsFurnitureSet::decorationsFurnitureStationRecipe)
            .defaultItem()
            .register();

    BlockEntityEntry<DecorationsCookieJarBlockEntity> COOKIE_JAR_BLOCK_ENTITY = REGISTRAR.object("cookie_jar")
            .blockEntity(DecorationsCookieJarBlockEntity::new)
            .validBlocks(COOKIE_JAR)
            .lang("en_us", "Cookie Jar")
            .register();

    BlockEntityEntry<DecorationsStockingBlockEntity> STOCKING_BLOCK_ENTITY = REGISTRAR.object("stocking")
            .blockEntity(DecorationsStockingBlockEntity::new)
            .validBlocks(STOCKING)
            .lang("en_us", "Stocking")
            .register();

    RegistryEntry<CreativeModeTab> CREATIVE_MODE_TAB = FurnitureSets.creativeModeTab(REGISTRAR, "Decorations", () -> BOWL_EMPTY::asStack);

    default void bootstrap()
    {
        CreativeModeTabHooks.get().modify(FantasyFurniture.CREATIVE_MODE_TAB.getRegistryKey(), output ->
                REGISTRAR.getAll(Registries.ITEM)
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
                        .add(descriptionKey, "Fantasy's Furniture - Decorations")
                        .add(((TranslatableContents) JEI_NAME.getContents()).getKey(), "Decorations Furniture Set");

            // Dyeable blocks get a "Dyeable" tooltip language entry:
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

    static void decorationsFurnitureStationRecipe(RecipeProvider provider, ProviderLookup lookup, BlockEntry<?> entry)
    {
        FurnitureStationRecipe.builder(RecipeCategory.MISC, PLANKS_MATERIAL, STONE_MATERIAL, entry)
                .unlockedBy("has_planks", provider.has(Items.OAK_PLANKS))
                .unlockedBy("has_stone", provider.has(Items.STONE))
                .group("furniture_set/decorations")
                .save(provider, entry.getRegistryName());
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
                .with(FurnitureSets.facingProperties())
                .with(PropertyDispatch.property(property).generate(variantFactory));
    }
}