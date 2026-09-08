package xyz.apex.minecraft.fantasyfurniture.venthyr.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.PhysicalSide;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.SideOnly;
import xyz.apex.minecraft.fantasyfurniture.venthyr.common.VenthyrFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.venthyr.common.block.entity.VenthyrWidowBloomBlockEntity;

// Item rendering skips the builtin/entity model marker, so the item reuses the
// block-entity renderer; its model layer bakes lazily after client-extension registration.
@SideOnly(PhysicalSide.CLIENT)
public final class VenthyrWidowBloomItemRenderer extends BlockEntityWithoutLevelRenderer
{
    private static VenthyrWidowBloomItemRenderer instance;

    private final VenthyrWidowBloomBlockEntityRenderer renderer;
    private final VenthyrWidowBloomBlockEntity blockEntity;

    private VenthyrWidowBloomItemRenderer(Minecraft minecraft)
    {
        super(minecraft.getBlockEntityRenderDispatcher(), minecraft.getEntityModels());

        this.renderer = new VenthyrWidowBloomBlockEntityRenderer(new BlockEntityRendererProvider.Context(
                minecraft.getBlockEntityRenderDispatcher(),
                minecraft.getBlockRenderer(),
                minecraft.getItemRenderer(),
                minecraft.getEntityRenderDispatcher(),
                minecraft.getEntityModels(),
                minecraft.font
        ));
        this.blockEntity = VenthyrFurnitureSet.WIDOW_BLOOM_BLOCK_ENTITY.value()
                .create(BlockPos.ZERO, VenthyrFurnitureSet.WIDOW_BLOOM.value().defaultBlockState());
    }

    public static BlockEntityWithoutLevelRenderer get()
    {
        if(instance == null)
            instance = new VenthyrWidowBloomItemRenderer(Minecraft.getInstance());
        return instance;
    }

    @Override
    public void renderByItem(ItemStack stack, ItemDisplayContext displayContext, PoseStack poseStack, MultiBufferSource buffer, int light, int overlay)
    {
        if(stack.is(VenthyrFurnitureSet.WIDOW_BLOOM.asItem()))
        {
            renderer.render(blockEntity, Minecraft.getInstance().getTimer().getGameTimeDeltaPartialTick(true), poseStack, buffer, light, overlay);
        }
        else
        {
            super.renderByItem(stack, displayContext, poseStack, buffer, light, overlay);
        }
    }
}