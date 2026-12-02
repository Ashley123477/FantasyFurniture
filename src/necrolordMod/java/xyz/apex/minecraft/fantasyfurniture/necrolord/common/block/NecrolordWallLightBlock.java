package xyz.apex.minecraft.fantasyfurniture.necrolord.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.common.block.component.FaceAttachingComponent;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.HorizontalFacingBlockComponent;
public final class NecrolordWallLightBlock extends BaseBlockComponentHolder
{
    public NecrolordWallLightBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected NecrolordWallLightBlock createCodecInstance(Properties properties)
    {
        return new NecrolordWallLightBlock(properties);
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
        return NecrolordShapes.shape(this, blockState, pos, NecrolordShapes.WALL_LIGHT_SHAPE);
    }

    @Override
    public void animateTick(BlockState blockState, net.minecraft.world.level.Level level, BlockPos pos, net.minecraft.util.RandomSource random)
    {
        if(blockState.getValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.WATERLOGGED))
            return;

        var facing = HorizontalFacingBlockComponent.getFacing(blockState).getOpposite();

        var x = pos.getX() + .5D + (.12D * facing.getStepX());
        var y = pos.getY() + .94D + .1D;
        var z = pos.getZ() + .5D + (.12D * facing.getStepZ());

        level.addParticle(net.minecraft.core.particles.ParticleTypes.SMOKE, x, y, z, 0D, 0D, 0D);
        level.addParticle(xyz.apex.minecraft.fantasyfurniture.common.FantasyFurniture.NECROLORD_FLAME.value(), x, y, z, 0D, 0D, 0D);
    }

}
