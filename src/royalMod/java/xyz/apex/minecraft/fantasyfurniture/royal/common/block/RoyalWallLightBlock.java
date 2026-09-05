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
import xyz.apex.minecraft.fantasyfurniture.common.block.component.FaceAttachingComponent;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.HorizontalFacingBlockComponent;
/**
 * Royal wall light: attached to a wall face, emitting light level 14. Like the legacy royal wall light it spawns smoke and flame particles above the fixture.
 */
public final class RoyalWallLightBlock extends BaseBlockComponentHolder
{
    public RoyalWallLightBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected RoyalWallLightBlock createCodecInstance(Properties properties)
    {
        return new RoyalWallLightBlock(properties);
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
                registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(BlockComponentTypes.WATERLOGGED);
        registrar.register(FaceAttachingComponent.COMPONENT_TYPE, component -> component.withPlacementType(FaceAttachingComponent.PlacementType.WALL));
    }
        @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return RoyalShapes.shape(this, blockState, pos, RoyalShapes.WALL_LIGHT_SHAPE);
    }

    
    @Override
    public void animateTick(BlockState blockState, net.minecraft.world.level.Level level, BlockPos pos, net.minecraft.util.RandomSource random)
    {
        if(blockState.getValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.WATERLOGGED))
            return;

        // Legacy royal wall light: .25 above the block center, .3 forward from the wall
        // (opposite of the facing), with a .15 side offset on either candle.
        var x = pos.getX() + .5D;
        var y = pos.getY() + .75D;
        var z = pos.getZ() + .5D;

        var facing = HorizontalFacingBlockComponent.getFacing(blockState).getOpposite();
        var face = facing.getClockWise();

        var xOffset = .15D * face.getStepX();
        var zOffset = .15D * face.getStepZ();

        x += .3D * facing.getStepX();
        z += .3D * facing.getStepZ();

        level.addParticle(net.minecraft.core.particles.ParticleTypes.SMOKE, x + xOffset, y, z + zOffset, 0D, 0D, 0D);
        level.addParticle(net.minecraft.core.particles.ParticleTypes.FLAME, x + xOffset, y, z + zOffset, 0D, 0D, 0D);
        level.addParticle(net.minecraft.core.particles.ParticleTypes.SMOKE, x - xOffset, y, z - zOffset, 0D, 0D, 0D);
        level.addParticle(net.minecraft.core.particles.ParticleTypes.FLAME, x - xOffset, y, z - zOffset, 0D, 0D, 0D);
    }

}
