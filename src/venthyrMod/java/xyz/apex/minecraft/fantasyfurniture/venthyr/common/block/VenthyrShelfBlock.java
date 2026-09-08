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
import xyz.apex.minecraft.fantasyfurniture.common.block.component.ConnectionBlockComponent;
public final class VenthyrShelfBlock extends BaseBlockComponentHolder
{
    public VenthyrShelfBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected VenthyrShelfBlock createCodecInstance(Properties properties)
    {
        return new VenthyrShelfBlock(properties);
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
        var shape = switch(blockState.getValue(getRequiredComponent(ConnectionBlockComponent.SHELF_COMPONENT_TYPE).getProperty()))
        {
            case LEFT -> VenthyrShapes.SHELF_LEFT_SHAPE;
            case RIGHT -> VenthyrShapes.SHELF_RIGHT_SHAPE;
            case CENTER -> VenthyrShapes.SHELF_CENTER_SHAPE;
            default -> VenthyrShapes.SHELF_LEFT_SHAPE;
        };

        return VenthyrShapes.shape(this, blockState, pos, shape);
    }

}
