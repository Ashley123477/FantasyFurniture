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
import xyz.apex.minecraft.fantasyfurniture.common.block.SeatBlock;
import xyz.apex.minecraft.fantasyfurniture.common.block.component.ConnectionBlockComponent;
import xyz.apex.minecraft.fantasyfurniture.common.block.component.SeatComponent;

public final class BoneSofaBlock extends BaseBlockComponentHolder implements SeatBlock
{
    public static final VoxelShape SHAPE = VoxelShapeHelper.combine(
            box(0D, 4D, 1.5D, 16D, 6D, 14.5D),
            box(14D, 3.5D, 12D, 16D, 15.5D, 15D),
            box(0D, 3.5D, 1D, 2D, 15.5D, 15D),
            box(14D, 3.5D, 2D, 16D, 11.5D, 12D),
            box(0D, 3.5D, 2D, 2D, 11.5D, 12D),
            box(0D, 6D, 12.5D, 16D, 15D, 14.5D),
            box(14D, 2D, 1.5D, 16D, 4D, 3.5D),
            box(14D, 2D, 12.5D, 16D, 4D, 14.5D),
            box(0D, 2D, 1.5D, 2D, 4D, 3.5D),
            box(0D, 2D, 12.5D, 2D, 4D, 14.5D),
            box(11.5D, 0D, 1D, 14.5D, 2D, 4D),
            box(11.5D, 0D, 12D, 14.5D, 2D, 15D),
            box(1.5D, 0D, 1D, 4.5D, 2D, 4D),
            box(1.5D, 0D, 12D, 4.5D, 2D, 15D)
    );

    public BoneSofaBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected BoneSofaBlock createCodecInstance(Properties properties)
    {
        return new BoneSofaBlock(properties);
    }


    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(BlockComponentTypes.WATERLOGGED);
        registrar.register(ConnectionBlockComponent.SOFA_COMPONENT_TYPE);
        registrar.register(SeatComponent.COMPONENT_TYPE);
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        var facing = HorizontalFacingBlockComponent.getFacing(blockState);

        var shape = switch(blockState.getValue(getRequiredComponent(ConnectionBlockComponent.SOFA_COMPONENT_TYPE).getProperty())) {
            case LEFT -> VoxelShapeHelper.combine(
                    box(0D, 4D, 1.5D, 14D, 6D, 14.5D),
                    box(0D, 6D, 12.5D, 14D, 15D, 14.5D),
                    box(14D, 3.5D, 12D, 16D, 15.5D, 15D),
                    box(14D, 3.5D, 2D, 16D, 11.5D, 12D),
                    box(14D, 3.5D, 1D, 16D, 6.5D, 2D),
                    box(12D, 2D, 1.5D, 14D, 4D, 3.5D),
                    box(12D, 2D, 12.5D, 14D, 4D, 14.5D),
                    box(12D, 3D, 3.5D, 14D, 4D, 12.5D),
                    box(11.5D, 0D, 1D, 14.5D, 2D, 4D),
                    box(11.5D, 0D, 12D, 14.5D, 2D, 15D)
            );
            case RIGHT -> VoxelShapeHelper.combine(
                    box(2D, 4D, 1.5D, 16D, 6D, 14.5D),
                    box(0D, 6D, 12.5D, 2D, 15D, 14.5D),
                    box(0D, 3.5D, 12D, 2D, 15.5D, 15D),
                    box(0D, 3.5D, 2D, 2D, 11.5D, 12D),
                    box(0D, 3.5D, 1D, 2D, 6.5D, 2D),
                    box(2D, 2D, 1.5D, 4D, 4D, 3.5D),
                    box(2D, 2D, 12.5D, 4D, 4D, 14.5D),
                    box(2D, 3D, 3.5D, 4D, 4D, 12.5D),
                    box(1.5D, 0D, 1D, 4.5D, 2D, 4D),
                    box(1.5D, 0D, 12D, 4.5D, 2D, 15D)
            );
            case INNER_LEFT, INNER_RIGHT, OUTER_LEFT, OUTER_RIGHT -> VoxelShapeHelper.combine(
                    box(0D, 4D, 1.5D, 1.5D, 6D, 14.5D),
                    box(1.5D, 4D, 0D, 14.5D, 6D, 14.5D),
                    box(12.5D, 6D, 0D, 14.5D, 15D, 14.5D),
                    box(12D, 4D, 12D, 15D, 15.5D, 15D),
                    box(0D, 6D, 12.5D, 12D, 15D, 14.5D)
            );
            case CENTER -> VoxelShapeHelper.combine(
                    box(0D, 4D, 1.5D, 16D, 6D, 14.5D),
                    box(0D, 6D, 12.5D, 16D, 15D, 14.5D)
            );
            default -> SHAPE;
        };

        return VoxelShapeHelper.rotateHorizontal(shape, facing);
    }
}