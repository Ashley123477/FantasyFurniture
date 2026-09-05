package xyz.apex.minecraft.fantasyfurniture.bone.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.bone.common.BoneFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.HorizontalFacingBlockComponent;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.helper.VoxelShapeHelper;
import xyz.apex.minecraft.fantasyfurniture.common.block.component.FaceAttachingComponent;

public final class BoneChandelierLightBlock extends BaseBlockComponentHolder
{
    public static final VoxelShape SHAPE = VoxelShapeHelper.combine(
            box(0D, 0D, 0D, 16D, 16D, 16D)
    );

    public BoneChandelierLightBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected BoneChandelierLightBlock createCodecInstance(Properties properties)
    {
        return new BoneChandelierLightBlock(properties);
    }


    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(FaceAttachingComponent.COMPONENT_TYPE, component -> component.withPlacementType(FaceAttachingComponent.PlacementType.CEILING));
    }

    @Override
    public void animateTick(BlockState blockState, Level level, BlockPos pos, RandomSource random)
    {
        var x = pos.getX() + .5D;
        var y = pos.getY() + .8D;
        var z = pos.getZ() + .5D;

        ParticleOptions flame = blockState.is(BoneFurnitureSet.WITHER_CHANDELIER.get())
                ? ParticleTypes.SOUL_FIRE_FLAME
                : ParticleTypes.FLAME;

        addLightParticle(level, x + .4D, y, z, flame);
        addLightParticle(level, x - .4D, y, z, flame);
        addLightParticle(level, x, y, z + .4D, flame);
        addLightParticle(level, x, y, z - .4D, flame);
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
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return VoxelShapeHelper.rotateHorizontal(SHAPE, HorizontalFacingBlockComponent.getFacing(blockState));
    }
}