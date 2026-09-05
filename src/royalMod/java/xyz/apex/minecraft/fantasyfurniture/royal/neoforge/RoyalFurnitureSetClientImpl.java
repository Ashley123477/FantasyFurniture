package xyz.apex.minecraft.fantasyfurniture.royal.neoforge;

import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.minecraft.core.registries.Registries;
import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.DyeColorBlockComponent;
import xyz.apex.minecraft.fantasyfurniture.internal.neoforge.core.ModEvents;
import xyz.apex.minecraft.fantasyfurniture.royal.common.RoyalFurnitureSet;
import xyz.apex.minecraft.fantasyfurniture.royal.common.RoyalFurnitureSetClient;

@ApiStatus.Internal
public final class RoyalFurnitureSetClientImpl implements RoyalFurnitureSetClient
{
    @Override
    public void bootstrap()
    {
        // Tint the dye layer (legacy tint-index faces) of every dyeable royal block
        // with the dye color stored on its state.
        ModEvents.get(RoyalFurnitureSet.ID).addListener(RegisterColorHandlersEvent.Block.class, event ->
                RoyalFurnitureSet.REGISTRAR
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

        // Tint dyed royal items (block items of dyeable blocks, crown) with the dye
        // color stored on the stack; undyed items keep the white tint masks.
        ModEvents.get(RoyalFurnitureSet.ID).addListener(RegisterColorHandlersEvent.Item.class, event ->
                RoyalFurnitureSet.REGISTRAR
                        .getAll(Registries.ITEM)
                        .forEach(entry ->
                        {
                            var item = entry.value();
                            if(item instanceof BlockItem blockItem && DyeColorBlockComponent.hasDyeColor(blockItem.getBlock().defaultBlockState()))
                                event.register(RoyalFurnitureSetClientImpl::itemTint, item);
                        })
        );
    }

    /**
     * Tint of a dyed royal item: the dye color stored on the stack, or white for
     * undyed items (the tint textures are white masks).
     */
    private static int itemTint(ItemStack stack, int tintIndex)
    {
        return DyeColorBlockComponent.tintFromDyeColor(DyeColorBlockComponent.dyeFromItemOr(stack, DyeColor.WHITE));
    }
}
