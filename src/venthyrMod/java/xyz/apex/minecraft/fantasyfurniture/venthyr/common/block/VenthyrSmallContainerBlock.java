package xyz.apex.minecraft.fantasyfurniture.venthyr.common.block;

import net.minecraft.world.level.block.entity.BlockEntityType;
import xyz.apex.minecraft.fantasyfurniture.venthyr.common.VenthyrFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;

public class VenthyrSmallContainerBlock extends BaseBlockComponentHolder
{
    public VenthyrSmallContainerBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected VenthyrSmallContainerBlock createCodecInstance(Properties properties)
    {
        return new VenthyrSmallContainerBlock(properties);
    }

    @Override
    protected BlockEntityType<?> getBlockEntityType()
    {
        return VenthyrFurnitureSet.SMALL_CONTAINER_BLOCK_ENTITY.value();
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        registrar.register(BlockComponentTypes.MENU_PROVIDER);
    }
}
