package xyz.apex.minecraft.fantasyfurniture.royal.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.common.block.SeatBlock;
import xyz.apex.minecraft.fantasyfurniture.common.block.component.SeatComponent;
import xyz.apex.minecraft.fantasyfurniture.common.block.SoftFurnitureBlock;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.DyeColorBlockComponent;

public final class RoyalFloorCushionBlock extends SoftFurnitureBlock implements SeatBlock
{
    public RoyalFloorCushionBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected RoyalFloorCushionBlock createCodecInstance(Properties properties)
    {
        return new RoyalFloorCushionBlock(properties);
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(BlockComponentTypes.WATERLOGGED);
        registrar.register(SeatComponent.COMPONENT_TYPE);
        registrar.register(DyeColorBlockComponent.COMPONENT_TYPE);
    }
    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return RoyalShapes.shape(this, blockState, pos, RoyalShapes.FLOOR_CUSHION_SHAPE);
    }

    @Override
    public float getSittingOffset(Entity entity, EntityDimensions dimensions, float scale, float defaultOffset)
    {
        // The floor cushion's top is 3/16, six pixels below the raised cushion's 9/16.
        return defaultOffset - 6F / 16F;
    }

    
    @Override
    public net.minecraft.world.item.ItemStack getCloneItemStack(net.minecraft.world.level.LevelReader level, BlockPos pos, BlockState blockState)
    {
        var stack = super.getCloneItemStack(level, pos, blockState);
        return DyeColorBlockComponent.applyToItem(blockState, stack);
    }

}
