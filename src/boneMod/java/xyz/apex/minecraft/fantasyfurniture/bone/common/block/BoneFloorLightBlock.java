package xyz.apex.minecraft.fantasyfurniture.bone.common.block;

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
import xyz.apex.minecraft.fantasyfurniture.bone.common.BoneFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.HorizontalFacingBlockComponent;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.helper.VoxelShapeHelper;

/**
 * Two-block-tall floor light (bottom block is the pattern root and renders the
 * full model; the top block is invisible). Uses the opt-in model frame
 * multiblock convention, shared with the other Bone multiblocks.
 */
public final class BoneFloorLightBlock extends BaseBlockComponentHolder
{
    public static final VoxelShape SHAPE = VoxelShapeHelper.combine(
            box(6D, 0D, 6D, 10D, 2D, 10D),
            box(7D, 2D, 7D, 9D, 23D, 9D),
            box(5D, 23D, 5D, 11D, 25D, 11D),
            box(5.5D, 25D, 5.5D, 6.5D, 28D, 6.5D),
            box(6.5D, 25D, 5.5D, 7.5D, 28.75D, 6.5D),
            box(7.5D, 25D, 5.5D, 8.5D, 28D, 6.5D),
            box(8.5D, 25D, 5.5D, 9.5D, 28D, 6.5D),
            box(9.5D, 25D, 5.5D, 10.5D, 28.75D, 6.5D),
            box(5D, 28.75D, 5D, 11D, 30D, 11D),
            box(5D, 30D, 5.5D, 11D, 31D, 10.5D)
    );

    public BoneFloorLightBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected BoneFloorLightBlock createCodecInstance(Properties properties)
    {
        return new BoneFloorLightBlock(properties);
    }

    @Override
    public void animateTick(BlockState blockState, Level level, BlockPos pos, RandomSource random)
    {
        // Legacy behaviour: no flame/smoke while waterlogged.
        if(blockState.getValue(BlockStateProperties.WATERLOGGED))
            return;

        // MB_2TALL:
        // index 0 = bottom/root
        // index 1 = top
        //
        // Historical FloorLightBlock only spawned particles from the top part.
        if(blockState.getValue(BoneFurnitureSet.MB_2TALL.getProperty()) != 1)
            return;

        var x = pos.getX() + .5D;
        var y = pos.getY() + .95D;
        var z = pos.getZ() + .5D;

        var side = HorizontalFacingBlockComponent
                .getFacing(blockState)
                .getClockWise();

        var stepX = side.getStepX();
        var stepZ = side.getStepZ();

        ParticleOptions flame = blockState.is(BoneFurnitureSet.WITHER_FLOOR_LIGHT.get())
                ? ParticleTypes.SOUL_FIRE_FLAME
                : ParticleTypes.FLAME;

        addLightParticle(level, x, y, z, flame);

        addLightParticle(
                level,
                x + (stepX * .25D),
                y - .05D,
                z + (stepZ * .25D),
                flame
        );

        addLightParticle(
                level,
                x - (stepX * .25D),
                y - .05D,
                z - (stepZ * .25D),
                flame
        );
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
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(BlockComponentTypes.WATERLOGGED);
        registrar.register(BlockComponentTypes.MULTI_BLOCK, component -> component.setMultiBlockType(BoneFurnitureSet.MB_2TALL));
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return BoneShapes.shape(this, blockState, pos, SHAPE);
    }
}