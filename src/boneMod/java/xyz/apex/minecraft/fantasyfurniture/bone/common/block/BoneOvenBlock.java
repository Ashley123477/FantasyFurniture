package xyz.apex.minecraft.fantasyfurniture.bone.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.bone.common.BoneFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.bone.common.block.entity.BoneOvenBlockEntity;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.HorizontalFacingBlockComponent;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.helper.VoxelShapeHelper;
import xyz.apex.minecraft.fantasyfurniture.common.block.FurnaceBlock;
import xyz.apex.minecraft.fantasyfurniture.common.block.component.FurnaceBlockComponent;

public final class BoneOvenBlock extends FurnaceBlock
{
    public static final VoxelShape SHAPE = VoxelShapeHelper.combine(
            box(1D, 0D, 1D, 15D, 2D, 15D),
            box(1D, 14D, 1D, 15D, 16D, 15D),
            box(1D, 2D, 1D, 2D, 14D, 15D),
            box(14D, 2D, 1D, 15D, 14D, 15D),
            box(1D, 2D, 1D, 15D, 14D, 2D)
    );

    public BoneOvenBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected BoneOvenBlock createCodecInstance(Properties properties)
    {
        return new BoneOvenBlock(properties);
    }


    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        super.registerComponents(registrar);
    }

    @Override
    protected BlockEntityType<BoneOvenBlockEntity> getBlockEntityType()
    {
        return BoneFurnitureSet.OVEN_BLOCK_ENTITY.value();
    }

    @Override
    public void animateTick(BlockState blockState, Level level, BlockPos pos, RandomSource random)
    {
        super.animateTick(blockState, level, pos, random);

        if(blockState.getValue(FurnaceBlockComponent.LIT))
        {
            var facing = HorizontalFacingBlockComponent.getFacing(blockState);

            var x = pos.getX() + .5D + (.12D * facing.getStepX());
            var y = pos.getY() + .94D;
            var z = pos.getZ() + .5D + (.12D * facing.getStepZ());

            level.addParticle(ParticleTypes.FLAME, x, y, z, 0D, 0D, 0D);
        }
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return VoxelShapeHelper.rotateHorizontal(SHAPE, HorizontalFacingBlockComponent.getFacing(blockState));
    }
}