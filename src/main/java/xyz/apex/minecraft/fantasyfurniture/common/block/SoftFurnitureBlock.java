package xyz.apex.minecraft.fantasyfurniture.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;

/** Restores the legacy cushions' and sofas' soft landing behavior. */
public abstract class SoftFurnitureBlock extends BaseBlockComponentHolder
{
    protected SoftFurnitureBlock(Properties properties) { super(properties); }

    @Override
    public void fallOn(Level level, BlockState state, BlockPos pos, Entity entity, float distance)
    {
        super.fallOn(level, state, pos, entity, distance * .5F);
    }

    @Override
    public void updateEntityAfterFallOn(BlockGetter level, Entity entity)
    {
        if(entity.isSuppressingBounce())
            super.updateEntityAfterFallOn(level, entity);
        else
        {
            var motion = entity.getDeltaMovement();
            if(motion.y < 0D)
                entity.setDeltaMovement(motion.x, -motion.y * (double).66F
                        * (entity instanceof LivingEntity ? 1D : .8D), motion.z);
        }
    }
}
