package xyz.apex.minecraft.fantasyfurniture.royal.common.item;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Equipable;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

// Dyeable block item, also wearable on the head. Stays a block item so the head layer renders it.
public final class RoyalCrownItem extends RoyalDyedBlockItem implements Equipable
{
    public RoyalCrownItem(Block block, Item.Properties properties)
    {
        super(block, properties);
    }

    @Override
    public EquipmentSlot getEquipmentSlot()
    {
        return EquipmentSlot.HEAD;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand)
    {
        return swapWithEquipmentSlot(this, level, player, hand);
    }
}
