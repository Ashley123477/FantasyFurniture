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
 * Two-by-two wardrobe top (decorative piece stacked on the wardrobe bottom).
 */
public final class BoneWardrobeTopBlock extends BaseBlockComponentHolder
{
    public static final VoxelShape SHAPE = VoxelShapeHelper.combine(
            box(-16D, 0D, 0D, 16D, 3D, 32D),
            box(-15D, 3D, 1D, 15D, 16D, 31D)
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
        registrar.register(BlockComponentTypes.MULTI_BLOCK, component -> component.setMultiBlockType(BoneFurnitureSet.MB_2x2));
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return BoneShapes.shape(this, blockState, pos, SHAPE);
    }
}