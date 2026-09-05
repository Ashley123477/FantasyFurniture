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

/**
 * Royal chandelier: a single block ceiling fixture emitting light level 14. Like the legacy royal chandelier, it spawns smoke and flame particles at its four corners.
 */
public final class RoyalChandelierLightBlock extends BaseBlockComponentHolder
{
    public RoyalChandelierLightBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected RoyalChandelierLightBlock createCodecInstance(Properties properties)
    {
        return new RoyalChandelierLightBlock(properties);
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
                registrar.register(BlockComponentTypes.WATERLOGGED);
    }
        @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return RoyalShapes.shape(this, blockState, pos, RoyalShapes.CHANDELIER_SHAPE);
    }

    
    @Override
    public void animateTick(BlockState blockState, net.minecraft.world.level.Level level, BlockPos pos, net.minecraft.util.RandomSource random)
    {
        if(blockState.getValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.WATERLOGGED))
            return;

        var x = pos.getX() + .5D;
        var y = pos.getY() + .875D;
        var z = pos.getZ() + .5D;

        for(var dx : new double[] { .275D, .275D, -.275D, -.275D })
        for(var dz : new double[] { .275D, -.275D, .275D, -.275D })
        {
            level.addParticle(net.minecraft.core.particles.ParticleTypes.SMOKE, x + dx, y, z + dz, 0D, 0D, 0D);
            level.addParticle(net.minecraft.core.particles.ParticleTypes.FLAME, x + dx, y, z + dz, 0D, 0D, 0D);
        }
    }

}
