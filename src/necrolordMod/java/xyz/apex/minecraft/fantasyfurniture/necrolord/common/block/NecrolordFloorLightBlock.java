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
import xyz.apex.minecraft.fantasyfurniture.internal.lib.multiblock.MultiBlockComponent;
import xyz.apex.minecraft.fantasyfurniture.necrolord.common.NecrolordFurnitureSet;
// Two blocks tall (root at the bottom block, model frame), horizontal facing. The top block
// spawns smoke and flame particles above the lamp.
public final class NecrolordFloorLightBlock extends BaseBlockComponentHolder
{
    public NecrolordFloorLightBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected NecrolordFloorLightBlock createCodecInstance(Properties properties)
    {
        return new NecrolordFloorLightBlock(properties);
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        registrar.register(BlockComponentTypes.MULTI_BLOCK, component -> component.setMultiBlockType(NecrolordFurnitureSet.MB_2TALL));
        registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(BlockComponentTypes.WATERLOGGED);
        registrar.register(FaceAttachingComponent.COMPONENT_TYPE, component -> component.withPlacementType(FaceAttachingComponent.PlacementType.FLOOR));
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return NecrolordShapes.shape(this, blockState, pos, NecrolordShapes.FLOOR_LIGHT_SHAPE);
    }

    @Override
    public void animateTick(BlockState blockState, net.minecraft.world.level.Level level, BlockPos pos, net.minecraft.util.RandomSource random)
    {
        if(blockState.getValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.WATERLOGGED))
            return;

        if(MultiBlockComponent.getIndex(NecrolordFurnitureSet.MB_2TALL, blockState) != 0)
            return;

        // Particles come from the top part (block above this root); the two side
        // particles sit at +.3 of the facing, y - .05.
        var x = pos.getX() + .5D;
        var y = (pos.getY() + 1D) + .5D + .45D + .05D;
        var z = pos.getZ() + .5D;

        var facing = HorizontalFacingBlockComponent.getFacing(blockState).getClockWise();
        var stepX = facing.getStepX();
        var stepZ = facing.getStepZ();

        level.addParticle(net.minecraft.core.particles.ParticleTypes.SMOKE, x, y, z, 0D, 0D, 0D);
        level.addParticle(xyz.apex.minecraft.fantasyfurniture.common.FantasyFurniture.NECROLORD_FLAME.value(), x, y, z, 0D, 0D, 0D);
        level.addParticle(net.minecraft.core.particles.ParticleTypes.SMOKE, x + stepX * .3D, y - .05D, z + stepZ * .3D, 0D, 0D, 0D);
        level.addParticle(xyz.apex.minecraft.fantasyfurniture.common.FantasyFurniture.NECROLORD_FLAME.value(), x + stepX * .3D, y - .05D, z + stepZ * .3D, 0D, 0D, 0D);
        level.addParticle(net.minecraft.core.particles.ParticleTypes.SMOKE, x - stepX * .3D, y - .05D, z - stepZ * .3D, 0D, 0D, 0D);
        level.addParticle(xyz.apex.minecraft.fantasyfurniture.common.FantasyFurniture.NECROLORD_FLAME.value(), x - stepX * .3D, y - .05D, z - stepZ * .3D, 0D, 0D, 0D);
    }

}
