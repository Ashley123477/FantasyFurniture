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
 * Wardrobe top: a decorative piece stacked on the wardrobe bottom, two wide by
 * one tall by one deep (model frame: the pattern root is the +x corner, with the
 * west member beside it). The shape is the exact historical Bone top geometry.
 */
public final class BoneWardrobeTopBlock extends BaseBlockComponentHolder
{
    public static final VoxelShape SHAPE = VoxelShapeHelper.combine(
            box(11D, 10D, 1D, 15D, 12D, 5D),
            box(-15D, 10D, 1D, -11D, 12D, 5D),
            box(-15D, 10D, 11D, -11D, 12D, 15D),
            box(11D, 10D, 11D, 15D, 12D, 15D),
            box(11D, 7D, 11D, 15D, 9D, 15D),
            box(11D, 7D, 1D, 15D, 9D, 5D),
            box(-15D, 7D, 1D, -11D, 9D, 5D),
            box(-15D, 7D, 11D, -11D, 9D, 15D),
            box(12D, 0D, 12D, 14D, 10D, 14D),
            box(12D, 0D, 2D, 14D, 10D, 4D),
            box(-14D, 0D, 2D, -12D, 10D, 4D),
            box(-14D, 0D, 12D, -12D, 10D, 14D),
            box(-14D, 0D, 2D, 14D, 10.5D, 14D)
    );

    public BoneWardrobeTopBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected BoneWardrobeTopBlock createCodecInstance(Properties properties)
    {
        return new BoneWardrobeTopBlock(properties);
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