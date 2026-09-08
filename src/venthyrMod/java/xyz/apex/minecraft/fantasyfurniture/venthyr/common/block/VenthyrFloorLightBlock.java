package xyz.apex.minecraft.fantasyfurniture.venthyr.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.common.block.component.FaceAttachingComponent;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;

// A single floor light block, light level 14. The 32px model frame overflows into the block above;
// smoke and flame particles spawn at the four flame tips, one block above.
public final class VenthyrFloorLightBlock extends BaseBlockComponentHolder
{
    public VenthyrFloorLightBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected VenthyrFloorLightBlock createCodecInstance(Properties properties)
    {
        return new VenthyrFloorLightBlock(properties);
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        registrar.register(BlockComponentTypes.WATERLOGGED);
        registrar.register(FaceAttachingComponent.COMPONENT_TYPE, component -> component.withPlacementType(FaceAttachingComponent.PlacementType.FLOOR));
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return VenthyrShapes.FLOOR_LIGHT_SHAPE;
    }

    @Override
    public void animateTick(BlockState blockState, net.minecraft.world.level.Level level, BlockPos pos, net.minecraft.util.RandomSource random)
    {
        if(blockState.getValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.WATERLOGGED))
            return;

        // Smoke and flame at the four flame tips, one block above the placed block
        // (x + .3/.7, y + 1.9, z + .3/.7).
        var x = pos.getX();
        var y = pos.getY() + 1.9D;
        var z = pos.getZ();

        level.addParticle(net.minecraft.core.particles.ParticleTypes.SMOKE, x + .3D, y, z + .3D, 0D, 0D, 0D);
        level.addParticle(net.minecraft.core.particles.ParticleTypes.FLAME, x + .3D, y, z + .3D, 0D, 0D, 0D);
        level.addParticle(net.minecraft.core.particles.ParticleTypes.SMOKE, x + .7D, y, z + .3D, 0D, 0D, 0D);
        level.addParticle(net.minecraft.core.particles.ParticleTypes.FLAME, x + .7D, y, z + .3D, 0D, 0D, 0D);
        level.addParticle(net.minecraft.core.particles.ParticleTypes.SMOKE, x + .7D, y, z + .7D, 0D, 0D, 0D);
        level.addParticle(net.minecraft.core.particles.ParticleTypes.FLAME, x + .7D, y, z + .7D, 0D, 0D, 0D);
        level.addParticle(net.minecraft.core.particles.ParticleTypes.SMOKE, x + .3D, y, z + .7D, 0D, 0D, 0D);
        level.addParticle(net.minecraft.core.particles.ParticleTypes.FLAME, x + .3D, y, z + .7D, 0D, 0D, 0D);
    }
}