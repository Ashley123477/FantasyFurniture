package xyz.apex.minecraft.fantasyfurniture.dunmer.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;

/**
 * Dunmer chandelier. The legacy set spawned four smoke + flame particles at the
 * (±.275, .875, ±.275) corners around the block centre, at y + .875, whenever the
 * chandelier was not waterlogged.
 */
public final class DunmerChandelierLightBlock extends BaseBlockComponentHolder
{
    public DunmerChandelierLightBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected DunmerChandelierLightBlock createCodecInstance(Properties properties)
    {
        return new DunmerChandelierLightBlock(properties);
    }


    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        registrar.register(BlockComponentTypes.WATERLOGGED);
    }

    @Override
    public void animateTick(BlockState blockState, Level level, BlockPos pos, RandomSource random)
    {
        if(blockState.getValue(BlockStateProperties.WATERLOGGED))
            return;

        var x = pos.getX() + .5D;
        var y = pos.getY() + .875D;
        var z = pos.getZ() + .5D;

        ParticleOptions flame = ParticleTypes.FLAME;

        addLightParticle(level, x + .275D, y, z + .275D, flame);
        addLightParticle(level, x + .275D, y, z - .275D, flame);
        addLightParticle(level, x - .275D, y, z + .275D, flame);
        addLightParticle(level, x - .275D, y, z - .275D, flame);
    }

    private static void addLightParticle(
            Level level,
            double x,
            double y,
            double z,
            ParticleOptions flame)
    {
        level.addParticle(ParticleTypes.SMOKE, x, y, z, 0D, 0D, 0D);
        level.addParticle(flame, x, y, z, 0D, 0D, 0D);
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return DunmerShapes.CHANDELIER_SHAPE;
    }
}