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

/**
 * Royal crown: the historical dyeable block item, also wearable in the head
 * slot. Keeping this as a block item is significant: vanilla's custom-head
 * layer renders non-armor head equipment through the normal item-model
 * pipeline and therefore honors the crown model's head transform and tints.
 */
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
