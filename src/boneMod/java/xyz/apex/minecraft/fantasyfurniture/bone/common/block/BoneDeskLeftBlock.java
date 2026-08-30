package xyz.apex.minecraft.fantasyfurniture.bone.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.bone.common.BoneFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.helper.VoxelShapeHelper;

/**
 * Two-block-wide desk (model frame: the second block extends to -x of the
 * drawn model). Holds a small container.
 */
public final class BoneDeskLeftBlock extends BoneSmallContainerBlock
{
    public static final VoxelShape SHAPE = VoxelShapeHelper.combine(
            box(-15D, 0D, 1D, -12D, 2D, 4D),
            box(12D, 0D, 1D, 15D, 2D, 4D),
            box(-15D, 0D, 12D, -12D, 2D, 15D),
            box(12D, 0D, 12D, 15D, 2D, 15D),
            box(-16D, 13D, 0D, 16D, 16D, 2D),
            box(-16D, 13D, 14D, 16D, 16D, 16D),
            box(-16D, 0D, 0D, 16D, 2D, 16D),
            box(-16D, 13D, 0D, 16D, 16D, 16D)
    );

    public BoneDeskLeftBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected BoneDeskLeftBlock createCodecInstance(Properties properties)
    {
        return new BoneDeskLeftBlock(properties);
    }


    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        super.registerComponents(registrar);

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