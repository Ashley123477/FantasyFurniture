package xyz.apex.minecraft.fantasyfurniture.dunmer.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.dunmer.common.DunmerFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.multiblock.MultiBlockComponent;
import xyz.apex.minecraft.fantasyfurniture.common.block.component.FaceAttachingComponent;

/**
 * Dunmer floor light: two blocks tall (root at the bottom), matching the legacy
 * floor light footprint. The legacy set spawned its smoke/flame particle from the
 * top part block at (x + .5, y + 1.0, z + .5) of that part — i.e. 2.0 above the
 * root block; the ported particle keeps that exact world-space position, spawned
 * from the root part.
 */
public final class DunmerFloorLightBlock extends BaseBlockComponentHolder
{
    public DunmerFloorLightBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected DunmerFloorLightBlock createCodecInstance(Properties properties)
    {
        return new DunmerFloorLightBlock(properties);
    }


    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        registrar.register(BlockComponentTypes.MULTI_BLOCK, component -> component.setMultiBlockType(DunmerFurnitureSet.MB_2TALL));
        registrar.register(BlockComponentTypes.WATERLOGGED);
        registrar.register(FaceAttachingComponent.COMPONENT_TYPE, component -> component.withPlacementType(FaceAttachingComponent.PlacementType.FLOOR));
    }

    @Override
    public void animateTick(BlockState blockState, Level level, BlockPos pos, RandomSource random)
    {
        if(blockState.getValue(BlockStateProperties.WATERLOGGED))
            return;

        var multiBlockType = getRequiredComponent(BlockComponentTypes.MULTI_BLOCK).getMultiBlockType();

        if(MultiBlockComponent.getIndex(multiBlockType, blockState) != 0)
            return;

        // Legacy: single smoke + flame particle at the top part's (x + .5, y + 1.0, z + .5),
        // which is 2.0 above the root block.
        var x = pos.getX() + .5D;
        var y = pos.getY() + 2.0D;
        var z = pos.getZ() + .5D;

        level.addParticle(ParticleTypes.SMOKE, x, y, z, 0D, 0D, 0D);
        level.addParticle(ParticleTypes.FLAME, x, y, z, 0D, 0D, 0D);
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return DunmerShapes.shape(this, blockState, pos, DunmerShapes.FLOOR_LIGHT_SHAPE);
    }
}