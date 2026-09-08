package xyz.apex.minecraft.fantasyfurniture.venthyr.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.venthyr.common.VenthyrFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.HorizontalFacingBlockComponent;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.helper.VoxelShapeHelper;
import org.jetbrains.annotations.Nullable;

// A decorative urn rendered by a custom block-entity renderer.
public final class VenthyrWidowBloomBlock extends BaseBlockComponentHolder
{
    public VenthyrWidowBloomBlock(BlockBehaviour.Properties properties)
    {
        super(properties);
    }

    @Override
    protected VenthyrWidowBloomBlock createCodecInstance(BlockBehaviour.Properties properties)
    {
        return new VenthyrWidowBloomBlock(properties);
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
                registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(BlockComponentTypes.WATERLOGGED);

    }
        @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        var facing = HorizontalFacingBlockComponent.getFacing(blockState);
        return VoxelShapeHelper.rotateHorizontal(VenthyrShapes.WIDOW_BLOOM_SHAPE, facing);
    }

    @Override
    public net.minecraft.world.level.block.RenderShape getRenderShape(BlockState state)
    {
        return net.minecraft.world.level.block.RenderShape.ENTITYBLOCK_ANIMATED;
    }

    @Override
    protected BlockEntityType<?> getBlockEntityType()
    {
        return VenthyrFurnitureSet.WIDOW_BLOOM_BLOCK_ENTITY.value();
    }
}