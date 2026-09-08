package xyz.apex.minecraft.fantasyfurniture.necrolord.common.block;

import net.minecraft.world.level.block.entity.BlockEntityType;
import xyz.apex.minecraft.fantasyfurniture.necrolord.common.NecrolordFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;

public class NecrolordLargeContainerBlock extends BaseBlockComponentHolder
{
    public NecrolordLargeContainerBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected NecrolordLargeContainerBlock createCodecInstance(Properties properties)
    {
        return new NecrolordLargeContainerBlock(properties);
    }

    @Override
    protected BlockEntityType<?> getBlockEntityType()
    {
        return NecrolordFurnitureSet.LARGE_CONTAINER_BLOCK_ENTITY.value();
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        registrar.register(BlockComponentTypes.MENU_PROVIDER);
    }
}
