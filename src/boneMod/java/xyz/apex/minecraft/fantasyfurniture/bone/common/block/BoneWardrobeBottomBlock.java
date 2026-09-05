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
 * Wardrobe bottom: two wide by two tall by one deep (model frame: the pattern
 * root is the +x/-z corner of the drawn model, the lower half; the pattern also
 * occupies the block above and the two west members). Collision is the exact
 * historical Bone geometry, spanning both blocks of the two-tall footprint.
 */
public final class BoneWardrobeBottomBlock extends BoneLargeContainerBlock
{
    public static final VoxelShape SHAPE = VoxelShapeHelper.combine(
            box(11D, 0D, 1D, 15D, 2D, 5D),
            box(-15D, 0D, 1D, -11D, 2D, 5D),
            box(-15D, 0D, 11D, -11D, 2D, 15D),
            box(11D, 0D, 11D, 15D, 2D, 15D),
            box(12D, 2D, 12D, 14D, 30D, 14D),
            box(-14D, 2D, 12D, -12D, 30D, 14D),
            box(-14D, 2D, 2D, -12D, 30D, 4D),
            box(12D, 2D, 2D, 14D, 30D, 4D),
            box(-15D, 3D, 1D, 15D, 5D, 15D),
            box(-15D, 30D, 1D, 15D, 32D, 15D),
            box(-14D, 5D, 2D, 14D, 30D, 14D)
    );

    public BoneWardrobeBottomBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected BoneWardrobeBottomBlock createCodecInstance(Properties properties)
    {
        return new BoneWardrobeBottomBlock(properties);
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