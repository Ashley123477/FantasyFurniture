package xyz.apex.minecraft.fantasyfurniture.royal.common.item;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.Nullable;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.DyeColorBlockComponent;

import java.util.List;

/**
 * Block item of a dyeable royal block: appends the historical dye tooltip
 * (dye color of dyed items, or the "right click with a dye" hint otherwise).
 */
public class RoyalDyedBlockItem extends BlockItem
{
    private final Block block;

    public RoyalDyedBlockItem(Block block, Item.Properties properties)
    {
        super(block, properties);
        this.block = block;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Item.TooltipContext level, List<Component> tooltip, TooltipFlag flag)
    {
        super.appendHoverText(stack, level, tooltip, flag);
        appendDyeHoverText(stack, block, tooltip);
    }

    /**
     * Appends the dye tooltip of a royal dyed block item: the dye color name for
     * dyed stacks, or the "right click with a dye" hint for undyed ones.
     */
    public static void appendDyeHoverText(ItemStack stack, Block block, List<Component> tooltip)
    {
        DyeColorBlockComponent.dyeFromItem(stack)
                .ifPresent(color -> tooltip.add(Component.translatable("item.minecraft." + color.getName() + "_dye")));

        if(stack.getOrDefault(net.minecraft.core.component.DataComponents.DYED_COLOR, null) == null)
            tooltip.add(DyeColorBlockComponent.getDyeableComponent(block));
    }
}
