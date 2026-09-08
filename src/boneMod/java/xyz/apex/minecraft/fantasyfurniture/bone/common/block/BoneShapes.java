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

// Model frame (FACING NORTH) shapes anchored at the block or multiblock root.
@ApiStatus.Internal
public interface BoneShapes
{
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