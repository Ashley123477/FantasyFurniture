package xyz.apex.minecraft.fantasyfurniture.royal.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.royal.common.RoyalFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.DyeColorBlockComponent;
import xyz.apex.minecraft.fantasyfurniture.common.block.component.SeatComponent;
import xyz.apex.minecraft.fantasyfurniture.common.block.SeatBlock;
import xyz.apex.minecraft.fantasyfurniture.common.block.component.ConnectionBlockComponent;
/**
 * Royal sofa: connects into sofa runs; seats entities. Dyeable.
 */
public final class RoyalSofaBlock extends BaseBlockComponentHolder implements SeatBlock
{
    public RoyalSofaBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected RoyalSofaBlock createCodecInstance(Properties properties)
    {
        return new RoyalSofaBlock(properties);
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
                registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(BlockComponentTypes.WATERLOGGED);
        registrar.register(SeatComponent.COMPONENT_TYPE);
        registrar.register(DyeColorBlockComponent.COMPONENT_TYPE);
        registrar.register(ConnectionBlockComponent.SOFA_COMPONENT_TYPE);

    }
        @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        var shape = switch(blockState.getValue(getRequiredComponent(ConnectionBlockComponent.SOFA_COMPONENT_TYPE).getProperty()))
        {
            case LEFT -> RoyalShapes.SOFA_LEFT_SHAPE;
            case RIGHT -> RoyalShapes.SOFA_RIGHT_SHAPE;
            case INNER_LEFT, INNER_RIGHT, OUTER_LEFT, OUTER_RIGHT -> RoyalShapes.SOFA_CORNER_SHAPE;
            case CENTER -> RoyalShapes.SOFA_CENTER_SHAPE;
            default -> RoyalShapes.SOFA_SINGLE_SHAPE;
        };

        return RoyalShapes.shape(this, blockState, pos, shape);
    }
    
    @Override
    public net.minecraft.world.item.ItemStack getCloneItemStack(net.minecraft.world.level.LevelReader level, BlockPos pos, BlockState blockState)
    {
        var stack = super.getCloneItemStack(level, pos, blockState);
        return DyeColorBlockComponent.applyToItem(blockState, stack);
    }

}
