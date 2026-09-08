package xyz.apex.minecraft.fantasyfurniture.necrolord.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.necrolord.common.NecrolordFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.common.block.component.ConnectionBlockComponent;
public final class NecrolordCounterBlock extends NecrolordMediumContainerBlock
{
    public NecrolordCounterBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected NecrolordCounterBlock createCodecInstance(Properties properties)
    {
        return new NecrolordCounterBlock(properties);
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
                super.registerComponents(registrar);
        registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(BlockComponentTypes.WATERLOGGED);
        registrar.register(ConnectionBlockComponent.COUNTER_COMPONENT_TYPE);

    }
        @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        var shape = switch(blockState.getValue(getRequiredComponent(ConnectionBlockComponent.COUNTER_COMPONENT_TYPE).getProperty()))
        {
            case INNER_LEFT, INNER_RIGHT, OUTER_LEFT, OUTER_RIGHT -> NecrolordShapes.COUNTER_CORNER_SHAPE;
            default -> NecrolordShapes.COUNTER_SINGLE_SHAPE;
        };

        return NecrolordShapes.shape(this, blockState, pos, shape);
    }

}
