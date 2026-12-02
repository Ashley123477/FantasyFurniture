package xyz.apex.minecraft.fantasyfurniture.bone.neoforge;

import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.hook.RendererHooks;
import xyz.apex.minecraft.fantasyfurniture.internal.neoforge.core.ModEvents;
import xyz.apex.minecraft.fantasyfurniture.bone.client.BoneSkullBlossomsBlockEntityRenderer;
import xyz.apex.minecraft.fantasyfurniture.bone.client.BoneSkullBlossomsItemRenderer;
import xyz.apex.minecraft.fantasyfurniture.bone.client.BoneSkullBlossomsModel;
import xyz.apex.minecraft.fantasyfurniture.bone.common.BoneFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.bone.common.block.entity.BoneSkullBlossomsBlockEntity;
import xyz.apex.minecraft.fantasyfurniture.bone.common.BoneFurnitureSetClient;

import java.util.function.Supplier;

@ApiStatus.Internal
public final class BoneFurnitureSetClientImpl implements BoneFurnitureSetClient
{
    @Override
    public void bootstrap()
    {
        RendererHooks.get()
                .registerModelLayerDefinition(BoneSkullBlossomsModel.LAYER_LOCATION, BoneSkullBlossomsModel::createBodyLayer);

        Supplier<BlockEntityRendererProvider<BoneSkullBlossomsBlockEntity>> rendererProvider = () -> BoneSkullBlossomsBlockEntityRenderer::new;
        RendererHooks.get()
                .registerBlockEntityRenderer(
                        () -> BoneFurnitureSet.SKULL_BLOSSOMS_BLOCK_ENTITY.value(),
                        () -> rendererProvider
                );

        // Custom item renderer: the vanilla BlockEntityWithoutLevelRenderer silently skips custom block items.
        ModEvents.active()
                .addListener(RegisterClientExtensionsEvent.class, event -> event.registerItem(new IClientItemExtensions()
                {
                    @Override
                    public BlockEntityWithoutLevelRenderer getCustomRenderer()
                    {
                        return BoneSkullBlossomsItemRenderer.get();
                    }
                }, BoneFurnitureSet.SKELETON_SKULL_BLOSSOMS.asItem(), BoneFurnitureSet.WITHER_SKULL_BLOSSOMS.asItem()));
    }
}
