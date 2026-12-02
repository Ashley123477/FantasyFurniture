package xyz.apex.minecraft.fantasyfurniture.necrolord.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.HorizontalFacingBlockComponent;
public final class NecrolordCandelabraBlock extends BaseBlockComponentHolder
{
    public NecrolordCandelabraBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected NecrolordCandelabraBlock createCodecInstance(Properties properties)
    {
        return new NecrolordCandelabraBlock(properties);
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(BlockComponentTypes.WATERLOGGED);
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return NecrolordShapes.shape(this, blockState, pos, NecrolordShapes.CANDELABRA_SHAPE);
    }

    @Override
    public void animateTick(BlockState blockState, net.minecraft.world.level.Level level, BlockPos pos, net.minecraft.util.RandomSource random)
    {
        if(blockState.getValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.WATERLOGGED))
            return;

        var x = pos.getX() + .5D;
        var y = pos.getY() + 1.1D;
        var z = pos.getZ() + .5D;

        var facing = HorizontalFacingBlockComponent.getFacing(blockState).getClockWise();
        var stepX = facing.getStepX();
        var stepZ = facing.getStepZ();

        level.addParticle(net.minecraft.core.particles.ParticleTypes.SMOKE, x, y, z, 0D, 0D, 0D);
        level.addParticle(xyz.apex.minecraft.fantasyfurniture.common.FantasyFurniture.SMALL_NECROLORD_FLAME.value(), x, y, z, 0D, 0D, 0D);
        level.addParticle(net.minecraft.core.particles.ParticleTypes.SMOKE, x + stepX * .3D, y - .05D, z + stepZ * .3D, 0D, 0D, 0D);
        level.addParticle(xyz.apex.minecraft.fantasyfurniture.common.FantasyFurniture.SMALL_NECROLORD_FLAME.value(), x + stepX * .3D, y - .05D, z + stepZ * .3D, 0D, 0D, 0D);
        level.addParticle(net.minecraft.core.particles.ParticleTypes.SMOKE, x - stepX * .3D, y - .05D, z - stepZ * .3D, 0D, 0D, 0D);
        level.addParticle(xyz.apex.minecraft.fantasyfurniture.common.FantasyFurniture.SMALL_NECROLORD_FLAME.value(), x - stepX * .3D, y - .05D, z - stepZ * .3D, 0D, 0D, 0D);
    }

}
