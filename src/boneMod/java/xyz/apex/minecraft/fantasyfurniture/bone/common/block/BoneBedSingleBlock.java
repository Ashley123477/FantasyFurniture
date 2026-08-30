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
import xyz.apex.minecraft.fantasyfurniture.common.block.component.BedComponent;

/**
 * Single bed: the pattern root is the foot block (renders the full model); the
 * head block is the model-frame +z member (model frame convention).
 */
public final class BoneBedSingleBlock extends BaseBlockComponentHolder
{
    public static final VoxelShape SHAPE = VoxelShapeHelper.combine(
            box(0D, 0D, 0D, 4D, 2D, 4D),
            box(0D, 0D, 28D, 4D, 2D, 32D),
            box(12D, 0D, 28D, 16D, 2D, 32D),
            box(12D, 0D, 0D, 16D, 2D, 4D),
            box(12D, 12D, 28D, 16D, 14D, 32D),
            box(0D, 12D, 28D, 4D, 14D, 32D),
            box(0D, 12D, 0D, 4D, 14D, 4D),
            box(12D, 12D, 0D, 16D, 14D, 4D),
            box(13D, 2D, 29D, 15D, 12D, 31D),
            box(1D, 2D, 29D, 3D, 12D, 31D),
            box(1D, 2D, 1D, 3D, 12D, 3D),
            box(13D, 2D, 1D, 15D, 12D, 3D),
            box(4D, 4D, 1D, 12D, 13D, 3D),
            box(4D, 4D, 29D, 12D, 13D, 31D),
            box(1D, 4D, 3D, 15D, 8D, 29D)
    );

    public BoneBedSingleBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected BoneBedSingleBlock createCodecInstance(Properties properties)
    {
        return new BoneBedSingleBlock(properties);
    }


    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        registrar.register(BlockComponentTypes.MULTI_BLOCK, component -> component.setMultiBlockType(BoneFurnitureSet.MB_BED_SINGLE));
        registrar.register(BlockComponentTypes.WATERLOGGED);
        registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(BedComponent.COMPONENT_TYPE, component -> component.withHeadIndex(1));
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return BoneShapes.shape(this, blockState, pos, SHAPE);
    }
}