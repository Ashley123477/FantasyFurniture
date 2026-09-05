package xyz.apex.minecraft.fantasyfurniture.bone.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.helper.VoxelShapeHelper;

public final class BoneLockboxBlock extends BoneSmallContainerBlock
{
    public static final VoxelShape SHAPE = VoxelShapeHelper.combine(
            box(2D, 0D, 4D, 5D, 2D, 7D),
            box(2D, 0D, 9D, 5D, 2D, 12D),
            box(11D, 0D, 9D, 14D, 2D, 12D),
            box(11D, 0D, 4D, 14D, 2D, 7D),
            box(1D, 2D, 3D, 15D, 4D, 13D),
            box(1.5D, 4D, 3.5D, 14.5D, 12.25D, 12.5D)
    );

    public BoneLockboxBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected BoneLockboxBlock createCodecInstance(Properties properties)
    {
        return new BoneLockboxBlock(properties);
    }


    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        super.registerComponents(registrar);

        registrar.register(BlockComponentTypes.WATERLOGGED);
        registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return BoneShapes.shape(this, blockState, pos, SHAPE);
    }
}