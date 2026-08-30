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
 * Double bed: two-by-two multiblock (model frame). The pattern root is the
 * foot block at the +x/-z corner; the head blocks are the two +z members
 * (multi-block indices 2 and 3).
 */
public final class BoneBedDoubleBlock extends BaseBlockComponentHolder
{
    public static final VoxelShape SHAPE = VoxelShapeHelper.combine(
            box(-16D, 0D, 0D, -12D, 2D, 4D),
            box(-16D, 0D, 28D, -12D, 2D, 32D),
            box(12D, 0D, 28D, 16D, 2D, 32D),
            box(12D, 0D, 0D, 16D, 2D, 4D),
            box(12D, 12D, 28D, 16D, 14D, 32D),
            box(-16D, 12D, 28D, -12D, 14D, 32D),
            box(12D, 12D, 0D, 16D, 14D, 4D),
            box(-16D, 12D, 0D, -12D, 14D, 4D),
            box(13D, 2D, 29D, 15D, 12D, 31D),
            box(-15D, 2D, 29D, -13D, 12D, 31D),
            box(-15D, 2D, 1D, -13D, 12D, 3D),
            box(13D, 2D, 1D, 15D, 12D, 3D),
            box(-13D, 4D, 1D, 13D, 13D, 3D),
            box(-13D, 4D, 29D, 13D, 13D, 31D),
            box(-15D, 4D, 3D, 15D, 8D, 29D)
    );

    public BoneBedDoubleBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected BoneBedDoubleBlock createCodecInstance(Properties properties)
    {
        return new BoneBedDoubleBlock(properties);
    }


    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        registrar.register(BlockComponentTypes.MULTI_BLOCK, component -> component.setMultiBlockType(BoneFurnitureSet.MB_BED_DOUBLE));
        registrar.register(BlockComponentTypes.WATERLOGGED);
        registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(BedComponent.COMPONENT_TYPE, component -> component.withHeadIndex(2, 3));
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return BoneShapes.shape(this, blockState, pos, SHAPE);
    }
}