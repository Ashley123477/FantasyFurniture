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
 * Two-block-wide dresser (model frame: the second block extends to -x of the
 * drawn model).
 */
public final class BoneDresserBlock extends BoneMediumContainerBlock
{
    public static final VoxelShape SHAPE = VoxelShapeHelper.combine(
            box(-16D, 0D, 0D, 16D, 2D, 16D),
            box(-15D, 2D, 1D, 15D, 14D, 15D),
            box(-16D, 14D, 0D, 16D, 16D, 16D)
    );

    public BoneDresserBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected BoneDresserBlock createCodecInstance(Properties properties)
    {
        return new BoneDresserBlock(properties);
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