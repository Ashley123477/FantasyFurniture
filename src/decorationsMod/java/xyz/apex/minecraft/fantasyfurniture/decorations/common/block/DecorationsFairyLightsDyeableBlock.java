package xyz.apex.minecraft.fantasyfurniture.decorations.common.block;

import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.DyeColorBlockComponent;

public final class DecorationsFairyLightsDyeableBlock extends DecorationsFairyLightsBlock
{
    public DecorationsFairyLightsDyeableBlock(Properties properties)
    {
        super(properties);
    }

    @Override
    protected DecorationsFairyLightsDyeableBlock createCodecInstance(Properties properties)
    {
        return new DecorationsFairyLightsDyeableBlock(properties);
    }

    @Override
    protected void registerComponents(BlockComponentRegistrar registrar)
    {
        super.registerComponents(registrar);
        registrar.register(DyeColorBlockComponent.COMPONENT_TYPE);
    }
}