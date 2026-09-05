package xyz.apex.minecraft.fantasyfurniture.bone.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.bone.common.BoneFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.helper.VoxelShapeHelper;

/**
 * Two-block-wide bookshelf (model frame: the second block extends to -x of the
 * drawn model).
 */
public final class BoneBookshelfBlock extends BoneLargeContainerBlock
{
    public static final VoxelShape SHAPE = VoxelShapeHelper.combine(
            box(11D, 0D, 1D, 15D, 2D, 5D),
            box(-15D, 0D, 1D, -11D, 2D, 5D),
            box(-15D, 0D, 11D, -11D, 2D, 15D),
            box(11D, 0D, 11D, 15D, 2D, 15D),
            box(-15D, 3D, 1D, 15D, 5D, 15D),
            box(-15D, 30D, 1D, 15D, 32D, 15D),
            box(-14D, 5D, 2D, 14D, 30D, 14D),
            box(12D, 2D, 2D, 14D, 3D, 4D),
            box(12D, 2D, 12D, 14D, 3D, 14D),
            box(-14D, 2D, 12D, -12D, 3D, 14D),
            box(-14D, 2D, 2D, -12D, 3D, 4D)
    );

    public BoneBookshelfBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected BoneBookshelfBlock createCodecInstance(Properties properties)
    {
        return new BoneBookshelfBlock(properties);
    }


    @Override
    protected BlockEntityType<?> getBlockEntityType()
    {
        return BoneFurnitureSet.BOOKSHELF_BLOCK_ENTITY.value();
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        super.registerComponents(registrar);

        registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(BlockComponentTypes.WATERLOGGED);
        registrar.register(BlockComponentTypes.MULTI_BLOCK, component -> component.setMultiBlockType(BoneFurnitureSet.MB_2x2x1));
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return BoneShapes.shape(this, blockState, pos, SHAPE);
    }
}