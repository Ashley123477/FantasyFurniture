package xyz.apex.minecraft.fantasyfurniture.royal.common.block;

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

/**
 * Collision shapes of the Royal blocks, ported from the legacy hit box
 * definitions (extraction preserved in {@code .port/shapes.json}) and the
 * hard-coded legacy block classes (crown, candelabra, chalices, platters,
 * food, wall mirrors).
 *
 * <p>The shapes are the model geometry as drawn (model frame): the unrotated
 * geometry used for {@code FACING = NORTH}, anchored at the multiblock
 * pattern root (or the block itself for single-block pieces).
 */
@ApiStatus.Internal
public interface RoyalShapes
{
    public static final VoxelShape BED_DOUBLE_SHAPE = VoxelShapeHelper.combine(
            box(-16D, 0D, 0D, -13D, 3D, 2D),
            box(-15D, 3D, 0D, -13D, 9D, 2D),
            box(-16D, 9D, 0D, -13D, 12D, 2D),
            box(-16D, 9D, 30D, -13D, 12D, 32D),
            box(-16D, 0D, 30D, -13D, 3D, 32D),
            box(-15D, 3D, 30D, -13D, 9D, 32D),
            box(13D, 9D, 30D, 16D, 12D, 32D),
            box(13D, 0D, 30D, 16D, 3D, 32D),
            box(13D, 3D, 30D, 15D, 9D, 32D),
            box(13D, 9D, 0D, 16D, 12D, 2D),
            box(13D, 0D, 0D, 16D, 3D, 2D),
            box(13D, 3D, 0D, 15D, 9D, 2D),
            box(-15D, 3D, 2D, 15D, 5D, 32D),
            box(-13D, 2D, 30D, -12D, 3D, 32D),
            box(12D, 2D, 30D, 13D, 3D, 32D),
            box(12D, 2D, 0D, 13D, 3D, 2D),
            box(-13D, 2D, 0D, -12D, 3D, 2D),
            box(-14D, 3D, 0D, 14D, 15D, 2D),
            box(-14D, 3D, 30D, 14D, 15D, 32D),
            box(-14D, 3D, 2D, 14D, 8D, 30D));

    public static final VoxelShape BED_SINGLE_SHAPE = VoxelShapeHelper.combine(
            box(0D, 0D, 0D, 3D, 3D, 2D),
            box(1D, 3D, 0D, 3D, 9D, 2D),
            box(0D, 9D, 0D, 3D, 12D, 2D),
            box(0D, 9D, 30D, 3D, 12D, 32D),
            box(0D, 0D, 30D, 3D, 3D, 32D),
            box(1D, 3D, 30D, 3D, 9D, 32D),
            box(13D, 9D, 30D, 16D, 12D, 32D),
            box(13D, 0D, 30D, 16D, 3D, 32D),
            box(13D, 3D, 30D, 15D, 9D, 32D),
            box(13D, 9D, 0D, 16D, 12D, 2D),
            box(13D, 0D, 0D, 16D, 3D, 2D),
            box(13D, 3D, 0D, 15D, 9D, 2D),
            box(1D, 3D, 2D, 15D, 5D, 32D),
            box(3D, 2D, 30D, 4D, 3D, 32D),
            box(12D, 2D, 30D, 13D, 3D, 32D),
            box(12D, 2D, 0D, 13D, 3D, 2D),
            box(3D, 2D, 0D, 4D, 3D, 2D),
            box(2D, 3D, 0D, 14D, 15D, 2D),
            box(2D, 3D, 30D, 14D, 15D, 32D),
            box(2D, 3D, 2D, 14D, 8D, 30D));

    public static final VoxelShape BENCH_SHAPE = VoxelShapeHelper.combine(
            box(-15D, 0D, 1D, -11D, 4D, 5D),
            box(-15D, 0D, 11D, -11D, 4D, 15D),
            box(11D, 0D, 11D, 15D, 4D, 15D),
            box(11D, 0D, 1D, 15D, 4D, 5D),
            box(-14.5D, 4D, 1.5D, 14.5D, 6D, 14.5D));

    public static final VoxelShape BOOKSHELF_SHAPE = VoxelShapeHelper.combine(
            box(12D, 0D, 0D, 16D, 4D, 4D),
            box(-16D, 0D, 0D, -12D, 4D, 4D),
            box(-16D, 0D, 12D, -12D, 4D, 16D),
            box(12D, 0D, 12D, 16D, 4D, 16D),
            box(-15D, 4D, 1D, 15D, 6D, 15D),
            box(-15D, 30D, 1D, 15D, 32D, 15D),
            box(12D, 6D, 2D, 14D, 30D, 4D),
            box(12D, 6D, 12D, 14D, 30D, 14D),
            box(-14D, 6D, 12D, -12D, 30D, 14D),
            box(-14D, 6D, 2D, -12D, 30D, 4D),
            box(-13D, 6D, 4D, 13D, 30D, 13D),
            box(-13D, 17D, 2D, 13D, 19D, 4D));

    public static final VoxelShape CHAIR_SHAPE = VoxelShapeHelper.combine(
            box(1D, 0D, 1D, 3D, 3D, 4D),
            box(1D, 0D, 12D, 3D, 3D, 15D),
            box(13D, 0D, 12D, 15D, 3D, 15D),
            box(13D, 0D, 1D, 15D, 3D, 4D),
            box(13D, 3D, 2D, 15D, 5D, 4D),
            box(13D, 3D, 12D, 15D, 5D, 14D),
            box(1D, 3D, 12D, 3D, 5D, 14D),
            box(1D, 3D, 2D, 3D, 5D, 4D),
            box(1D, 5D, 1.5D, 15D, 7D, 14.5D),
            box(1D, 7D, 2D, 15D, 9D, 14D),
            box(13D, 9D, 2D, 15D, 12D, 4D),
            box(1D, 9D, 2D, 3D, 12D, 4D),
            box(1D, 12D, 1D, 3D, 15D, 4D),
            box(13D, 12D, 1D, 15D, 15D, 4D),
            box(13D, 12D, 4D, 15D, 14D, 12D),
            box(1D, 12D, 4D, 3D, 14D, 12D),
            box(1D, 7D, 12D, 15D, 14D, 14D),
            box(2D, 14D, 12D, 14D, 20D, 14D),
            box(1D, 20D, 12D, 15D, 25D, 14D),
            box(3D, 25D, 12D, 13D, 26D, 14D),
            box(5D, 26D, 12D, 11D, 27D, 14D));

    public static final VoxelShape CHANDELIER_SHAPE = VoxelShapeHelper.combine(
            box(0D, 0D, 0D, 16D, 16D, 16D));

    public static final VoxelShape CHEST_SHAPE = VoxelShapeHelper.combine(
            box(7.5D, 0D, 0.75D, 11.25D, 4D, 4.5D),
            box(-11.25D, 0D, 0.75D, -7.5D, 4D, 4.5D),
            box(-11.25D, 0D, 11.5D, -7.5D, 4D, 15.25D),
            box(7.5D, 0D, 11.5D, 11.25D, 4D, 15.25D),
            box(-12D, 4D, 1D, 12D, 6D, 15D),
            box(-11D, 6D, 2D, 11D, 16D, 14D));

    public static final VoxelShape COUNTER_CORNER_SHAPE = VoxelShapeHelper.combine(
            box(0D, 0D, 0D, 13D, 13D, 3D),
            box(0D, 0D, 3D, 16D, 13D, 16D),
            box(0D, 13D, 0D, 16D, 16D, 16D));

    public static final VoxelShape COUNTER_SINGLE_SHAPE = VoxelShapeHelper.combine(
            box(0D, 0D, 3D, 16D, 13D, 16D),
            box(0D, 13D, 0D, 16D, 16D, 16D));

    public static final VoxelShape CUSHION_SHAPE = VoxelShapeHelper.combine(
            box(1D, 0D, 1D, 5D, 4D, 5D),
            box(1D, 0D, 11D, 5D, 4D, 15D),
            box(11D, 0D, 11D, 15D, 4D, 15D),
            box(11D, 0D, 1D, 15D, 4D, 5D),
            box(1.5D, 4D, 1.5D, 14.5D, 6D, 14.5D),
            box(2D, 6D, 2D, 14D, 9D, 14D));

    // Legacy ROYAL_FLOOR_CUSHION_SHAPE: a low flat cushion (3px), not the tall pillow above.
    public static final VoxelShape FLOOR_CUSHION_SHAPE = box(2D, 0D, 2D, 14D, 3D, 14D);

    public static final VoxelShape DESK_LEFT_SHAPE = VoxelShapeHelper.combine(
            box(-16D, 14D, 0D, 16D, 16D, 16D),
            box(13D, 11D, 1D, 15D, 14D, 4D),
            box(13D, 3D, 2D, 15D, 11D, 4D),
            box(13D, 0D, 1D, 15D, 3D, 4D),
            box(-15D, 0D, 1D, -13D, 3D, 4D),
            box(-15D, 11D, 1D, -13D, 14D, 4D),
            box(-15D, 3D, 2D, -13D, 11D, 4D),
            box(-15D, 0D, 12D, -13D, 3D, 15D),
            box(-15D, 11D, 12D, -13D, 14D, 15D),
            box(-15D, 3D, 12D, -13D, 11D, 14D),
            box(13D, 0D, 12D, 15D, 3D, 15D),
            box(13D, 11D, 12D, 15D, 14D, 15D),
            box(13D, 3D, 12D, 15D, 11D, 14D),
            box(4D, 10D, 2D, 12D, 14D, 14D),
            box(6D, 12D, 1D, 10D, 13D, 2D));

    public static final VoxelShape DESK_RIGHT_SHAPE = VoxelShapeHelper.combine(
            box(-16D, 14D, 0D, 16D, 16D, 16D),
            box(13D, 11D, 1D, 15D, 14D, 4D),
            box(13D, 3D, 2D, 15D, 11D, 4D),
            box(13D, 0D, 1D, 15D, 3D, 4D),
            box(-15D, 0D, 1D, -13D, 3D, 4D),
            box(-15D, 11D, 1D, -13D, 14D, 4D),
            box(-15D, 3D, 2D, -13D, 11D, 4D),
            box(-15D, 0D, 12D, -13D, 3D, 15D),
            box(-15D, 11D, 12D, -13D, 14D, 15D),
            box(-15D, 3D, 12D, -13D, 11D, 14D),
            box(13D, 0D, 12D, 15D, 3D, 15D),
            box(13D, 11D, 12D, 15D, 14D, 15D),
            box(13D, 3D, 12D, 15D, 11D, 14D),
            box(-12D, 10D, 2D, -4D, 14D, 14D),
            box(-10D, 12D, 1D, -6D, 13D, 2D));

    public static final VoxelShape DOOR_DOUBLE_SHAPE = VoxelShapeHelper.combine(
            box(0D, 0D, 0.5D, 14D, 30D, 2.5D),
            box(14D, 0D, 0D, 16D, 32D, 3D),
            box(13D, 25D, 0D, 14D, 32D, 3D),
            box(12D, 27D, 0D, 13D, 32D, 3D),
            box(9D, 28D, 0D, 12D, 32D, 3D),
            box(5D, 29D, 0D, 9D, 32D, 3D),
            box(0D, 30D, 0D, 5D, 32D, 3D));

    public static final VoxelShape DOOR_SINGLE_SHAPE = VoxelShapeHelper.combine(
            box(0D, 0D, 0D, 2D, 32D, 3D),
            box(2D, 30D, 0D, 14D, 32D, 3D),
            box(14D, 0D, 0D, 16D, 32D, 3D),
            box(2D, 0D, 0.5D, 14D, 30D, 2.5D));

    public static final VoxelShape DRAWER_SHAPE = VoxelShapeHelper.combine(
            box(1D, 0D, 1D, 3D, 3D, 4D),
            box(1D, 0D, 12D, 3D, 3D, 15D),
            box(13D, 0D, 12D, 15D, 3D, 15D),
            box(13D, 0D, 1D, 15D, 3D, 4D),
            box(13D, 3D, 2D, 15D, 14D, 4D),
            box(1D, 3D, 2D, 3D, 14D, 4D),
            box(1D, 3D, 12D, 3D, 14D, 14D),
            box(13D, 3D, 12D, 15D, 14D, 14D),
            box(0.5D, 5D, 1.5D, 15.5D, 7D, 14.5D),
            box(0D, 14D, 0D, 16D, 16D, 16D),
            box(2D, 7D, 3D, 14D, 14D, 13D));

    public static final VoxelShape DRESSER_SHAPE = VoxelShapeHelper.combine(
            box(-15D, 0D, 1D, -13D, 3D, 4D),
            box(-15D, 0D, 12D, -13D, 3D, 15D),
            box(13D, 0D, 12D, 15D, 3D, 15D),
            box(13D, 0D, 1D, 15D, 3D, 4D),
            box(13D, 3D, 2D, 15D, 14D, 4D),
            box(-15D, 3D, 2D, -13D, 14D, 4D),
            box(-15D, 3D, 12D, -13D, 14D, 14D),
            box(13D, 3D, 12D, 15D, 14D, 14D),
            box(-15.5D, 5D, 1.5D, 15.5D, 7D, 14.5D),
            box(-16D, 14D, 0D, 16D, 16D, 16D),
            box(-14D, 7D, 3D, 14D, 14D, 13D));

    public static final VoxelShape FLOOR_LIGHT_SHAPE = VoxelShapeHelper.combine(
            box(6D, 0D, 6D, 10D, 2D, 10D),
            box(7D, 2D, 7D, 9D, 30D, 9D),
            box(3D, 20D, 7D, 13D, 22D, 9D),
            box(11D, 22D, 7D, 13D, 29D, 9D),
            box(3D, 22D, 7D, 5D, 29D, 9D),
            box(2.5D, 24D, 6.5D, 5.5D, 25D, 9.5D),
            box(6.5D, 25D, 6.5D, 9.5D, 26D, 9.5D),
            box(10.5D, 24D, 6.5D, 13.5D, 25D, 9.5D));

    public static final VoxelShape LOCKBOX_SHAPE = VoxelShapeHelper.combine(
            box(2.5D, 0D, 3.5D, 13.5D, 9.25D, 12.5D));

    public static final VoxelShape OVEN_SHAPE = VoxelShapeHelper.combine(
            box(0D, 0D, 0D, 3.5D, 4D, 3.5D),
            box(0D, 0D, 12.5D, 3.5D, 4D, 16D),
            box(12.5D, 0D, 12.5D, 16D, 4D, 16D),
            box(12.5D, 0D, 0D, 16D, 4D, 3.5D),
            box(0D, 4D, 0D, 16D, 6D, 16D),
            box(0D, 14D, 0D, 16D, 16D, 16D),
            box(0.5D, 6D, 0.5D, 15.5D, 14D, 15.5D),
            box(2.5D, 7D, -0.5D, 12.5D, 13D, 0.5D));

    public static final VoxelShape PAINTING_SMALL_SHAPE = VoxelShapeHelper.combine(
            box(0D, 0D, 14D, 3D, 3D, 16D),
            box(0D, 13D, 14D, 3D, 16D, 16D),
            box(13D, 13D, 14D, 16D, 16D, 16D),
            box(13D, 0D, 14D, 16D, 3D, 16D),
            box(3D, 1D, 14D, 13D, 3D, 16D),
            box(3D, 13D, 14D, 13D, 15D, 16D),
            box(1D, 3D, 14D, 15D, 13D, 16D));

    public static final VoxelShape PAINTING_WIDE_SHAPE = VoxelShapeHelper.combine(
            box(-16D, 0D, 14D, -13D, 3D, 16D),
            box(-16D, 13D, 14D, -13D, 16D, 16D),
            box(13D, 13D, 14D, 16D, 16D, 16D),
            box(13D, 0D, 14D, 16D, 3D, 16D),
            box(-13D, 1D, 14D, 13D, 3D, 16D),
            box(-13D, 13D, 14D, 13D, 15D, 16D),
            box(-15D, 3D, 14D, 15D, 13D, 16D));

    public static final VoxelShape SHELF_CENTER_SHAPE = VoxelShapeHelper.combine(
            box(0D, 14D, 0D, 16D, 16D, 16D));

    public static final VoxelShape SHELF_LEFT_SHAPE = VoxelShapeHelper.combine(
            box(0D, 14D, 0D, 16D, 16D, 16D),
            box(13D, 11D, 3D, 15D, 14D, 6D),
            box(13D, 12D, 6D, 15D, 14D, 16D),
            box(13D, 8D, 14D, 15D, 12D, 16D),
            box(13D, 5D, 13D, 15D, 8D, 16D));

    public static final VoxelShape SHELF_RIGHT_SHAPE = VoxelShapeHelper.combine(
            box(0D, 14D, 0D, 16D, 16D, 16D),
            box(1D, 11D, 3D, 3D, 14D, 6D),
            box(1D, 12D, 6D, 3D, 14D, 16D),
            box(1D, 8D, 14D, 3D, 12D, 16D),
            box(1D, 5D, 13D, 3D, 8D, 16D));

    public static final VoxelShape SHELF_SINGLE_SHAPE = VoxelShapeHelper.combine(
            box(0D, 14D, 0D, 16D, 16D, 16D),
            box(13D, 11D, 3D, 15D, 14D, 6D),
            box(13D, 12D, 6D, 15D, 14D, 16D),
            box(13D, 8D, 14D, 15D, 12D, 16D),
            box(13D, 5D, 13D, 15D, 8D, 16D),
            box(1D, 5D, 13D, 3D, 8D, 16D),
            box(1D, 11D, 3D, 3D, 14D, 6D),
            box(1D, 12D, 6D, 3D, 14D, 16D),
            box(1D, 8D, 14D, 3D, 12D, 16D));

    public static final VoxelShape SOFA_CENTER_SHAPE = VoxelShapeHelper.combine(
            box(0D, 4D, 1.5D, 16D, 6D, 14.5D),
            box(0D, 6D, 12D, 16D, 16D, 14D));

    public static final VoxelShape SOFA_CORNER_SHAPE = VoxelShapeHelper.combine(
            box(0.5D, 0D, 0.5D, 4.25D, 4D, 4.25D),
            box(11.5D, 0D, 11.25D, 15.25D, 4D, 15D),
            box(12D, 0D, 1D, 15D, 3D, 3D),
            box(12D, 3D, 1D, 14D, 4D, 3D),
            box(1D, 3D, 12D, 3D, 4D, 14D),
            box(1D, 0D, 12D, 3D, 3D, 15D),
            box(0D, 4D, 1.5D, 1.5D, 6D, 14.5D),
            box(1.5D, 4D, 0D, 14.5D, 6D, 14.5D),
            box(12D, 6D, 0D, 14D, 16D, 14D),
            box(0D, 6D, 12D, 12D, 16D, 14D));

    public static final VoxelShape SOFA_LEFT_SHAPE = VoxelShapeHelper.combine(
            box(13D, 0D, 1D, 15D, 3D, 4D),
            box(13D, 0D, 12D, 15D, 3D, 15D),
            box(13D, 3D, 12D, 15D, 4D, 14D),
            box(13D, 3D, 2D, 15D, 4D, 4D),
            box(0D, 4D, 1.5D, 15D, 6D, 14.5D),
            box(0D, 6D, 12D, 15D, 13D, 14D),
            box(0D, 13D, 12D, 14D, 15D, 14D),
            box(0D, 15D, 12D, 12D, 16D, 14D),
            box(13D, 6D, 2D, 15D, 9D, 12D));

    public static final VoxelShape SOFA_RIGHT_SHAPE = VoxelShapeHelper.combine(
            box(1D, 0D, 1D, 3D, 3D, 4D),
            box(1D, 0D, 12D, 3D, 3D, 15D),
            box(1D, 3D, 12D, 3D, 4D, 14D),
            box(1D, 3D, 2D, 3D, 4D, 4D),
            box(1D, 4D, 1.5D, 16D, 6D, 14.5D),
            box(1D, 6D, 12D, 16D, 13D, 14D),
            box(2D, 13D, 12D, 16D, 15D, 14D),
            box(4D, 15D, 12D, 16D, 16D, 14D),
            box(1D, 6D, 2D, 3D, 9D, 12D));

    public static final VoxelShape SOFA_SINGLE_SHAPE = VoxelShapeHelper.combine(
            box(13D, 0D, 12D, 15D, 3D, 15D),
            box(13D, 0D, 1D, 15D, 3D, 4D),
            box(1D, 0D, 1D, 3D, 3D, 4D),
            box(1D, 0D, 12D, 3D, 3D, 15D),
            box(1D, 3D, 12D, 3D, 4D, 14D),
            box(13D, 3D, 12D, 15D, 4D, 14D),
            box(13D, 3D, 2D, 15D, 4D, 4D),
            box(1D, 3D, 2D, 3D, 4D, 4D),
            box(1D, 4D, 1.5D, 15D, 6D, 14.5D),
            box(13D, 6D, 2D, 15D, 9D, 12D),
            box(1D, 6D, 2D, 3D, 9D, 12D),
            box(1D, 6D, 12D, 15D, 13D, 14D),
            box(2D, 13D, 12D, 14D, 15D, 14D),
            box(4D, 15D, 12D, 12D, 16D, 14D));

    public static final VoxelShape STOOL_SHAPE = VoxelShapeHelper.combine(
            box(1D, 0D, 1D, 5D, 4D, 5D),
            box(1D, 0D, 11D, 5D, 4D, 15D),
            box(11D, 0D, 11D, 15D, 4D, 15D),
            box(11D, 0D, 1D, 15D, 4D, 5D),
            box(1.5D, 4D, 1.5D, 14.5D, 6D, 14.5D));

    public static final VoxelShape TABLE_LARGE_SHAPE = VoxelShapeHelper.combine(
            box(-15D, 0D, 1D, -11D, 14D, 5D),
            box(-15D, 0D, 27D, -11D, 14D, 31D),
            box(11D, 0D, 27D, 15D, 14D, 31D),
            box(11D, 0D, 1D, 15D, 14D, 5D),
            box(-16D, 14D, 0D, 16D, 16D, 32D));

    public static final VoxelShape TABLE_SMALL_SHAPE = VoxelShapeHelper.combine(
            box(1D, 0D, 1D, 5D, 14D, 5D),
            box(1D, 0D, 11D, 5D, 14D, 15D),
            box(11D, 0D, 11D, 15D, 14D, 15D),
            box(11D, 0D, 1D, 15D, 14D, 5D),
            box(0D, 14D, 0D, 16D, 16D, 16D));

    public static final VoxelShape TABLE_WIDE_SHAPE = VoxelShapeHelper.combine(
            box(-15D, 0D, 1D, -11D, 14D, 5D),
            box(-15D, 0D, 11D, -11D, 14D, 15D),
            box(11D, 0D, 11D, 15D, 14D, 15D),
            box(11D, 0D, 1D, 15D, 14D, 5D),
            box(-16D, 14D, 0D, 16D, 16D, 16D));

    public static final VoxelShape WALL_LIGHT_SHAPE = VoxelShapeHelper.combine(
            box(4.75D, 1D, 11.75D, 11.25D, 13D, 16D));

    public static final VoxelShape WARDROBE_BOTTOM_SHAPE = VoxelShapeHelper.combine(
            box(12D, 0D, 2D, 14D, 3D, 5D),
            box(-14D, 0D, 2D, -12D, 3D, 5D),
            box(-14D, 0D, 11D, -12D, 3D, 14D),
            box(12D, 0D, 11D, 14D, 3D, 14D),
            box(12D, 3D, 11D, 14D, 4D, 13D),
            box(12D, 3D, 3D, 14D, 4D, 5D),
            box(-14D, 3D, 3D, -12D, 4D, 5D),
            box(-14D, 3D, 11D, -12D, 4D, 13D),
            box(-15D, 4D, 1D, 15D, 6D, 15D),
            box(12D, 6D, 2D, 14D, 30D, 4D),
            box(-14D, 6D, 2D, -12D, 30D, 4D),
            box(-14D, 6D, 12D, -12D, 30D, 14D),
            box(12D, 6D, 12D, 14D, 30D, 14D),
            box(-12D, 6D, 3D, 12D, 30D, 13D),
            box(-15D, 30D, 1D, 15D, 32D, 15D));

    public static final VoxelShape WARDROBE_TOP_SHAPE = VoxelShapeHelper.combine(
            box(12D, 0D, 2D, 14D, 14D, 4D),
            box(-14D, 0D, 2D, -12D, 14D, 4D),
            box(-14D, 0D, 12D, -12D, 14D, 14D),
            box(12D, 0D, 12D, 14D, 14D, 14D),
            box(-15D, 14D, 1D, 15D, 16D, 15D),
            box(-13D, 0D, 3D, 13D, 14D, 13D));

    public static final VoxelShape CANDELABRA_SHAPE = VoxelShapeHelper.combine(
            box(6D, 0D, 6D, 10D, 2D, 10D),
            box(7D, 2D, 7D, 9D, 14D, 9D),
            box(3D, 5D, 7D, 13D, 7D, 9D),
            box(11D, 7D, 7D, 13D, 13D, 9D),
            box(3D, 7D, 7D, 5D, 13D, 9D),
            box(2.5D, 9D, 6.5D, 5.5D, 10D, 9.5D),
            box(6.5D, 10D, 6.5D, 9.5D, 11D, 9.5D),
            box(10.5D, 9D, 6.5D, 13.5D, 10D, 9.5D));

    public static final VoxelShape CHALICES_SHAPE_0 = VoxelShapeHelper.combine(
            box(6.5D, 0D, 6.5D, 9.5D, 8D, 9.5D));

    public static final VoxelShape CHALICES_SHAPE_1 = VoxelShapeHelper.combine(
            box(9.5D, 0D, 5.5D, 12.5D, 8D, 8.5D),
            box(2.5D, 0D, 8.5D, 5.5D, 8D, 11.5D));

    public static final VoxelShape CHALICES_SHAPE_2 = VoxelShapeHelper.combine(
            box(10.5D, 0D, 6.5D, 13.5D, 8D, 9.5D),
            box(2.5D, 0D, 9.5D, 5.5D, 8D, 12.5D),
            box(5.5D, 0D, 2.5D, 8.5D, 8D, 5.5D));

    public static final VoxelShape CROWN_SHAPE = VoxelShapeHelper.combine(
            box(2D, 0D, 2D, 14D, 5D, 14D));

    public static final VoxelShape CUSHIONED_CROWN_SHAPE = VoxelShapeHelper.combine(
            box(2D, 0D, 2D, 14D, 8D, 14D));

    public static final VoxelShape FOOD_SHAPE = VoxelShapeHelper.combine(
            box(2D, 0D, 2D, 14D, 5D, 14D));

    public static final VoxelShape PLATTER_SHAPE_0 = VoxelShapeHelper.combine(
            box(2D, 0D, 2D, 14D, 1D, 14D));

    public static final VoxelShape PLATTER_SHAPE_1 = VoxelShapeHelper.combine(
            box(2D, 0D, 2D, 14D, 2D, 14D));

    public static final VoxelShape PLATTER_SHAPE_2 = VoxelShapeHelper.combine(
            box(2D, 0D, 2D, 14D, 3D, 14D));

    public static final VoxelShape PLATTER_SHAPE_3 = VoxelShapeHelper.combine(
            box(2D, 0D, 2D, 14D, 4D, 14D));

    public static final VoxelShape PLATTER_SHAPE_4 = VoxelShapeHelper.combine(
            box(2D, 0D, 2D, 14D, 5D, 14D));

    public static final VoxelShape PLATTER_SHAPE_5 = VoxelShapeHelper.combine(
            box(2D, 0D, 2D, 14D, 6D, 14D));

    public static final VoxelShape PLATTER_SHAPE_6 = VoxelShapeHelper.combine(
            box(2D, 0D, 2D, 14D, 7D, 14D));

    public static final VoxelShape PLATTER_SHAPE_7 = VoxelShapeHelper.combine(
            box(2D, 0D, 2D, 14D, 8D, 14D));

    public static final VoxelShape PLATTER_SHAPE_8 = VoxelShapeHelper.combine(
            box(2D, 0D, 2D, 14D, 9D, 14D));

    public static final VoxelShape PLATTER_SHAPE_9 = VoxelShapeHelper.combine(
            box(2D, 0D, 2D, 14D, 10D, 14D));

    public static final VoxelShape PLATTER_SHAPE_10 = VoxelShapeHelper.combine(
            box(2D, 0D, 2D, 14D, 11D, 14D));

    public static final VoxelShape PLATTER_SHAPE_11 = VoxelShapeHelper.combine(
            box(2D, 0D, 2D, 14D, 12D, 14D));

    public static final VoxelShape PLATTER_SHAPE_12 = VoxelShapeHelper.combine(
            box(2D, 0D, 2D, 14D, 13D, 14D));

    public static final VoxelShape PLATTER_SHAPE_13 = VoxelShapeHelper.combine(
            box(2D, 0D, 2D, 14D, 14D, 14D));

    public static final VoxelShape PLATTER_SHAPE_14 = VoxelShapeHelper.combine(
            box(2D, 0D, 2D, 14D, 15D, 14D));

    public static final VoxelShape PLATTER_SHAPE_15 = VoxelShapeHelper.combine(
            box(2D, 0D, 2D, 14D, 16D, 14D));

    public static final VoxelShape[] PLATTER_SHAPES = new VoxelShape[] {
            PLATTER_SHAPE_0, PLATTER_SHAPE_1,
            PLATTER_SHAPE_2, PLATTER_SHAPE_3,
            PLATTER_SHAPE_4, PLATTER_SHAPE_5,
            PLATTER_SHAPE_6, PLATTER_SHAPE_7,
            PLATTER_SHAPE_8, PLATTER_SHAPE_9,
            PLATTER_SHAPE_10, PLATTER_SHAPE_11,
            PLATTER_SHAPE_12, PLATTER_SHAPE_13,
            PLATTER_SHAPE_14, PLATTER_SHAPE_15};

    public static final VoxelShape WALL_MIRROR_SHAPE = VoxelShapeHelper.combine(
            box(1D, 0D, 15D, 4D, 3D, 16D),
            box(1D, 13D, 15D, 4D, 16D, 16D),
            box(12D, 13D, 15D, 15D, 16D, 16D),
            box(12D, 0D, 15D, 15D, 3D, 16D),
            box(2D, 1D, 15D, 14D, 15D, 16D));

    public static final VoxelShape WALL_MIRROR_MULTI_SHAPE = VoxelShapeHelper.combine(
            box(1D, 2D, 15D, 4D, 5D, 16D),
            box(1D, 27D, 15D, 4D, 30D, 16D),
            box(12D, 27D, 15D, 15D, 30D, 16D),
            box(12D, 2D, 15D, 15D, 5D, 16D),
            box(2D, 3D, 15D, 14D, 29D, 16D));

    /**
     * Returns the collision shape for the given block state at the given position.
     *
     * @param holder      Block (must carry the block state's components)
     * @param blockState  Block state
     * @param pos         Position of the block
     * @param fullShape   Full multiblock shape as drawn (model frame, root anchored)
     */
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

    /**
     * Moves an already-facing-oriented multiblock shape from the root cell to the given cell of the
     * multiblock. Use for shapes whose facing orientation was applied by the caller (e.g. shapes that
     * must follow a model presentation rotation that differs from the raw facing).
     *
     * @param holder      Block (must carry the block state's components)
     * @param blockState  Block state
     * @param pos         Position of the block
     * @param shapedShape Shape already oriented for the state's facing (model frame, root anchored)
     */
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
