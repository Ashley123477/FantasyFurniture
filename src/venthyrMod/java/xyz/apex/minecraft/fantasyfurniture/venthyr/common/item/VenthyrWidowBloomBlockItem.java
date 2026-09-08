package xyz.apex.minecraft.fantasyfurniture.venthyr.common.item;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Equipable;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

// Wearable in the head slot and placeable. Stays common; the item model is the builtin/entity marker
// drawn by the set's custom client item renderer.
public final class VenthyrWidowBloomBlockItem extends BlockItem implements Equipable
{
    public VenthyrWidowBloomBlockItem(Block block, Item.Properties properties)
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