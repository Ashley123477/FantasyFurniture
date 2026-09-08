package xyz.apex.minecraft.fantasyfurniture.venthyr.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.HorizontalFacingBlockComponent;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.helper.VoxelShapeHelper;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.multiblock.MultiBlockComponent;
import org.jetbrains.annotations.ApiStatus;

import static net.minecraft.world.level.block.Block.box;

// Model frame (FACING NORTH) shapes anchored at the block or multiblock root.
@ApiStatus.Internal
public interface VenthyrShapes
{
    public static final VoxelShape BANNER_SHAPE = box(0D, 0D, 14D, 16D, 32D, 16D);

    public static final VoxelShape BED_DOUBLE_SHAPE = VoxelShapeHelper.combine(
            box(13D, 0D, 29D, 16D, 2D, 32D),
            box(13.5D, 2D, 29.5D, 15.5D, 12D, 31.5D),
            box(13.5D, 2D, .5D, 15.5D, 12D, 2.5D),
            box(-15.5D, 2D, .5D, -13.5D, 12D, 2.5D),
            box(-15.5D, 2D, 29.5D, -13.5D, 12D, 31.5D),
            box(13D, 12D, 29D, 16D, 14D, 32D),
            box(13D, 12D, 0D, 16D, 14D, 3D),
            box(-16D, 12D, 0D, -13D, 14D, 3D),
            box(-16D, 12D, 29D, -13D, 14D, 32D),
            box(-16D, 0D, 29D, -13D, 2D, 32D),
            box(-16D, 0D, 0D, -13D, 2D, 3D),
            box(13D, 0D, 0D, 16D, 2D, 3D),
            box(-15.5D, 0D, 2.5D, 15.5D, 5D, 29.5D),
            box(-13.5D, 0D, .5D, 13.5D, 12D, 2.5D),
            box(-13.5D, 0D, 29.5D, 13.5D, 14D, 31.5D),
            box(-14.5D, 0D, 2.5D, 14.5D, 8D, 29.5D)
    );

    public static final VoxelShape BED_SINGLE_SHAPE = VoxelShapeHelper.combine(
            box(13D, 0D, 0D, 16D, 2D, 3D),
            box(0D, 0D, 0D, 3D, 2D, 3D),
            box(0D, 0D, 29D, 3D, 2D, 32D),
            box(13D, 0D, 29D, 16D, 2D, 32D),
            box(13.5D, 2D, 29.5D, 15.5D, 12D, 31.5D),
            box(13.5D, 2D, .5D, 15.5D, 12D, 2.5D),
            box(.5D, 2D, .5D, 2.5D, 12D, 2.5D),
            box(.5D, 2D, 29.5D, 2.5D, 12D, 31.5D),
            box(0D, 12D, 29D, 3D, 14D, 32D),
            box(13D, 12D, 29D, 16D, 14D, 32D),
            box(13D, 12D, 0D, 16D, 14D, 3D),
            box(0D, 12D, 0D, 3D, 14D, 3D),
            box(.5D, 0D, 2D, 15.5D, 5D, 30D),
            box(2.5D, 0D, .5D, 13.5D, 11D, 2.5D),
            box(2.5D, 0D, 29.5D, 13.5D, 13D, 31.5D),
            box(1.5D, 5D, 2.5D, 14.5D, 8D, 29.5D)
    );

    public static final VoxelShape BENCH_SHAPE = VoxelShapeHelper.combine(
            box(-14D, 0D, 2D, -11D, 4D, 5D),
            box(-14D, 0D, 11D, -11D, 4D, 14D),
            box(11D, 0D, 11D, 14D, 4D, 14D),
            box(11D, 0D, 2D, 14D, 4D, 5D),
            box(-15D, 4D, 1D, 15D, 7D, 15D)
    );

    public static final VoxelShape BOOKSHELF_SHAPE = VoxelShapeHelper.combine(
            box(-16D, 0D, 2D, 16D, 3D, 16D),
            box(-15D, 3D, 3D, 15D, 29D, 16D),
            box(-16D, 29D, 2D, 16D, 32D, 16D)
    );

    public static final VoxelShape CHAIR_SHAPE = VoxelShapeHelper.combine(
            box(1D, 0D, 1D, 4D, 5D, 4D),
            box(12D, 0D, 1D, 15D, 5D, 4D),
            box(12D, 0D, 12D, 15D, 5D, 15D),
            box(1D, 0D, 12D, 4D, 5D, 15D),
            box(.5D, 5D, .5D, 15.5D, 9D, 15.5D),
            box(1D, 9D, 12D, 15D, 31D, 15D)
    );

    public static final VoxelShape CHANDELIER_SHAPE = box(1D, 0D, 1D, 15D, 16D, 15D);

    public static final VoxelShape CANDLE_SHAPE = VoxelShapeHelper.combine(
            box(5D, 0D, 4D, 8D, 3D, 7D),
            box(9D, 0D, 5D, 12D, 6D, 8D),
            box(8D, 0D, 10D, 11D, 8D, 13D),
            box(4D, 0D, 9D, 7D, 5D, 12D)
    );

    public static final VoxelShape CHALICES_SHAPE_0 = box(6.5D, 0D, 6.5D, 9.5D, 8D, 9.5D);
    public static final VoxelShape CHALICES_SHAPE_1 = VoxelShapeHelper.combine(
            box(9.5D, 0D, 5.5D, 12.5D, 8D, 8.5D),
            box(2D, 0D, 8D, 6D, 8D, 12D)
    );
    public static final VoxelShape CHALICES_SHAPE_2 = VoxelShapeHelper.combine(
            box(10.5D, 0D, 6.5D, 13.5D, 8D, 9.5D),
            box(2D, 0D, 9D, 6D, 8D, 13D),
            box(5D, 0D, 2D, 9D, 8D, 6D)
    );

    public static final VoxelShape CHEST_SHAPE = box(-13D, 0D, 1D, 13D, 14.25D, 15D);

    // Counter single and corner shapes are identical.
    public static final VoxelShape COUNTER_SINGLE_SHAPE = VoxelShapeHelper.combine(
            box(0D, 0D, 3D, 16D, 13D, 16D),
            box(0D, 13D, 0D, 16D, 16D, 16D),
            box(1D, 1D, 2D, 15D, 12D, 3D)
    );
    public static final VoxelShape COUNTER_CORNER_SHAPE = COUNTER_SINGLE_SHAPE;

    public static final VoxelShape CUSHION_SHAPE = VoxelShapeHelper.combine(
            box(2D, 0D, 2D, 5D, 3D, 5D),
            box(2D, 0D, 11D, 5D, 3D, 14D),
            box(11D, 0D, 11D, 14D, 3D, 14D),
            box(11D, 0D, 2D, 14D, 3D, 5D),
            box(1D, 3D, 1D, 15D, 4D, 15D),
            box(2D, 4D, 2D, 14D, 7D, 14D)
    );

    public static final VoxelShape DESK_LEFT_SHAPE = VoxelShapeHelper.combine(
            box(-15D, 0D, 1D, -12D, 2D, 4D),
            box(-15D, 0D, 12D, -12D, 2D, 15D),
            box(12D, 0D, 12D, 15D, 2D, 15D),
            box(12D, 0D, 1D, 15D, 2D, 4D),
            box(12.5D, 2D, 1.5D, 14.5D, 13D, 3.5D),
            box(-14.5D, 2D, 1.5D, -12.5D, 13D, 3.5D),
            box(-14.5D, 2D, 12.5D, -12.5D, 13D, 14.5D),
            box(12.5D, 2D, 12.5D, 14.5D, 13D, 14.5D),
            box(-16D, 13D, 0D, 16D, 16D, 16D),
            box(5D, 9D, 2D, 12D, 13D, 11D),
            box(12.5D, 9D, 3.5D, 14.5D, 13D, 12.5D),
            box(-14.5D, 9D, 3.5D, -12.5D, 13D, 12.5D)
    );

    public static final VoxelShape DESK_RIGHT_SHAPE = VoxelShapeHelper.combine(
            box(-15D, 0D, 1D, -12D, 2D, 4D),
            box(-15D, 0D, 12D, -12D, 2D, 15D),
            box(12D, 0D, 12D, 15D, 2D, 15D),
            box(12D, 0D, 1D, 15D, 2D, 4D),
            box(12.5D, 2D, 1.5D, 14.5D, 13D, 3.5D),
            box(-14.5D, 2D, 1.5D, -12.5D, 13D, 3.5D),
            box(-14.5D, 2D, 12.5D, -12.5D, 13D, 14.5D),
            box(12.5D, 2D, 12.5D, 14.5D, 13D, 14.5D),
            box(-16D, 13D, 0D, 16D, 16D, 16D),
            box(-12D, 9D, 2D, -5D, 13D, 11D),
            box(12.5D, 9D, 3.5D, 14.5D, 13D, 12.5D),
            box(-14.5D, 9D, 3.5D, -12.5D, 13D, 12.5D)
    );

    public static final VoxelShape DOOR_DOUBLE_SHAPE = VoxelShapeHelper.combine(
            box(0D, 0D, 0D, 16D, 1D, 3D),
            box(14D, 1D, 0D, 16D, 32D, 3D),
            box(0D, 31D, 0D, 14D, 32D, 3D),
            box(0D, 0D, 0D, 1D, 31D, 3D),
            box(6D, 30D, 0D, 14D, 31D, 3D),
            box(8D, 29D, 0D, 14D, 30D, 3D),
            box(10D, 27D, 0D, 14D, 29D, 3D),
            box(11D, 25D, 0D, 14D, 27D, 3D),
            box(12D, 22D, 0D, 14D, 25D, 3D),
            box(13D, 17D, 0D, 14D, 22D, 3D),
            box(1D, 1D, .5D, 14D, 31D, 2.5D)
    );

    public static final VoxelShape DOOR_SINGLE_SHAPE = VoxelShapeHelper.combine(
            box(0D, 0D, 0D, 16D, 1D, 3D),
            box(14D, 1D, 0D, 16D, 32D, 3D),
            box(0D, 30D, 0D, 14D, 32D, 3D),
            box(0D, 1D, 0D, 1D, 30D, 3D),
            box(1D, 1D, .5D, 14D, 30D, 2.5D)
    );

    public static final VoxelShape DRAWER_SHAPE = VoxelShapeHelper.combine(
            box(.5D, 0D, .5D, 3.5D, 2D, 3.5D),
            box(.5D, 0D, 12.5D, 3.5D, 2D, 15.5D),
            box(12.5D, 0D, 12.5D, 15.5D, 2D, 15.5D),
            box(12.5D, 0D, .5D, 15.5D, 2D, 3.5D),
            box(13D, 2D, 1D, 15D, 13D, 3D),
            box(1D, 2D, 1D, 3D, 13D, 3D),
            box(1D, 2D, 13D, 3D, 13D, 15D),
            box(13D, 2D, 13D, 15D, 13D, 15D),
            box(1D, 5D, 1D, 15D, 13D, 15D),
            box(0D, 13D, 0D, 16D, 16D, 16D)
    );

    public static final VoxelShape DRESSER_SHAPE = VoxelShapeHelper.combine(
            box(-15.5D, 0D, .5D, -12.5D, 2D, 3.5D),
            box(-15.5D, 0D, 12.5D, -12.5D, 2D, 15.5D),
            box(12.5D, 0D, 12.5D, 15.5D, 2D, 15.5D),
            box(12.5D, 0D, .5D, 15.5D, 2D, 3.5D),
            box(13D, 2D, 1D, 15D, 13D, 3D),
            box(-15D, 2D, 1D, -13D, 13D, 3D),
            box(-15D, 2D, 13D, -13D, 13D, 15D),
            box(13D, 2D, 13D, 15D, 13D, 15D),
            box(-15D, 5D, 1D, 15D, 13D, 15D),
            box(-16D, 13D, 0D, 16D, 16D, 16D)
    );

    public static final VoxelShape FLOOR_LIGHT_SHAPE = VoxelShapeHelper.combine(
            box(6D, 0D, 6D, 10D, 2D, 10D),
            box(7D, 2D, 7D, 9D, 20D, 9D),
            box(4D, 17.75D, 7D, 7D, 21.75D, 9D),
            box(9D, 17.75D, 7D, 12D, 21.75D, 9D),
            box(7D, 17.75D, 4D, 9D, 21.75D, 7D),
            box(7D, 17.75D, 9D, 9D, 21.75D, 12D),
            box(2.5D, 20.75D, 2.5D, 13.5D, 24D, 13.5D),
            box(10.25D, 24D, 10.25D, 12.5D, 28.75D, 12.5D),
            box(3.5D, 24D, 10.25D, 5.75D, 28.75D, 12.5D),
            box(3.5D, 24D, 3.5D, 5.75D, 28.75D, 5.75D),
            box(10.25D, 24D, 3.5D, 12.5D, 28.75D, 5.75D)
    );

    // Shared by both venthyr food blocks.
    public static final VoxelShape FOOD_SHAPE = box(2D, 0D, 2D, 14D, 5D, 14D);

    public static final VoxelShape LOCKBOX_SHAPE = VoxelShapeHelper.combine(
            box(2D, 1D, 4D, 14D, 10D, 12D),
            box(1.5D, 6D, 3.5D, 14.5D, 7D, 12.5D),
            box(1.5D, 1D, 3.5D, 14.5D, 2D, 12.5D),
            box(7D, 4D, 3.5D, 9D, 6D, 4.25D),
            box(12D, 0D, 4D, 14D, 1D, 6D),
            box(2D, 0D, 4D, 4D, 1D, 6D),
            box(2D, 0D, 10D, 4D, 1D, 12D),
            box(12D, 0D, 10D, 14D, 1D, 12D)
    );

    public static final VoxelShape OVEN_SHAPE = VoxelShapeHelper.combine(
            box(1D, 0D, 1D, 4D, 2D, 4D),
            box(1D, 0D, 12D, 4D, 2D, 15D),
            box(12D, 0D, 12D, 15D, 2D, 15D),
            box(12D, 0D, 1D, 15D, 2D, 4D),
            box(0D, 2D, 0D, 16D, 4D, 16D),
            box(0D, 14D, 0D, 16D, 16D, 16D),
            box(1D, 4D, 1D, 15D, 14D, 15D),
            box(3D, 5D, 0D, 13D, 13D, 1D)
    );

    public static final VoxelShape PAINTING_SMALL_SHAPE = box(0D, 0D, 14D, 16D, 16D, 16D);
    public static final VoxelShape PAINTING_WIDE_SHAPE = box(-16D, 0D, 14D, 16D, 16D, 16D);

    public static final VoxelShape PLATTER_SHAPE_0 = box(2D, 0D, 2D, 14D, 1D, 14D);
    public static final VoxelShape PLATTER_SHAPE_1 = box(2D, 0D, 2D, 14D, 2D, 14D);
    public static final VoxelShape PLATTER_SHAPE_2 = box(2D, 0D, 2D, 14D, 3D, 14D);
    public static final VoxelShape PLATTER_SHAPE_3 = box(2D, 0D, 2D, 14D, 4D, 14D);
    public static final VoxelShape PLATTER_SHAPE_4 = box(2D, 0D, 2D, 14D, 5D, 14D);
    public static final VoxelShape PLATTER_SHAPE_5 = box(2D, 0D, 2D, 14D, 6D, 14D);
    public static final VoxelShape PLATTER_SHAPE_6 = box(2D, 0D, 2D, 14D, 7D, 14D);
    public static final VoxelShape PLATTER_SHAPE_7 = box(2D, 0D, 2D, 14D, 8D, 14D);
    public static final VoxelShape PLATTER_SHAPE_8 = box(2D, 0D, 2D, 14D, 9D, 14D);
    public static final VoxelShape PLATTER_SHAPE_9 = box(2D, 0D, 2D, 14D, 10D, 14D);
    public static final VoxelShape PLATTER_SHAPE_10 = box(2D, 0D, 2D, 14D, 11D, 14D);
    public static final VoxelShape PLATTER_SHAPE_11 = box(2D, 0D, 2D, 14D, 12D, 14D);
    public static final VoxelShape PLATTER_SHAPE_12 = box(2D, 0D, 2D, 14D, 13D, 14D);
    public static final VoxelShape PLATTER_SHAPE_13 = box(2D, 0D, 2D, 14D, 14D, 14D);
    public static final VoxelShape PLATTER_SHAPE_14 = box(2D, 0D, 2D, 14D, 15D, 14D);
    public static final VoxelShape PLATTER_SHAPE_15 = box(2D, 0D, 2D, 14D, 16D, 14D);
    VoxelShape[] PLATTER_SHAPES = new VoxelShape[] {
            PLATTER_SHAPE_0, PLATTER_SHAPE_1, PLATTER_SHAPE_2,
            PLATTER_SHAPE_3, PLATTER_SHAPE_4, PLATTER_SHAPE_5,
            PLATTER_SHAPE_6, PLATTER_SHAPE_7, PLATTER_SHAPE_8,
            PLATTER_SHAPE_9, PLATTER_SHAPE_10, PLATTER_SHAPE_11,
            PLATTER_SHAPE_12, PLATTER_SHAPE_13, PLATTER_SHAPE_14,
            PLATTER_SHAPE_15
    };

    public static final VoxelShape SHELF_SINGLE_SHAPE = VoxelShapeHelper.combine(
            box(0D, 13D, 0D, 16D, 16D, 16D),
            box(13D, 9D, 10D, 16D, 13D, 16D),
            box(13D, 11D, 3D, 16D, 13D, 10D),
            box(13D, 10D, 0D, 16D, 13D, 3D),
            box(13D, 6D, 13D, 16D, 9D, 16D),
            box(13D, 3D, 12D, 16D, 6D, 16D),
            box(0D, 3D, 12D, 3D, 6D, 16D),
            box(0D, 9D, 10D, 3D, 13D, 16D),
            box(0D, 11D, 3D, 3D, 13D, 10D),
            box(0D, 10D, 0D, 3D, 13D, 3D),
            box(0D, 6D, 13D, 3D, 9D, 16D)
    );
    public static final VoxelShape SHELF_CENTER_SHAPE = box(0D, 13D, 0D, 16D, 16D, 16D);
    public static final VoxelShape SHELF_LEFT_SHAPE = VoxelShapeHelper.combine(
            box(0D, 13D, 0D, 16D, 16D, 16D),
            box(13D, 3D, 12D, 16D, 6D, 16D),
            box(13D, 9D, 10D, 16D, 13D, 16D),
            box(13D, 11D, 3D, 16D, 13D, 10D),
            box(13D, 10D, 0D, 16D, 13D, 3D),
            box(13D, 6D, 13D, 16D, 9D, 16D)
    );
    public static final VoxelShape SHELF_RIGHT_SHAPE = VoxelShapeHelper.combine(
            box(0D, 3D, 12D, 3D, 6D, 16D),
            box(0D, 6D, 13D, 3D, 9D, 16D),
            box(0D, 9D, 10D, 3D, 13D, 16D),
            box(0D, 11D, 3D, 3D, 13D, 10D),
            box(0D, 10D, 0D, 3D, 13D, 3D),
            box(0D, 13D, 0D, 16D, 16D, 16D)
    );

    public static final VoxelShape SOFA_SINGLE_SHAPE = VoxelShapeHelper.combine(
            box(1D, 0D, 1D, 4D, 2D, 4D),
            box(1D, 0D, 12D, 4D, 2D, 15D),
            box(12D, 0D, 12D, 15D, 2D, 15D),
            box(12D, 0D, 1D, 15D, 2D, 4D),
            box(0D, 2D, 0D, 16D, 6D, 16D),
            box(13D, 6D, 0D, 16D, 10D, 13D),
            box(0D, 6D, 0D, 3D, 10D, 13D),
            box(0D, 6D, 13D, 16D, 16D, 16D)
    );
    public static final VoxelShape SOFA_CENTER_SHAPE = VoxelShapeHelper.combine(
            box(0D, 2D, 0D, 16D, 6D, 16D),
            box(0D, 6D, 13D, 16D, 16D, 16D)
    );
    public static final VoxelShape SOFA_LEFT_SHAPE = VoxelShapeHelper.combine(
            box(12D, 0D, 1D, 15D, 2D, 4D),
            box(12D, 0D, 12D, 15D, 2D, 15D),
            box(0D, 2D, 0D, 16D, 6D, 16D),
            box(13D, 6D, 0D, 16D, 10D, 13D),
            box(0D, 6D, 13D, 16D, 16D, 16D)
    );
    public static final VoxelShape SOFA_RIGHT_SHAPE = VoxelShapeHelper.combine(
            box(1D, 0D, 1D, 4D, 2D, 4D),
            box(1D, 0D, 12D, 4D, 2D, 15D),
            box(0D, 2D, 13D, 16D, 16D, 16D),
            box(0D, 2D, 0D, 3D, 10D, 13D),
            box(3D, 2D, 0D, 16D, 6D, 13D)
    );
    public static final VoxelShape SOFA_CORNER_SHAPE = VoxelShapeHelper.combine(
            box(1D, 0D, 1D, 4D, 2D, 4D),
            box(1D, 0D, 12D, 4D, 2D, 15D),
            box(12D, 0D, 12D, 15D, 2D, 15D),
            box(12D, 0D, 1D, 15D, 2D, 4D),
            box(13D, 6D, 0D, 16D, 16D, 16D),
            box(0D, 6D, 13D, 13D, 16D, 16D),
            box(0D, 2D, 0D, 16D, 6D, 16D)
    );

    public static final VoxelShape STOOL_SHAPE = VoxelShapeHelper.combine(
            box(2D, 0D, 2D, 5D, 4D, 5D),
            box(2D, 0D, 11D, 5D, 4D, 14D),
            box(11D, 0D, 11D, 14D, 4D, 14D),
            box(11D, 0D, 2D, 14D, 4D, 5D),
            box(1D, 4D, 1D, 15D, 7D, 15D)
    );

    public static final VoxelShape TABLE_LARGE_SHAPE = VoxelShapeHelper.combine(
            box(-15D, 0D, 1D, -12D, 2D, 4D),
            box(12D, 0D, 1D, 15D, 2D, 4D),
            box(12D, 0D, 28D, 15D, 2D, 31D),
            box(-15D, 0D, 28D, -12D, 2D, 31D),
            box(-14.5D, 2D, 1.5D, -12.5D, 13D, 3.5D),
            box(-14.5D, 2D, 28.5D, -12.5D, 13D, 30.5D),
            box(12.5D, 2D, 28.5D, 14.5D, 13D, 30.5D),
            box(12.5D, 2D, 1.5D, 14.5D, 13D, 3.5D),
            box(-16D, 13D, 0D, 16D, 16D, 32D)
    );

    public static final VoxelShape TABLE_SMALL_SHAPE = VoxelShapeHelper.combine(
            box(1D, 0D, 1D, 4D, 2D, 4D),
            box(1D, 0D, 12D, 4D, 2D, 15D),
            box(12D, 0D, 12D, 15D, 2D, 15D),
            box(12D, 0D, 1D, 15D, 2D, 4D),
            box(12.5D, 2D, 1.5D, 14.5D, 13D, 3.5D),
            box(1.5D, 2D, 1.5D, 3.5D, 13D, 3.5D),
            box(1.5D, 2D, 12.5D, 3.5D, 13D, 14.5D),
            box(12.5D, 2D, 12.5D, 14.5D, 13D, 14.5D),
            box(0D, 13D, 0D, 16D, 16D, 16D)
    );

    public static final VoxelShape TABLE_WIDE_SHAPE = VoxelShapeHelper.combine(
            box(12D, 0D, 1D, 15D, 2D, 4D),
            box(-15D, 0D, 1D, -12D, 2D, 4D),
            box(-15D, 0D, 12D, -12D, 2D, 15D),
            box(12D, 0D, 12D, 15D, 2D, 15D),
            box(12.5D, 2D, 12.5D, 14.5D, 13D, 14.5D),
            box(12.5D, 2D, 1.5D, 14.5D, 13D, 3.5D),
            box(-14.5D, 2D, 1.5D, -12.5D, 13D, 3.5D),
            box(-14.5D, 2D, 12.5D, -12.5D, 13D, 14.5D),
            box(-16D, 13D, 0D, 16D, 16D, 16D)
    );

    public static final VoxelShape TEA_CUPS_SHAPE_0 = box(6D, 0D, 6D, 10.5D, 5D, 10D);
    public static final VoxelShape TEA_CUPS_SHAPE_1 = VoxelShapeHelper.combine(
            box(9D, 0D, 4D, 13.5D, 5D, 8D),
            box(2.5D, 0D, 7D, 8.25D, 5D, 12.75D)
    );
    public static final VoxelShape TEA_CUPS_SHAPE_2 = VoxelShapeHelper.combine(
            box(10D, 0D, 6D, 14.5D, 5D, 10D),
            box(3.5D, 0D, 9D, 9.25D, 5D, 14.75D),
            box(1.75D, 0D, 1.5D, 7.25D, 5D, 6.75D)
    );

    public static final VoxelShape TEA_SET_SHAPE = box(-11D, 0D, 2D, 11D, 9D, 14D);

    public static final VoxelShape TOMES_SHAPE_0 = box(4D, 0D, 3D, 11D, 3D, 13D);
    public static final VoxelShape TOMES_SHAPE_1 = box(2.4D, 0D, 2.25D, 12.75D, 6D, 14.3D);
    public static final VoxelShape TOMES_SHAPE_2 = box(2D, 0D, 1.75D, 13D, 9D, 14.5D);

    public static final VoxelShape WALL_LIGHT_SHAPE = VoxelShapeHelper.combine(
            box(6D, 1D, 15D, 10D, 3D, 16D),
            box(5D, 3D, 15D, 11D, 12D, 16D),
            box(6D, 12D, 15D, 10D, 14D, 16D),
            box(7D, 3.5D, 14D, 9D, 5.5D, 15D),
            box(4.25D, 2.5D, 10.5D, 11.75D, 11.5D, 14D)
    );

    public static final VoxelShape WARDROBE_BOTTOM_SHAPE = VoxelShapeHelper.combine(
            box(-16D, 0D, 0D, -12D, 3D, 4D),
            box(-16D, 0D, 12D, -12D, 3D, 16D),
            box(12D, 0D, 12D, 16D, 3D, 16D),
            box(12D, 0D, 0D, 16D, 3D, 4D),
            box(-15D, 1D, 1D, 15D, 29D, 15D),
            box(-16D, 29D, 0D, 16D, 32D, 16D)
    );

    public static final VoxelShape WARDROBE_TOP_SHAPE = VoxelShapeHelper.combine(
            box(-15D, 0D, 1D, 15D, 9D, 15D),
            box(-16D, 9D, 0D, 16D, 11D, 16D)
    );

    public static final VoxelShape WIDOW_BLOOM_SHAPE = VoxelShapeHelper.combine(
            box(6D, 0D, 6D, 10D, 3D, 10D),
            box(5.5D, 3D, 5.5D, 10.5D, 6D, 10.5D),
            box(5D, 6D, 5D, 11D, 8D, 11D),
            box(4.5D, 8D, 4.5D, 11.5D, 10D, 11.5D),
            box(5D, 10D, 5D, 11D, 11D, 11D)
    );

    static VoxelShape shape(BlockComponentHolder holder, BlockState blockState, BlockPos pos, VoxelShape fullShape)
    {
        var facing = HorizontalFacingBlockComponent.getFacing(blockState);
        var shape = VoxelShapeHelper.rotateHorizontal(fullShape, facing);

        return BlockComponentHolder.mapAsComponent(blockState, BlockComponentTypes.MULTI_BLOCK, component -> {
            var root = MultiBlockComponent.rootPosition(component.getMultiBlockType(), pos, blockState);
            if(root.equals(pos))
                return shape;

            return shape.move(
                    root.getX() - pos.getX(),
                    root.getY() - pos.getY(),
                    root.getZ() - pos.getZ()
            );
        }).orElse(shape);
    }

    // Move an already-oriented shape from the root cell to the given cell; the shape may already be
    // rotated for a presentation facing that differs from the raw state facing.
    static VoxelShape orientedShape(BlockComponentHolder holder, BlockState blockState, BlockPos pos, VoxelShape shapedShape)
    {
        return BlockComponentHolder.mapAsComponent(blockState, BlockComponentTypes.MULTI_BLOCK, component -> {
            var root = MultiBlockComponent.rootPosition(component.getMultiBlockType(), pos, blockState);
            if(root.equals(pos))
                return shapedShape;

            return shapedShape.move(
                    root.getX() - pos.getX(),
                    root.getY() - pos.getY(),
                    root.getZ() - pos.getZ()
            );
        }).orElse(shapedShape);
    }
}