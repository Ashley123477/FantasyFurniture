package xyz.apex.minecraft.fantasyfurniture.dunmer.common.block;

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
 * Collision shapes of the Dunmer furniture blocks, ported verbatim from the legacy
 * {@code HitBoxes.Dunmer} class (extraction preserved in {@code .port/shapes.json}).
 *
 * <p>The shapes are the model geometry as drawn (model frame): the unrotated geometry
 * used for {@code FACING = NORTH}, anchored at the multiblock pattern root (or the
 * block itself for single-block pieces). See {@code DunmerFurnitureSet} for the
 * multiblock conventions.
 */
@ApiStatus.Internal
public interface DunmerShapes
{
    public static final VoxelShape BED_DOUBLE_SHAPE = VoxelShapeHelper.combine(
            box(14D, 0D, 30D, 16D, 13D, 32D),
            box(14D, 0D, 0D, 16D, 11D, 2D),
            box(-16D, 0D, 0D, -14D, 11D, 2D),
            box(-16D, 0D, 30D, -14D, 13D, 32D),
            box(-14D, 3D, 30D, 14D, 14.25D, 32D),
            box(-14D, 3D, 0D, 14D, 12.25D, 2D),
            box(-15D, 5D, 2D, 15D, 8D, 30D),
            box(-16D, 3D, 2D, 16D, 5D, 30D));

    public static final VoxelShape BED_SINGLE_SHAPE = VoxelShapeHelper.combine(
            box(14D, 0D, 30D, 16D, 13D, 32D),
            box(14D, 0D, 0D, 16D, 11D, 2D),
            box(0D, 0D, 0D, 2D, 11D, 2D),
            box(0D, 0D, 30D, 2D, 13D, 32D),
            box(2D, 3D, 30D, 14D, 14.25D, 32D),
            box(2D, 3D, 0D, 14D, 12.25D, 2D),
            box(1D, 5D, 2D, 15D, 8D, 30D),
            box(0D, 3D, 2D, 16D, 5D, 30D));

    public static final VoxelShape BENCH_SHAPE = VoxelShapeHelper.combine(
            box(12D, 0D, 2D, 14D, 5D, 4D),
            box(-14D, 0D, 2D, -12D, 5D, 4D),
            box(-14D, 0D, 12D, -12D, 5D, 14D),
            box(12D, 0D, 12D, 14D, 5D, 14D),
            box(-15D, 5D, 1D, 15D, 7D, 15D),
            box(12.5D, 2.5D, 4D, 13.5D, 3.5D, 12D),
            box(-13.5D, 2.5D, 4D, -12.5D, 3.5D, 12D));

    public static final VoxelShape BOOKSHELF_SHAPE = VoxelShapeHelper.combine(
            box(-14D, 0D, 2D, -12D, 30D, 4D),
            box(-14D, 0D, 12D, -12D, 30D, 14D),
            box(12D, 0D, 12D, 14D, 30D, 14D),
            box(12D, 0D, 2D, 14D, 30D, 4D),
            box(-12D, 9D, 4D, 12D, 32D, 12D),
            box(-15D, 9D, 1D, 15D, 11D, 15D),
            box(-15D, 19D, 1D, 15D, 21D, 15D),
            box(-15D, 30D, 1D, 15D, 32D, 15D));

    public static final VoxelShape CHAIR_SHAPE = VoxelShapeHelper.combine(
            box(2D, 0D, 2D, 4D, 4D, 4D),
            box(2D, 0D, 12D, 4D, 4D, 14D),
            box(12D, 0D, 12D, 14D, 4D, 14D),
            box(12D, 0D, 2D, 14D, 4D, 4D),
            box(11.5D, 4D, 2.5D, 13.5D, 7D, 4.5D),
            box(2.5D, 4D, 2.5D, 4.5D, 7D, 4.5D),
            box(2.5D, 4D, 11.5D, 4.5D, 7D, 13.5D),
            box(11.5D, 4D, 11.5D, 13.5D, 7D, 13.5D),
            box(2D, 7D, 1D, 14D, 9D, 15D),
            box(2.5D, 9D, 11.5D, 13.5D, 31.5D, 13.5D));

    public static final VoxelShape CHANDELIER_SHAPE = VoxelShapeHelper.combine(
            box(1D, 2D, 1D, 15D, 16D, 15D));

    public static final VoxelShape CHEST_SHAPE = VoxelShapeHelper.combine(
            box(12D, 0D, 2D, 14D, 14D, 4D),
            box(-14D, 0D, 2D, -12D, 14D, 4D),
            box(-14D, 0D, 12D, -12D, 14D, 14D),
            box(12D, 0D, 12D, 14D, 14D, 14D),
            box(-15D, 4D, 1D, 15D, 6D, 15D),
            box(-15D, 14D, 1D, 15D, 16D, 15D),
            box(-13D, 6D, 3D, 13D, 14D, 13D),
            box(-2D, 11D, 2D, 2D, 14D, 3D));

    public static final VoxelShape COUNTER_CORNER_SHAPE = VoxelShapeHelper.combine(
            box(0D, 0D, 0D, 2D, 1D, 2D),
            box(11D, 0D, 0D, 13D, 1D, 5D),
            box(13D, 0D, 3D, 16D, 1D, 5D),
            box(14D, 0D, 14D, 16D, 1D, 16D),
            box(0D, 0D, 14D, 2D, 1D, 16D),
            box(0D, 1D, 3D, 16D, 14D, 16D),
            box(0D, 1D, 0D, 13D, 14D, 3D),
            box(0D, 14D, 0D, 16D, 16D, 16D));

    public static final VoxelShape COUNTER_SINGLE_SHAPE = VoxelShapeHelper.combine(
            box(0D, 0D, 3D, 2D, 1D, 5D),
            box(0D, 0D, 14D, 2D, 1D, 16D),
            box(14D, 0D, 14D, 16D, 1D, 16D),
            box(14D, 0D, 3D, 16D, 1D, 5D),
            box(0D, 1D, 3D, 16D, 14D, 16D),
            box(0D, 14D, 0D, 16D, 16D, 16D));

    public static final VoxelShape CUSHION_SHAPE = VoxelShapeHelper.combine(
            box(3D, 0D, 3D, 5D, 4D, 5D),
            box(3D, 0D, 11D, 5D, 4D, 13D),
            box(11D, 0D, 11D, 13D, 4D, 13D),
            box(11D, 0D, 3D, 13D, 4D, 5D),
            box(2D, 4D, 2D, 14D, 5D, 14D),
            box(2.5D, 5D, 2.5D, 13.5D, 7D, 13.5D));

    public static final VoxelShape DESK_LEFT_SHAPE = VoxelShapeHelper.combine(
            box(12D, 0D, 2D, 14D, 14D, 4D),
            box(-14D, 0D, 2D, -12D, 14D, 4D),
            box(-14D, 0D, 12D, -12D, 14D, 14D),
            box(12D, 0D, 12D, 14D, 14D, 14D),
            box(-16D, 14D, 0D, 16D, 16D, 16D),
            box(4D, 10D, 2D, 11D, 14D, 11D));

    public static final VoxelShape DESK_RIGHT_SHAPE = VoxelShapeHelper.combine(
            box(12D, 0D, 2D, 14D, 14D, 4D),
            box(-14D, 0D, 2D, -12D, 14D, 4D),
            box(-14D, 0D, 12D, -12D, 14D, 14D),
            box(12D, 0D, 12D, 14D, 14D, 14D),
            box(-16D, 14D, 0D, 16D, 16D, 16D),
            box(-11D, 10D, 2D, -4D, 14D, 11D));

    public static final VoxelShape DOOR_DOUBLE_SHAPE = VoxelShapeHelper.combine(
            box(0D, 0D, 0D, 16D, 32D, 2D));

    public static final VoxelShape DOOR_SINGLE_SHAPE = VoxelShapeHelper.combine(
            box(0D, 0D, 0D, 16D, 21D, 2D),
            box(0D, 29D, 0D, 16D, 32D, 2D),
            box(13D, 21D, 0D, 16D, 29D, 2D),
            box(0D, 21D, 0D, 3D, 29D, 2D),
            box(4D, 21D, 0.5D, 5D, 30D, 1.5D),
            box(6D, 21D, 0.5D, 7D, 30D, 1.5D),
            box(9D, 21D, 0.5D, 10D, 30D, 1.5D),
            box(11D, 21D, 0.5D, 12D, 30D, 1.5D),
            box(3D, 27D, 0.5D, 13D, 28D, 1.5D),
            box(3D, 22D, 0.5D, 13D, 23D, 1.5D));

    public static final VoxelShape DRAWER_SHAPE = VoxelShapeHelper.combine(
            box(1D, 0D, 1D, 3D, 14D, 3D),
            box(1D, 0D, 13D, 3D, 14D, 15D),
            box(13D, 0D, 13D, 15D, 14D, 15D),
            box(13D, 0D, 1D, 15D, 14D, 3D),
            box(0D, 14D, 0D, 16D, 16D, 16D),
            box(1D, 6D, 1D, 15D, 8D, 15D),
            box(2D, 6D, 2D, 14D, 14D, 14D));

    public static final VoxelShape DRESSER_SHAPE = VoxelShapeHelper.combine(
            box(-15D, 0D, 1D, -13D, 14D, 3D),
            box(-15D, 0D, 13D, -13D, 14D, 15D),
            box(13D, 0D, 13D, 15D, 14D, 15D),
            box(13D, 0D, 1D, 15D, 14D, 3D),
            box(-16D, 14D, 0D, 16D, 16D, 16D),
            box(-15D, 6D, 1D, 15D, 8D, 15D),
            box(-14D, 8D, 2D, 14D, 14D, 14D));

    public static final VoxelShape FLOOR_LIGHT_SHAPE = VoxelShapeHelper.combine(
            box(6D, 0D, 6D, 10D, 2D, 10D),
            box(7D, 2D, 7D, 9D, 22D, 9D),
            box(6D, 22D, 6D, 10D, 27D, 10D),
            box(7D, 27D, 7D, 9D, 28D, 9D));

    public static final VoxelShape LOCKBOX_SHAPE = VoxelShapeHelper.combine(
            box(2D, 0D, 3D, 14D, 14D, 13D));

    public static final VoxelShape OVEN_SHAPE = VoxelShapeHelper.combine(
            box(12.5D, 0D, 6.5D, 15.5D, 3D, 9.5D),
            box(-15.5D, 0D, 6.5D, -12.5D, 3D, 9.5D),
            box(-15D, 3D, 7D, -13D, 16D, 9D),
            box(13D, 3D, 7D, 15D, 16D, 9D),
            box(-16D, 12D, 7D, 16D, 14D, 9D),
            box(-5D, 10.5D, 5.5D, 5D, 15.5D, 10.5D),
            box(-6D, 0D, 2D, 6D, 3D, 14D));

    public static final VoxelShape PAINTING_SMALL_SHAPE = VoxelShapeHelper.combine(
            box(0D, 1D, 14D, 16D, 3D, 16D),
            box(0D, 13D, 14D, 16D, 15D, 16D),
            box(1D, 3D, 14D, 15D, 13D, 16D));

    public static final VoxelShape PAINTING_WIDE_SHAPE = VoxelShapeHelper.combine(
            box(-16D, 0D, 14D, 16D, 2D, 16D),
            box(-16D, 14D, 14D, 16D, 16D, 16D),
            box(-15D, 2D, 14D, 15D, 14D, 16D));

    public static final VoxelShape SHELF_CENTER_SHAPE = VoxelShapeHelper.combine(
            box(0D, 14D, 0D, 16D, 16D, 16D));

    public static final VoxelShape SHELF_LEFT_SHAPE = VoxelShapeHelper.combine(
            box(13D, 8D, 14D, 15D, 14D, 16D),
            box(0D, 14D, 0D, 16D, 16D, 16D));

    public static final VoxelShape SHELF_RIGHT_SHAPE = VoxelShapeHelper.combine(
            box(1D, 8D, 14D, 3D, 14D, 16D),
            box(0D, 14D, 0D, 16D, 16D, 16D));

    public static final VoxelShape SHELF_SINGLE_SHAPE = VoxelShapeHelper.combine(
            box(13D, 8D, 14D, 15D, 14D, 16D),
            box(1D, 8D, 14D, 3D, 14D, 16D),
            box(0D, 14D, 0D, 16D, 16D, 16D));

    public static final VoxelShape SOFA_CENTER_SHAPE = VoxelShapeHelper.combine(
            box(0D, 4D, 1D, 16D, 6D, 15D),
            box(0D, 6D, 2D, 16D, 7D, 12D),
            box(0D, 6D, 12D, 16D, 16D, 14D));

    public static final VoxelShape SOFA_CORNER_SHAPE = VoxelShapeHelper.combine(
            box(2D, 0D, 12D, 4D, 4D, 14D),
            box(2D, 0D, 2D, 4D, 4D, 4D),
            box(12D, 0D, 2D, 14D, 4D, 4D),
            box(12D, 0D, 12D, 14D, 4D, 14D),
            box(12D, 6D, 12D, 14D, 16D, 14D),
            box(12D, 6D, 0D, 14D, 16D, 12D),
            box(0D, 6D, 12D, 12D, 16D, 14D),
            box(1D, 4D, 0D, 15D, 6D, 15D),
            box(0D, 4D, 1D, 1D, 6D, 15D),
            box(0D, 6D, 2D, 13D, 7D, 13D),
            box(2D, 6D, 0D, 13D, 7D, 2D));

    public static final VoxelShape SOFA_LEFT_SHAPE = VoxelShapeHelper.combine(
            box(0D, 4D, 1D, 16D, 6D, 15D),
            box(0D, 6D, 2D, 13D, 7D, 12D),
            box(0D, 6D, 12D, 15D, 16D, 14D),
            box(13D, 10D, 2D, 15D, 12D, 12D),
            box(13D, 6D, 3D, 15D, 10D, 12D),
            box(12D, 0D, 12D, 14D, 4D, 14D),
            box(12D, 0D, 2D, 14D, 4D, 4D));

    public static final VoxelShape SOFA_RIGHT_SHAPE = VoxelShapeHelper.combine(
            box(0D, 4D, 1D, 16D, 6D, 15D),
            box(3D, 6D, 2D, 16D, 7D, 12D),
            box(1D, 6D, 12D, 16D, 16D, 14D),
            box(1D, 10D, 2D, 3D, 12D, 12D),
            box(1D, 6D, 3D, 3D, 10D, 12D),
            box(2D, 0D, 12D, 4D, 4D, 14D),
            box(2D, 0D, 2D, 4D, 4D, 4D));

    public static final VoxelShape SOFA_SINGLE_SHAPE = VoxelShapeHelper.combine(
            box(0D, 4D, 1D, 16D, 6D, 15D),
            box(2D, 0D, 12D, 4D, 4D, 14D),
            box(2D, 0D, 2D, 4D, 4D, 4D),
            box(12D, 0D, 2D, 14D, 4D, 4D),
            box(12D, 0D, 12D, 14D, 4D, 14D),
            box(1D, 6D, 12D, 15D, 16D, 14D),
            box(13D, 10D, 2D, 15D, 12D, 12D),
            box(13D, 6D, 3D, 15D, 10D, 5D),
            box(1D, 6D, 3D, 3D, 10D, 5D),
            box(1D, 10D, 2D, 3D, 12D, 12D),
            box(3D, 6D, 2D, 13D, 7D, 13D));

    public static final VoxelShape STOOL_SHAPE = VoxelShapeHelper.combine(
            box(12D, 0D, 2D, 14D, 5D, 4D),
            box(2D, 0D, 2D, 4D, 5D, 4D),
            box(2D, 0D, 12D, 4D, 5D, 14D),
            box(12D, 0D, 12D, 14D, 5D, 14D),
            box(1D, 5D, 1D, 15D, 7D, 15D),
            box(12.5D, 2.5D, 4D, 13.5D, 3.5D, 12D),
            box(2.5D, 2.5D, 4D, 3.5D, 3.5D, 12D));

    public static final VoxelShape TABLE_LARGE_SHAPE = VoxelShapeHelper.combine(
            box(12D, 0D, 2D, 14D, 14D, 4D),
            box(-14D, 0D, 2D, -12D, 14D, 4D),
            box(-14D, 0D, 28D, -12D, 14D, 30D),
            box(12D, 0D, 28D, 14D, 14D, 30D),
            box(-16D, 14D, 0D, 16D, 16D, 32D));

    public static final VoxelShape TABLE_SMALL_SHAPE = VoxelShapeHelper.combine(
            box(1D, 0D, 1D, 3D, 14D, 3D),
            box(1D, 0D, 13D, 3D, 14D, 15D),
            box(13D, 0D, 13D, 15D, 14D, 15D),
            box(13D, 0D, 1D, 15D, 14D, 3D),
            box(0D, 14D, 0D, 16D, 16D, 16D));

    public static final VoxelShape TABLE_WIDE_SHAPE = VoxelShapeHelper.combine(
            box(12D, 0D, 2D, 14D, 14D, 4D),
            box(-14D, 0D, 2D, -12D, 14D, 4D),
            box(-14D, 0D, 12D, -12D, 14D, 14D),
            box(12D, 0D, 12D, 14D, 14D, 14D),
            box(-16D, 14D, 0D, 16D, 16D, 16D));

    public static final VoxelShape WALL_LIGHT_SHAPE = VoxelShapeHelper.combine(
            box(4.5D, 1D, 7.5D, 11.5D, 2D, 14.5D),
            box(4.5D, 8D, 7.5D, 11.5D, 9D, 14.5D),
            box(5D, 2D, 8D, 11D, 8D, 14D),
            box(6D, 9D, 9D, 10D, 10D, 13D),
            box(7.5D, 10D, 10.5D, 8.5D, 13D, 11.5D),
            box(7D, 13D, 9D, 9D, 15D, 15D),
            box(6D, 12D, 15D, 10D, 16D, 16D));

    public static final VoxelShape WARDROBE_BOTTOM_SHAPE = VoxelShapeHelper.combine(
            box(-15D, 0D, 1D, -13D, 30D, 3D),
            box(-15D, 0D, 13D, -13D, 30D, 15D),
            box(13D, 0D, 13D, 15D, 30D, 15D),
            box(13D, 0D, 1D, 15D, 30D, 3D),
            box(-16D, 30D, 0D, 16D, 32D, 16D),
            box(-16D, 20D, 0D, 16D, 22D, 16D),
            box(-16D, 2D, 0D, 16D, 4D, 16D),
            box(-13D, 4D, 2D, 13D, 30D, 14D));

    public static final VoxelShape WARDROBE_TOP_SHAPE = VoxelShapeHelper.combine(
            box(13D, 0D, 1D, 15D, 8D, 3D),
            box(-15D, 0D, 1D, -13D, 8D, 3D),
            box(-15D, 0D, 13D, -13D, 8D, 15D),
            box(13D, 0D, 13D, 15D, 8D, 15D),
            box(-16D, 8D, 0D, 16D, 10D, 16D),
            box(-13D, 0D, 2D, 13D, 8D, 14D));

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
}
