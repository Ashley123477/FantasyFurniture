package xyz.apex.minecraft.fantasyfurniture.dunmer.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.common.block.SeatBlock;
import xyz.apex.minecraft.fantasyfurniture.common.block.component.ConnectionBlockComponent;
import xyz.apex.minecraft.fantasyfurniture.common.block.component.SeatComponent;
import xyz.apex.minecraft.fantasyfurniture.common.block.property.ConnectionType;

public final class DunmerSofaBlock extends BaseBlockComponentHolder implements SeatBlock
{
    public DunmerSofaBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected DunmerSofaBlock createCodecInstance(Properties properties)
    {
        return new DunmerSofaBlock(properties);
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
        var shape = switch(blockState.getValue(getRequiredComponent(ConnectionBlockComponent.SOFA_COMPONENT_TYPE).getProperty())) {
            case LEFT -> DunmerShapes.SOFA_LEFT_SHAPE;
            case RIGHT -> DunmerShapes.SOFA_RIGHT_SHAPE;
            case CENTER -> DunmerShapes.SOFA_CENTER_SHAPE;
            case INNER_LEFT, INNER_RIGHT -> DunmerShapes.SOFA_CORNER_SHAPE;
            default -> DunmerShapes.SOFA_SINGLE_SHAPE;
        };

        return DunmerShapes.shape(this, blockState, pos, shape);
    }
}