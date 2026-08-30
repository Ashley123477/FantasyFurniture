package xyz.apex.minecraft.fantasyfurniture.bone.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.bone.common.BoneFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.helper.VoxelShapeHelper;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.multiblock.MultiBlockComponent;
import xyz.apex.minecraft.fantasyfurniture.common.block.SeatBlock;
import xyz.apex.minecraft.fantasyfurniture.common.block.component.SeatComponent;

/**
 * Two-block-tall chair (the pattern root is the bottom block and renders the
 * full model; the top block is invisible).
 */
public final class BoneChairBlock extends BaseBlockComponentHolder implements SeatBlock
{
    public static final VoxelShape SHAPE = VoxelShapeHelper.combine(
            box(2D, 0D, 2D, 4D, 4D, 4D),
            box(2D, 0D, 12D, 4D, 4D, 14D),
            box(12D, 0D, 12D, 14D, 4D, 14D),
            box(12D, 0D, 2D, 14D, 4D, 4D),
            box(2D, 7D, 2D, 14D, 9D, 14D),
            box(2D, 9D, 13D, 14D, 25D, 14D),
            box(12D, 4D, 11.5D, 14D, 7D, 13.5D),
            box(2D, 4D, 11.5D, 4D, 7D, 13.5D),
            box(12D, 4D, 2.5D, 14D, 7D, 4.5D),
            box(2D, 4D, 2.5D, 4D, 7D, 4.5D)
    );

    public BoneChairBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected BoneChairBlock createCodecInstance(Properties properties)
    {
        return new BoneChairBlock(properties);
    }


    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(BlockComponentTypes.WATERLOGGED);
        registrar.register(BlockComponentTypes.MULTI_BLOCK, component -> component.setMultiBlockType(BoneFurnitureSet.MB_2TALL));
        registrar.register(SeatComponent.COMPONENT_TYPE);
    }

    @Override
    public BlockPos getSittingPos(BlockGetter level, BlockState blockState, BlockPos pos)
    {
        var multiBlockType = getRequiredComponent(BlockComponentTypes.MULTI_BLOCK).getMultiBlockType();
        return MultiBlockComponent.rootPosition(multiBlockType, pos, blockState);
    }

    @Override
    public float getSittingOffset(Entity entity, EntityDimensions dimensions, float f, float defaultOffset)
    {
        return defaultOffset + (entity instanceof LivingEntity living && living.isBaby() ? .15F : .05F);
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return BoneShapes.shape(this, blockState, pos, SHAPE);
    }
}