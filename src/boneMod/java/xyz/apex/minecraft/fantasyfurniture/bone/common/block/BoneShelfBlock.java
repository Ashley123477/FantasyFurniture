package xyz.apex.minecraft.fantasyfurniture.bone.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.HorizontalFacingBlockComponent;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.helper.VoxelShapeHelper;
import xyz.apex.minecraft.fantasyfurniture.common.block.component.ConnectionBlockComponent;

/**
 * Standalone storage shelf (no inventory), connecting left/right like the other
 * furniture sets' shelves.
 */
public final class BoneShelfBlock extends BaseBlockComponentHolder
{
    public static final VoxelShape SHAPE = VoxelShapeHelper.combine(
            box(0D, 2D, 0D, 16D, 4D, 16D),
            box(0D, 8D, 0D, 16D, 10D, 16D),
            box(0D, 14D, 0D, 16D, 16D, 16D),
            box(0D, 0D, 0D, 2D, 16D, 16D),
            box(14D, 0D, 0D, 16D, 16D, 16D)
    );

    public BoneShelfBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected BoneShelfBlock createCodecInstance(Properties properties)
    {
        return new BoneShelfBlock(properties);
    }


    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(BlockComponentTypes.WATERLOGGED);
        registrar.register(ConnectionBlockComponent.SHELF_COMPONENT_TYPE);
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        var facing = HorizontalFacingBlockComponent.getFacing(blockState);

        var shape = switch(blockState.getValue(getRequiredComponent(ConnectionBlockComponent.SHELF_COMPONENT_TYPE).getProperty())) {
            case LEFT -> VoxelShapeHelper.combine(
                    box(0D, 2D, 0D, 16D, 4D, 16D),
                    box(0D, 8D, 0D, 16D, 10D, 16D),
                    box(0D, 14D, 0D, 16D, 16D, 16D),
                    box(0D, 0D, 0D, 2D, 16D, 16D)
            );
            case RIGHT -> VoxelShapeHelper.combine(
                    box(0D, 2D, 0D, 16D, 4D, 16D),
                    box(0D, 8D, 0D, 16D, 10D, 16D),
                    box(0D, 14D, 0D, 16D, 16D, 16D),
                    box(14D, 0D, 0D, 16D, 16D, 16D)
            );
            case CENTER -> VoxelShapeHelper.combine(
                    box(0D, 2D, 0D, 16D, 4D, 16D),
                    box(0D, 8D, 0D, 16D, 10D, 16D),
                    box(0D, 14D, 0D, 16D, 16D, 16D)
            );
            default -> SHAPE;
        };

        return VoxelShapeHelper.rotateHorizontal(shape, facing);
    }
}