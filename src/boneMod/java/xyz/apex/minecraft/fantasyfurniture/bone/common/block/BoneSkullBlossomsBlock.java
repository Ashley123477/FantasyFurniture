package xyz.apex.minecraft.fantasyfurniture.bone.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.bone.common.BoneFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.HorizontalFacingBlockComponent;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.helper.VoxelShapeHelper;
import org.jetbrains.annotations.Nullable;

// A decorative urn rendered by a custom block-entity renderer.
public final class BoneSkullBlossomsBlock extends BaseBlockComponentHolder
{
    private static final VoxelShape SHAPE = box(4, 0, 4, 12, 8, 12);

    public BoneSkullBlossomsBlock(BlockBehaviour.Properties properties)
    {
        super(properties);
    }

    @Override
    protected BoneSkullBlossomsBlock createCodecInstance(BlockBehaviour.Properties properties)
    {
        return new BoneSkullBlossomsBlock(properties);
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
        return SHAPE; // centred box, identical for every facing
    }

    @Override
    public net.minecraft.world.level.block.RenderShape getRenderShape(BlockState state)
    {
        return net.minecraft.world.level.block.RenderShape.ENTITYBLOCK_ANIMATED;
    }

    @Override
    protected BlockEntityType<?> getBlockEntityType()
    {
        return BoneFurnitureSet.SKULL_BLOSSOMS_BLOCK_ENTITY.value();
    }
}
