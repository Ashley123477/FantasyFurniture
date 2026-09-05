package xyz.apex.minecraft.fantasyfurniture.royal.common.block;

import net.minecraft.world.level.block.entity.BlockEntityType;
import xyz.apex.minecraft.fantasyfurniture.royal.common.RoyalFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;

/**
 * Base of the small royal containers (drawer, lockbox, desks): a five slot menu.
 */
public class RoyalSmallContainerBlock extends BaseBlockComponentHolder
{
    public RoyalSmallContainerBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected RoyalSmallContainerBlock createCodecInstance(Properties properties)
    {
        return new RoyalSmallContainerBlock(properties);
    }

    @Override
    protected BlockEntityType<?> getBlockEntityType()
    {
        return RoyalFurnitureSet.SMALL_CONTAINER_BLOCK_ENTITY.value();
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        registrar.register(BlockComponentTypes.MENU_PROVIDER);
    }
}
