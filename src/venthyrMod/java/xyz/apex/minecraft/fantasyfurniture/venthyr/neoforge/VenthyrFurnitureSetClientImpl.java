package xyz.apex.minecraft.fantasyfurniture.venthyr.neoforge;

import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.hook.RendererHooks;
import xyz.apex.minecraft.fantasyfurniture.internal.neoforge.core.ModEvents;
import xyz.apex.minecraft.fantasyfurniture.venthyr.client.VenthyrWidowBloomBlockEntityRenderer;
import xyz.apex.minecraft.fantasyfurniture.venthyr.client.VenthyrWidowBloomItemRenderer;
import xyz.apex.minecraft.fantasyfurniture.venthyr.client.VenthyrWidowBloomModel;
import xyz.apex.minecraft.fantasyfurniture.venthyr.common.VenthyrFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.venthyr.common.block.entity.VenthyrWidowBloomBlockEntity;
import xyz.apex.minecraft.fantasyfurniture.venthyr.common.VenthyrFurnitureSetClient;

import java.util.function.Supplier;

@ApiStatus.Internal
public final class VenthyrFurnitureSetClientImpl implements VenthyrFurnitureSetClient
{
    @Override
    public void bootstrap()
    {
        RendererHooks.get()
                .registerModelLayerDefinition(VenthyrWidowBloomModel.LAYER, VenthyrWidowBloomModel::createBodyLayer);

        Supplier<BlockEntityRendererProvider<VenthyrWidowBloomBlockEntity>> rendererProvider = () -> VenthyrWidowBloomBlockEntityRenderer::new;
        RendererHooks.get()
                .registerBlockEntityRenderer(
                        () -> VenthyrFurnitureSet.WIDOW_BLOOM_BLOCK_ENTITY.value(),
                        () -> rendererProvider
                );

        // Custom item renderer: the vanilla BlockEntityWithoutLevelRenderer silently skips custom block items.
        ModEvents.active()
                .addListener(RegisterClientExtensionsEvent.class, event -> event.registerItem(new IClientItemExtensions()
                {
                    @Override
                    public BlockEntityWithoutLevelRenderer getCustomRenderer()
                    {
                        return VenthyrWidowBloomItemRenderer.get();
                    }
                }, VenthyrFurnitureSet.WIDOW_BLOOM.asItem()));
    }
}