package xyz.apex.minecraft.fantasyfurniture.dunmer.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.common.block.SeatBlock;
import xyz.apex.minecraft.fantasyfurniture.common.block.component.SeatComponent;

/**
 * Dunmer chair. The legacy set used the {@code OriginOnly} chair variant: the seat
 * sits at the block's own origin, which for this single-block chair is simply the
 * block position (the default seat position).
 */
public final class DunmerChairBlock extends BaseBlockComponentHolder implements SeatBlock
{
    public DunmerChairBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected DunmerChairBlock createCodecInstance(Properties properties)
    {
        return new DunmerChairBlock(properties);
    }


    @Override
    public float getSittingOffset(Entity entity, EntityDimensions dimensions, float f, float defaultOffset)
    {
        return defaultOffset + (entity instanceof LivingEntity living && living.isBaby() ? .15F : .05F);
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(BlockComponentTypes.WATERLOGGED);
        registrar.register(SeatComponent.COMPONENT_TYPE);
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return DunmerShapes.shape(this, blockState, pos, DunmerShapes.CHAIR_SHAPE);
    }
}