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
import xyz.apex.minecraft.fantasyfurniture.internal.lib.multiblock.MultiBlockComponent;
/**
 * Royal floor light: two blocks tall (root at the top block, model frame) with a horizontal facing. Like the legacy royal floor light, the top part block spawns smoke and flame particles above the lamp.
 */
public final class RoyalFloorLightBlock extends BaseBlockComponentHolder
{
    public RoyalFloorLightBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected RoyalFloorLightBlock createCodecInstance(Properties properties)
    {
        return new RoyalFloorLightBlock(properties);
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
                registrar.register(BlockComponentTypes.MULTI_BLOCK, component -> component.setMultiBlockType(RoyalFurnitureSet.MB_2TALL));
        registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(BlockComponentTypes.WATERLOGGED);
        registrar.register(FaceAttachingComponent.COMPONENT_TYPE, component -> component.withPlacementType(FaceAttachingComponent.PlacementType.FLOOR));
    }
        @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return RoyalShapes.shape(this, blockState, pos, RoyalShapes.FLOOR_LIGHT_SHAPE);
    }

    
    @Override
    public void animateTick(BlockState blockState, net.minecraft.world.level.Level level, BlockPos pos, net.minecraft.util.RandomSource random)
    {
        if(blockState.getValue(net.minecraft.world.level.block.state.properties.BlockStateProperties.WATERLOGGED))
            return;

        if(MultiBlockComponent.getIndex(RoyalFurnitureSet.MB_2TALL, blockState) != 0)
            return;

        // Legacy royal floor light (with facing): from the top part, smoke and flame at
        // (x + .5, y + 1.025, z + .5) plus the two side particles at
        // (x +- .25 clockwise of the facing, y + .975, z +- .25 clockwise of the facing).
        // The pattern root is the BOTTOM cell (index 0), while the model's flame sits near
        // the top of the TOP cell (model y ~30/16 from the root), so the legacy offsets are
        // applied one block above the root block.
        var x = pos.getX() + .5D;
        var y = pos.getY() + 2.025D;
        var z = pos.getZ() + .5D;

        var facing = HorizontalFacingBlockComponent.getFacing(blockState).getClockWise();
        var stepX = facing.getStepX();
        var stepZ = facing.getStepZ();

        level.addParticle(net.minecraft.core.particles.ParticleTypes.SMOKE, x, y, z, 0D, 0D, 0D);
        level.addParticle(net.minecraft.core.particles.ParticleTypes.FLAME, x, y, z, 0D, 0D, 0D);
        level.addParticle(net.minecraft.core.particles.ParticleTypes.SMOKE, x + stepX * .25D, y - .05D, z + stepZ * .25D, 0D, 0D, 0D);
        level.addParticle(net.minecraft.core.particles.ParticleTypes.FLAME, x + stepX * .25D, y - .05D, z + stepZ * .25D, 0D, 0D, 0D);
        level.addParticle(net.minecraft.core.particles.ParticleTypes.SMOKE, x - stepX * .25D, y - .05D, z - stepZ * .25D, 0D, 0D, 0D);
        level.addParticle(net.minecraft.core.particles.ParticleTypes.FLAME, x - stepX * .25D, y - .05D, z - stepZ * .25D, 0D, 0D, 0D);
    }

}
