package xyz.apex.minecraft.fantasyfurniture.royal.common.block;

import net.minecraft.world.level.block.entity.BlockEntityType;
import xyz.apex.minecraft.fantasyfurniture.royal.common.RoyalFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;

/**
 * Base of the large royal containers (chest, wardrobes): a twenty seven slot menu.
 */
public class RoyalLargeContainerBlock extends BaseBlockComponentHolder
{
    public RoyalLargeContainerBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected RoyalLargeContainerBlock createCodecInstance(Properties properties)
    {
        return new RoyalLargeContainerBlock(properties);
    }

    @Override
    protected BlockEntityType<?> getBlockEntityType()
    {
        return RoyalFurnitureSet.LARGE_CONTAINER_BLOCK_ENTITY.value();
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        registrar.register(BlockComponentTypes.MENU_PROVIDER);
    }
}
