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

public final class VenthyrChandelierLightBlock extends BaseBlockComponentHolder
{
    public VenthyrChandelierLightBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected VenthyrChandelierLightBlock createCodecInstance(Properties properties)
    {
        return new VenthyrChandelierLightBlock(properties);
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
                registrar.register(BlockComponentTypes.WATERLOGGED);
    }
        @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return VenthyrShapes.shape(this, blockState, pos, VenthyrShapes.CHANDELIER_SHAPE);
    }


    @Override
    public void animateTick(BlockState blockState, net.minecraft.world.level.Level level, BlockPos pos, net.minecraft.util.RandomSource random)
    {
        if(blockState.getValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.WATERLOGGED))
            return;

        // Particle spawn points at the model's candle wick tips: lower ring of four at y + .4375 over the
        // 0.190181/0.809819 diagonal corners, upper ring of four at y + .75 (wick top plus flame) over the
        // 0.31183/0.68817 corners, so the flames sit on top of the wicks instead of overlapping them.
        var x = pos.getX();
        var y = pos.getY();
        var z = pos.getZ();

        level.addParticle(net.minecraft.core.particles.ParticleTypes.SMOKE, x + .190181D, y + .4375D, z + .190181D, 0D, 0D, 0D);
        level.addParticle(net.minecraft.core.particles.ParticleTypes.FLAME, x + .190181D, y + .4375D, z + .190181D, 0D, 0D, 0D);
        level.addParticle(net.minecraft.core.particles.ParticleTypes.SMOKE, x + .809819D, y + .4375D, z + .190181D, 0D, 0D, 0D);
        level.addParticle(net.minecraft.core.particles.ParticleTypes.FLAME, x + .809819D, y + .4375D, z + .190181D, 0D, 0D, 0D);
        level.addParticle(net.minecraft.core.particles.ParticleTypes.SMOKE, x + .809819D, y + .4375D, z + .809819D, 0D, 0D, 0D);
        level.addParticle(net.minecraft.core.particles.ParticleTypes.FLAME, x + .809819D, y + .4375D, z + .809819D, 0D, 0D, 0D);
        level.addParticle(net.minecraft.core.particles.ParticleTypes.SMOKE, x + .190181D, y + .4375D, z + .809819D, 0D, 0D, 0D);
        level.addParticle(net.minecraft.core.particles.ParticleTypes.FLAME, x + .190181D, y + .4375D, z + .809819D, 0D, 0D, 0D);
        level.addParticle(net.minecraft.core.particles.ParticleTypes.SMOKE, x + .31183D, y + .75D, z + .31183D, 0D, 0D, 0D);
        level.addParticle(net.minecraft.core.particles.ParticleTypes.FLAME, x + .31183D, y + .75D, z + .31183D, 0D, 0D, 0D);
        level.addParticle(net.minecraft.core.particles.ParticleTypes.SMOKE, x + .68817D, y + .75D, z + .31183D, 0D, 0D, 0D);
        level.addParticle(net.minecraft.core.particles.ParticleTypes.FLAME, x + .68817D, y + .75D, z + .31183D, 0D, 0D, 0D);
        level.addParticle(net.minecraft.core.particles.ParticleTypes.SMOKE, x + .68817D, y + .75D, z + .68817D, 0D, 0D, 0D);
        level.addParticle(net.minecraft.core.particles.ParticleTypes.FLAME, x + .68817D, y + .75D, z + .68817D, 0D, 0D, 0D);
        level.addParticle(net.minecraft.core.particles.ParticleTypes.SMOKE, x + .31183D, y + .75D, z + .68817D, 0D, 0D, 0D);
        level.addParticle(net.minecraft.core.particles.ParticleTypes.FLAME, x + .31183D, y + .75D, z + .68817D, 0D, 0D, 0D);
    }

}
