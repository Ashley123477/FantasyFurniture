package xyz.apex.minecraft.fantasyfurniture.dunmer.common.block;

import net.minecraft.world.level.block.entity.BlockEntityType;
import xyz.apex.minecraft.fantasyfurniture.dunmer.common.DunmerFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;

public class DunmerSmallContainerBlock extends BaseBlockComponentHolder
{
    public DunmerSmallContainerBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected DunmerSmallContainerBlock createCodecInstance(Properties properties)
    {
        return new DunmerSmallContainerBlock(properties);
    }


    @Override
    protected BlockEntityType<?> getBlockEntityType()
    {
        return DunmerFurnitureSet.SMALL_CONTAINER_BLOCK_ENTITY.value();
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        registrar.register(BlockComponentTypes.MENU_PROVIDER);
    }
}