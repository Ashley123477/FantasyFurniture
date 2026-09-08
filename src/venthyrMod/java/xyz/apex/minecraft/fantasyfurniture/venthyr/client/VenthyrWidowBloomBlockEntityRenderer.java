package xyz.apex.minecraft.fantasyfurniture.venthyr.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.PhysicalSide;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.SideOnly;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.HorizontalFacingBlockComponent;
import xyz.apex.minecraft.fantasyfurniture.venthyr.common.block.entity.VenthyrWidowBloomBlockEntity;

// In-world renderer; without a level (item rendering) the urn is flipped around z.
@SideOnly(PhysicalSide.CLIENT)
public final class VenthyrWidowBloomBlockEntityRenderer implements BlockEntityRenderer<VenthyrWidowBloomBlockEntity>
{
    private final VenthyrWidowBloomModel model;

    public VenthyrWidowBloomBlockEntityRenderer(BlockEntityRendererProvider.Context context)
    {
        model = new VenthyrWidowBloomModel(context.bakeLayer(VenthyrWidowBloomModel.LAYER));
    }

    @Override
    public void render(VenthyrWidowBloomBlockEntity blockEntity, float partialTicks, PoseStack pose, MultiBufferSource buffer, int combinedLight, int combinedOverlay)
    {
        var renderType = model.renderType(VenthyrWidowBloomModel.TEXTURE);
        var modelBuffer = buffer.getBuffer(renderType);

        pose.pushPose();
        if(blockEntity.hasLevel())
        {
            var facing = HorizontalFacingBlockComponent.getFacing(blockEntity.getBlockState());
            pose.translate(.5D, .5D, .5D);
            pose.mulPose(Axis.YP.rotationDegrees(-facing.toYRot()));
            pose.mulPose(Axis.XP.rotationDegrees(180F));
            pose.translate(0D, -1D, 0D);
        }
        else
        {
            pose.translate(.5D, .5D, .5D);
            pose.mulPose(Axis.ZP.rotationDegrees(180F));
        }

        // Packed colour is ARGB; alpha must be explicit.
        model.renderToBuffer(
                pose,
                modelBuffer,
                combinedLight,
                combinedOverlay,
                0xFFFFFFFF
        );

        pose.popPose();
    }
}
