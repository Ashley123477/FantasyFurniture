package xyz.apex.minecraft.fantasyfurniture.venthyr.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.venthyr.common.VenthyrFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.common.block.component.SeatComponent;
import xyz.apex.minecraft.fantasyfurniture.common.block.SeatBlock;
import xyz.apex.minecraft.fantasyfurniture.common.block.component.ConnectionBlockComponent;
public final class VenthyrSofaBlock extends BaseBlockComponentHolder implements SeatBlock
{
    public VenthyrSofaBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected VenthyrSofaBlock createCodecInstance(Properties properties)
    {
        return new VenthyrSofaBlock(properties);
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
                registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(BlockComponentTypes.WATERLOGGED);
        registrar.register(SeatComponent.COMPONENT_TYPE);
        registrar.register(ConnectionBlockComponent.SOFA_COMPONENT_TYPE);

    }
        @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        var shape = switch(blockState.getValue(getRequiredComponent(ConnectionBlockComponent.SOFA_COMPONENT_TYPE).getProperty()))
        {
            case LEFT -> VenthyrShapes.SOFA_LEFT_SHAPE;
            case RIGHT -> VenthyrShapes.SOFA_RIGHT_SHAPE;
            case INNER_LEFT, INNER_RIGHT, OUTER_LEFT, OUTER_RIGHT -> VenthyrShapes.SOFA_CORNER_SHAPE;
            case CENTER -> VenthyrShapes.SOFA_CENTER_SHAPE;
            default -> VenthyrShapes.SOFA_SINGLE_SHAPE;
        };

        return VenthyrShapes.shape(this, blockState, pos, shape);
    }

}
