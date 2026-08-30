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
 * Two-block-wide chest (model frame: the second block extends to -x of the
 * drawn model).
 */
public final class BoneChestBlock extends BoneLargeContainerBlock
{
    public static final VoxelShape SHAPE = VoxelShapeHelper.combine(
            box(11D, 0D, 2D, 14D, 2D, 5D),
            box(-14D, 0D, 2D, -11D, 2D, 5D),
            box(-14D, 0D, 11D, -11D, 2D, 14D),
            box(11D, 0D, 11D, 14D, 2D, 14D),
            box(11.5D, 2D, 11.5D, 13.5D, 11D, 13.5D),
            box(11.5D, 2D, 2.5D, 13.5D, 11D, 4.5D),
            box(-13.5D, 2D, 2.5D, -11.5D, 11D, 4.5D),
            box(-13.5D, 2D, 11.5D, -11.5D, 11D, 13.5D),
            box(-14D, 11D, 2D, 14D, 13D, 14D),
            box(-14D, 3D, 2D, 14D, 5D, 14D),
            box(-13D, 5D, 3D, 13D, 11D, 13D)
    );

    public BoneChestBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected BoneChestBlock createCodecInstance(Properties properties)
    {
        return new BoneChestBlock(properties);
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