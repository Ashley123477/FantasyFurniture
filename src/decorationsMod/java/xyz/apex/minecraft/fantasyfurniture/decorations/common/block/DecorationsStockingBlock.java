package xyz.apex.minecraft.fantasyfurniture.decorations.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.DecorationsFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.DyeColorBlockComponent;

public final class DecorationsStockingBlock extends BaseBlockComponentHolder
{
    public DecorationsStockingBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    public DecorationsStockingBlock createCodecInstance(Properties properties)
    {
        return new DecorationsStockingBlock(properties);
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        registrar.register(BlockComponentTypes.HORIZONTAL_FACING);
        registrar.register(BlockComponentTypes.WATERLOGGED);
        registrar.register(BlockComponentTypes.MENU_PROVIDER);
        registrar.register(DyeColorBlockComponent.COMPONENT_TYPE);
    }

    @Override
    public VoxelShape getShape(BlockState blockState, BlockGetter level, BlockPos pos, CollisionContext context)
    {
        return DecorationsShapes.shape(this, blockState, pos, DecorationsShapes.STOCKING_SHAPE);
    }

    @Override
    public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState blockState)
    {
        var stack = super.getCloneItemStack(level, pos, blockState);
        return DyeColorBlockComponent.applyToItem(blockState, stack);
    }

    @Override
    protected BlockEntityType<?> getBlockEntityType()
    {
        return DecorationsFurnitureSet.STOCKING_BLOCK_ENTITY.value();
    }
}