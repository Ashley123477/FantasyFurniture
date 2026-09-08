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
import xyz.apex.minecraft.fantasyfurniture.common.block.component.SeatComponent;
import xyz.apex.minecraft.fantasyfurniture.common.block.SeatBlock;
import xyz.apex.minecraft.fantasyfurniture.common.block.component.ConnectionBlockComponent;
public final class NecrolordSofaBlock extends BaseBlockComponentHolder implements SeatBlock
{
    public NecrolordSofaBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected NecrolordSofaBlock createCodecInstance(Properties properties)
    {
        return new NecrolordSofaBlock(properties);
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
            case LEFT -> NecrolordShapes.SOFA_LEFT_SHAPE;
            case RIGHT -> NecrolordShapes.SOFA_RIGHT_SHAPE;
            case INNER_LEFT, INNER_RIGHT, OUTER_LEFT, OUTER_RIGHT -> NecrolordShapes.SOFA_CORNER_SHAPE;
            case CENTER -> NecrolordShapes.SOFA_CENTER_SHAPE;
            default -> NecrolordShapes.SOFA_SINGLE_SHAPE;
        };

        return NecrolordShapes.shape(this, blockState, pos, shape);
    }

}
