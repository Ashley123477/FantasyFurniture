package xyz.apex.minecraft.fantasyfurniture.bone.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.bone.common.BoneFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.helper.VoxelShapeHelper;

/**
 * Two-block-wide table (the pattern root is the +x half of the drawn model, the
 * second block extends to -x in the model frame).
 */
public final class BoneTableWideBlock extends BaseBlockComponentHolder
{
    public static final VoxelShape SHAPE = VoxelShapeHelper.combine(
            box(-16D, 14D, 0D, 16D, 16D, 16D),
            box(-15D, 0D, 1D, -12D, 14D, 4D),
            box(12D, 0D, 1D, 15D, 14D, 4D),
            box(-15D, 0D, 12D, -12D, 14D, 15D),
            box(12D, 0D, 12D, 15D, 14D, 15D)
    );

    public BoneTableWideBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected BoneTableWideBlock createCodecInstance(Properties properties)
    {
        return new BoneTableWideBlock(properties);
    }


    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(BlockComponentTypes.WATERLOGGED);
        registrar.register(BlockComponentTypes.MULTI_BLOCK, component -> component.setMultiBlockType(BoneFurnitureSet.MB_2WIDE));
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return BoneShapes.shape(this, blockState, pos, SHAPE);
    }
}