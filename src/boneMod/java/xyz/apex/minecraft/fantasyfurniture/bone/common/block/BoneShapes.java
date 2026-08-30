package xyz.apex.minecraft.fantasyfurniture.bone.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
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

/**
 * Shared collision shape logic for the Bone furniture blocks.
 *
 * <p>Bone blocks use the opt-in model frame multiblock convention (see
 * {@code MultiBlockType#isModelFrame()}): the canonical geometry is the model
 * geometry as drawn, i.e. the {@code FACING = NORTH} (unrotated) rendering, so
 * the shape is rotated with the same table as
 * {@link VoxelShapeHelper#rotateHorizontal(net.minecraft.world.phys.shapes.VoxelShape,
 * net.minecraft.core.Direction)}. For multiblock members the full (root-anchored)
 * shape is translated by the offset between the pattern root and the member block,
 * which is resolved through {@link MultiBlockComponent#rootPosition} so pattern
 * frame and model frame multiblocks both behave correctly.
 */
@ApiStatus.Internal
public interface BoneShapes
{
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
     * Convenience overload for blocks without a horizontal facing property.
     */
    static VoxelShape shape(BlockComponentHolder holder, BlockState blockState, BlockPos pos, VoxelShape fullShape, Direction facing)
    {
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