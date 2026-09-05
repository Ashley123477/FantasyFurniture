package xyz.apex.minecraft.fantasyfurniture.dunmer.common.block;

import net.minecraft.world.level.block.entity.BlockEntityType;
import xyz.apex.minecraft.fantasyfurniture.dunmer.common.DunmerFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;

public class DunmerMediumContainerBlock extends BaseBlockComponentHolder
{
    public DunmerMediumContainerBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected DunmerMediumContainerBlock createCodecInstance(Properties properties)
    {
        return new DunmerMediumContainerBlock(properties);
    }


    @Override
    protected BlockEntityType<?> getBlockEntityType()
    {
        return DunmerFurnitureSet.MEDIUM_CONTAINER_BLOCK_ENTITY.value();
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        registrar.register(BlockComponentTypes.MENU_PROVIDER);
    }
}