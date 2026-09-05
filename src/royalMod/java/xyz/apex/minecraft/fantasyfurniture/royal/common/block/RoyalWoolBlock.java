package xyz.apex.minecraft.fantasyfurniture.royal.common.block;

import net.minecraft.world.level.block.state.StateDefinition;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.DyeColorBlockComponent;

/**
 * Royal wool: a dyeable wool block, dyed through the block state dye color.
 */
public final class RoyalWoolBlock extends BaseBlockComponentHolder
{
    public RoyalWoolBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected RoyalWoolBlock createCodecInstance(Properties properties)
    {
        return new RoyalWoolBlock(properties);
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        registrar.register(DyeColorBlockComponent.COMPONENT_TYPE);
    }

    @Override
    public net.minecraft.world.item.ItemStack getCloneItemStack(net.minecraft.world.level.LevelReader level, net.minecraft.core.BlockPos pos, net.minecraft.world.level.block.state.BlockState blockState)
    {
        var stack = super.getCloneItemStack(level, pos, blockState);
        return DyeColorBlockComponent.applyToItem(blockState, stack);
    }
}
