package xyz.apex.minecraft.fantasyfurniture.decorations.neoforge;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.DecorationsFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.decorations.common.DecorationsFurnitureSetClient;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.DyeColorBlockComponent;
import xyz.apex.minecraft.fantasyfurniture.internal.neoforge.core.ModEvents;

@ApiStatus.Internal
public final class DecorationsFurnitureSetClientImpl implements DecorationsFurnitureSetClient
{
    @Override
    public void bootstrap()
    {
        ModEvents.get(DecorationsFurnitureSet.ID).addListener(RegisterColorHandlersEvent.Block.class, event ->
                DecorationsFurnitureSet.REGISTRAR
                        .getAll(Registries.BLOCK)
                        .forEach(entry ->
                        {
                            var block = entry.value();
                            if(!DyeColorBlockComponent.hasDyeColor(block.defaultBlockState()))
                                return;

                            event.register(
                                    (state, levelAndPos, pos, tintIndex) ->
                                    {
                                        var dyeColor = DyeColorBlockComponent.getDyeColor(state);
                                        return dyeColor == null ? 0xFFFFFF : DyeColorBlockComponent.tintFromDyeColor(dyeColor);
                                    },
                                    block
                            );
                        })
        );

        ModEvents.get(DecorationsFurnitureSet.ID).addListener(RegisterColorHandlersEvent.Item.class, event ->
                DecorationsFurnitureSet.REGISTRAR
                        .getAll(Registries.ITEM)
                        .forEach(entry ->
                        {
                            var item = entry.value();
                            if(item instanceof BlockItem blockItem && DyeColorBlockComponent.hasDyeColor(blockItem.getBlock().defaultBlockState()))
                                event.register(DecorationsFurnitureSetClientImpl::itemTint, item);
                        })
        );
    }

    private static int itemTint(ItemStack stack, int tintIndex)
    {
        return DyeColorBlockComponent.tintFromDyeColor(DyeColorBlockComponent.dyeFromItemOr(stack, DyeColor.WHITE));
    }
}