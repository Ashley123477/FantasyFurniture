package xyz.apex.minecraft.fantasyfurniture.royal.common.block;

import net.minecraft.world.level.block.entity.BlockEntityType;
import xyz.apex.minecraft.fantasyfurniture.royal.common.RoyalFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;

/**
 * Base of the medium royal containers (dresser, counter): a six slot menu.
 */
public class RoyalMediumContainerBlock extends BaseBlockComponentHolder
{
    public RoyalMediumContainerBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected RoyalMediumContainerBlock createCodecInstance(Properties properties)
    {
        return new RoyalMediumContainerBlock(properties);
    }

    @Override
    protected BlockEntityType<?> getBlockEntityType()
    {
        return RoyalFurnitureSet.MEDIUM_CONTAINER_BLOCK_ENTITY.value();
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        registrar.register(BlockComponentTypes.MENU_PROVIDER);
    }
}
