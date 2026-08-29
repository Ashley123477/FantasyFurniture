package xyz.apex.minecraft.fantasyfurniture.nordic.common.block;

import net.minecraft.world.level.block.entity.BlockEntityType;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.nordic.common.NordicFurnitureSet;

public class NordicMediumContainerBlock extends BaseBlockComponentHolder
{
    public NordicMediumContainerBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected NordicMediumContainerBlock createCodecInstance(Properties properties)
    {
        return new NordicMediumContainerBlock(properties);
    }


    @Override
    protected BlockEntityType<?> getBlockEntityType()
    {
        return NordicFurnitureSet.MEDIUM_CONTAINER_BLOCK_ENTITY.value();
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        registrar.register(BlockComponentTypes.MENU_PROVIDER);
    }
}
