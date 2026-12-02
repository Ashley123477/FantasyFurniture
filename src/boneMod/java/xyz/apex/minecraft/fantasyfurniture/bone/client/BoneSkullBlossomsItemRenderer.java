package xyz.apex.minecraft.fantasyfurniture.bone.client;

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
import xyz.apex.minecraft.fantasyfurniture.bone.common.BoneFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.bone.common.block.entity.BoneSkullBlossomsBlockEntity;

// Item rendering skips the builtin/entity model marker, so the item reuses the
// block-entity renderer; its model layer bakes lazily after client-extension registration.
@SideOnly(PhysicalSide.CLIENT)
public final class BoneSkullBlossomsItemRenderer extends BlockEntityWithoutLevelRenderer
{
    private static BoneSkullBlossomsItemRenderer instance;

    private final BoneSkullBlossomsBlockEntityRenderer renderer;
    private final BoneSkullBlossomsBlockEntity skeleton;
    private final BoneSkullBlossomsBlockEntity wither;

    private BoneSkullBlossomsItemRenderer(Minecraft minecraft)
    {
        super(minecraft.getBlockEntityRenderDispatcher(), minecraft.getEntityModels());

        this.renderer = new BoneSkullBlossomsBlockEntityRenderer(new BlockEntityRendererProvider.Context(
                minecraft.getBlockEntityRenderDispatcher(),
                minecraft.getBlockRenderer(),
                minecraft.getItemRenderer(),
                minecraft.getEntityRenderDispatcher(),
                minecraft.getEntityModels(),
                minecraft.font
        ));
        this.skeleton = BoneFurnitureSet.SKULL_BLOSSOMS_BLOCK_ENTITY.value()
                .create(BlockPos.ZERO, BoneFurnitureSet.SKELETON_SKULL_BLOSSOMS.value().defaultBlockState());
        this.wither = BoneFurnitureSet.SKULL_BLOSSOMS_BLOCK_ENTITY.value().create(BlockPos.ZERO, BoneFurnitureSet.WITHER_SKULL_BLOSSOMS.value().defaultBlockState());
    }

    public static BlockEntityWithoutLevelRenderer get()
    {
        if(instance == null)
            instance = new BoneSkullBlossomsItemRenderer(Minecraft.getInstance());
        return instance;
    }

    @Override
    public void renderByItem(ItemStack stack, ItemDisplayContext displayContext, PoseStack poseStack, MultiBufferSource buffer, int light, int overlay)
    {
        if(stack.is(BoneFurnitureSet.SKELETON_SKULL_BLOSSOMS.asItem()) || stack.is(BoneFurnitureSet.WITHER_SKULL_BLOSSOMS.asItem()))
        {
            renderer.render(stack.is(BoneFurnitureSet.SKELETON_SKULL_BLOSSOMS.asItem()) ? skeleton : wither, Minecraft.getInstance().getTimer().getGameTimeDeltaPartialTick(true), poseStack, buffer, light, overlay);
        }
        else
        {
            super.renderByItem(stack, displayContext, poseStack, buffer, light, overlay);
        }
    }
}
