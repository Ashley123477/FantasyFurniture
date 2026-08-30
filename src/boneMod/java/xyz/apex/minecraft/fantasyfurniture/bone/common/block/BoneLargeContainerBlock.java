package xyz.apex.minecraft.fantasyfurniture.bone.common.block;

import net.minecraft.world.level.block.entity.BlockEntityType;
import xyz.apex.minecraft.fantasyfurniture.bone.common.BoneFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;

public class BoneLargeContainerBlock extends BaseBlockComponentHolder
{
    public BoneLargeContainerBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected BoneLargeContainerBlock createCodecInstance(Properties properties)
    {
        return new BoneLargeContainerBlock(properties);
    }


    @Override
    protected BlockEntityType<?> getBlockEntityType()
    {
        return BoneFurnitureSet.LARGE_CONTAINER_BLOCK_ENTITY.value();
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        registrar.register(BlockComponentTypes.MENU_PROVIDER);
    }
}