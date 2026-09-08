package xyz.apex.minecraft.fantasyfurniture.decorations.common.item;

import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.Nullable;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.DyeColorBlockComponent;

import java.util.List;

public class DecorationsDyedBlockItem extends BlockItem
{
    private final Block block;

    public DecorationsDyedBlockItem(Block block, Item.Properties properties)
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

    public static void appendDyeHoverText(ItemStack stack, Block block, List<Component> tooltip)
    {
        DyeColorBlockComponent.dyeFromItem(stack)
                .ifPresent(color -> tooltip.add(Component.translatable("item.minecraft." + color.getName() + "_dye")));

        if(stack.getOrDefault(DataComponents.DYED_COLOR, null) == null)
            tooltip.add(DyeColorBlockComponent.getDyeableComponent(block));
    }
}