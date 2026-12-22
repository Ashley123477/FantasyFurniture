package xyz.apex.minecraft.fantasyfurniture.bone.client;

import xyz.apex.minecraft.fantasyfurniture.bone.common.BoneFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.bone.common.block.entity.BoneSkullBlossomsBlockEntity;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.HorizontalFacingBlockComponent;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;


public final class BoneSkullBlossomsBlockEntityRenderer implements BlockEntityRenderer<BoneSkullBlossomsBlockEntity>
{
	private final BoneSkullBlossomsModel model;

	public BoneSkullBlossomsBlockEntityRenderer(BlockEntityRendererProvider.Context ctx)
	{
		model = new BoneSkullBlossomsModel(ctx.bakeLayer(BoneSkullBlossomsModel.LAYER_LOCATION));
	}

	@Override
	public void render(BoneSkullBlossomsBlockEntity blockEntity, float partialTicks, PoseStack pose, MultiBufferSource buffer, int combinedLight, int combinedOverlay)
	{
		var renderType = blockEntity.getBlockState().is(BoneFurnitureSet.SKELETON_SKULL_BLOSSOMS.value()) ? model.renderType(BoneSkullBlossomsModel.TEXTURE_SKELETON) : model.renderType(BoneSkullBlossomsModel.TEXTURE_WITHER);
		var modelBuffer = buffer.getBuffer(renderType);

		pose.pushPose();

		if(blockEntity.hasLevel())
		{
			var blockState = blockEntity.getBlockState();
			var facing = HorizontalFacingBlockComponent.getFacing(blockState);

			pose.translate(.5D, .5D, .5D);
			pose.mulPose(Axis.YP.rotationDegrees(-facing.toYRot()));
			pose.mulPose(Axis.XP.rotationDegrees(180F));
			pose.translate(0D, -1D, 0D);
		}
		else
		{
			pose.translate(.5D, 1.5D, .5D);
			pose.mulPose(Axis.ZP.rotationDegrees(180F));
		}

		model.renderToBuffer(pose, modelBuffer, combinedLight, combinedOverlay, 0xFFFFFFFF);

		pose.popPose();
	}
}
