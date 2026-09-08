package xyz.apex.minecraft.fantasyfurniture.internal.lib.helper;

import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import org.jetbrains.annotations.ApiStatus;

/**
 * Helpers for correct {@link InteractionResult} return calls from the various interaction callbacks.
 * <p>
 * Copied from Advent-of-Ascension, original <a href="https://github.com/Tslat/Advent-Of-Ascension/blob/3ba544e96053cfd798b79367fc6e6f9aca0af792/source/util/InteractionResults.java">source here</a>.
 */
@ApiStatus.NonExtendable
public interface InteractionResultHelper
{
    /**
     * Specifically for {@link Item#use(Level, Player, InteractionHand) Item.use}.
     * The stack returned here will be the item left in the player's hand after completion.
     */
    @ApiStatus.NonExtendable
    interface ItemUse
    {
        /**
         * Counts the call as a success and swings the player's arm on both sides.
         * Server: additionally swaps the player's held {@link ItemStack} with the returned stack, if different to the original.
         * Client: additionally prevents the next hand from being checked for action.
         * Only use if returning a different value on the opposing logical side, to prevent double-swinging.
         */
        static InteractionResultHolder<ItemStack> succeedAndSwingArmOneSide(ItemStack stack)
        {
            return InteractionResultHolder.success(stack);
        }

        /**
         * Equivalent to {@link ItemUse#succeedAndSwingArmOneSide(ItemStack) ItemUse.succeedAndSwingArmOneSide},
         * but for returning a single value on both logical sides.
         */
        static InteractionResultHolder<ItemStack> succeedAndSwingArmBothSides(ItemStack stack, boolean clientSide)
        {
            return InteractionResultHolder.sidedSuccess(stack, clientSide);
        }

        /**
         * Counts the call as a success without swinging the player's arm.
         * Server: swaps the player's held {@link ItemStack} with the returned stack, if different to the original.
         * Client: prevents the next hand from being checked for action.
         */
        static InteractionResultHolder<ItemStack> succeedNoArmSwing(ItemStack stack)
        {
            return InteractionResultHolder.consume(stack);
        }

        /**
         * Counts the call as a miss, with no action taken and the result ignored.
         * Server: swaps the player's held {@link ItemStack} with the returned stack, if different to the original.
         * Client: lets the client check the next hand for action.
         */
        static InteractionResultHolder<ItemStack> noActionTaken(ItemStack stack)
        {
            return InteractionResultHolder.pass(stack);
        }

        /**
         * Counts the call as a failure.
         * Server: discards the returned {@link ItemStack} if the item has a {@link Item#getUseDuration(ItemStack) held-usage functionality}.
         * Client: lets the client check the next hand for action.
         */
        static InteractionResultHolder<ItemStack> denyUsage(ItemStack stack)
        {
            return InteractionResultHolder.fail(stack);
        }
    }

    /**
     * Specifically for {@link net.minecraftforge.common.extensions.IForgeItem#onItemUseFirst(ItemStack, UseOnContext) IForgeItem.onItemUseFirst}
     */
    @ApiStatus.NonExtendable
    interface ItemUseFirst
    {
        /**
         * Use this if the item completed some functionality as a result of this call.
         * Server: adds a point to the {@link Stats#ITEM_USED Stats.ITEM_USED} statistic for this item.
         * Both sides: prevents any further block interaction functionality (such as {@link BlockState#use}).
         */
        static InteractionResult itemCompletedFunctionality()
        {
            return InteractionResult.SUCCESS;
        }

        /**
         * Use this to prevent the {@link BlockState#use block interaction} from going ahead, without counting it as an item
         * usage for the purpose of {@link Stats#ITEM_USED statistics}.
         * Both sides: prevents any further block interaction functionality (such as {@link BlockState#use}).
         */
        static InteractionResult cancelBlockUsage()
        {
            return InteractionResult.FAIL;
        }

        /**
         * Use this if the item didn't get used, and no further action should be prevented.
         * Both sides: the game continues on to {@link BlockState#use interact with} the clicked block.
         */
        static InteractionResult noActionTaken()
        {
            return InteractionResult.PASS;
        }
    }

    /**
     * Specifically for {@link Item#useOn Item.useOn}
     */
    @ApiStatus.NonExtendable
    interface ItemUseOn
    {
        /**
         * Counts the call as a success and swings the player's arm on both sides.
         * Server: additionally triggers the {@link CriteriaTriggers#ITEM_USED_ON_BLOCK ITEM_USED_ON_BLOCK} advancement trigger.
         * Client: additionally prevents the next hand from being checked for action.
         * Only use if returning a different value on the opposing logical side, to prevent double-swinging.
         */
        static InteractionResult succeedAndSwingArmOneSide()
        {
            return InteractionResult.SUCCESS;
        }

        /**
         * Equivalent to {@link ItemUseOn#succeedAndSwingArmOneSide ItemUseOn.succeedAndSwingArmOneSide},
         * but for returning a single value on both logical sides.
         */
        static InteractionResult succeedAndSwingArmBothSides(boolean clientSide)
        {
            return InteractionResult.sidedSuccess(clientSide);
        }

        /**
         * Use this to count the call as a success, without the player's arm swinging or an {@link Stats#ITEM_USED ITEM_USED}
         * stat point being added. Normally used for items with secondary functions (such as an edible {@link BlockItem BlockItem}).
         */
        static InteractionResult succeedNoSwingOrStats()
        {
            return InteractionResult.CONSUME_PARTIAL;
        }

        /**
         * Counts the call as a success without swinging the player's arm.
         * Server: triggers the {@link CriteriaTriggers#ITEM_USED_ON_BLOCK ITEM_USED_ON_BLOCK} advancement trigger.
         * Client: prevents the next hand from being checked for action.
         */
        static InteractionResult succeedNoArmSwing()
        {
            return InteractionResult.CONSUME;
        }

        /**
         * Counts the call as a miss, with no action taken and the result ignored.
         * Client: lets the client check the next hand for action.
         */
        static InteractionResult noActionTaken()
        {
            return InteractionResult.PASS;
        }

        /**
         * Counts the call as a failure (e.g. some conditions weren't met).
         * Client: prevents the next hand from being checked for action.
         */
        static InteractionResult denyUsage()
        {
            return InteractionResult.FAIL;
        }
    }

    /**
     * Specifically for {@link Block#use Block.use}.
     * Note that there is no way to prevent the second hand from being checked here without returning a successful result.
     */
    @ApiStatus.NonExtendable
    interface BlockUse
    {
        /**
         * Counts the call as a success and swings the player's arm on both sides.
         * Server: additionally triggers the {@link CriteriaTriggers#ITEM_USED_ON_BLOCK ITEM_USED_ON_BLOCK} advancement trigger,
         * and prevents the game from proceeding onto trigger {@link ItemStack#useOn} for the current hand.
         * Client: additionally prevents the next hand from being checked for action,
         * and prevents the game from proceeding onto trigger {@link ItemStack#useOn} for the current hand.
         * Only use if returning a different value on the opposing logical side, to prevent double-swinging.
         */
        static InteractionResult succeedAndSwingArmOneSide()
        {
            return InteractionResult.SUCCESS;
        }

        /**
         * Equivalent to {@link BlockUse#succeedAndSwingArmOneSide BlockUse.succeedAndSwingArmOneSide},
         * but for returning a single value on both logical sides.
         */
        static InteractionResult succeedAndSwingArmBothSides(boolean clientSide)
        {
            return InteractionResult.sidedSuccess(clientSide);
        }

        /**
         * Counts the call as a success without swinging the player's arm.
         * Server: triggers the {@link CriteriaTriggers#ITEM_USED_ON_BLOCK ITEM_USED_ON_BLOCK} advancement trigger,
         * and prevents the game from proceeding onto trigger {@link ItemStack#useOn} for the current hand.
         * Client: prevents the next hand from being checked for action,
         * and prevents the game from proceeding onto trigger {@link ItemStack#useOn} for the current hand.
         */
        static InteractionResult succeedNoArmSwing()
        {
            return InteractionResult.CONSUME;
        }

        /**
         * Counts the call as a miss, with no action taken and the result ignored.
         * Client: lets the client check the next hand for action.
         */
        static InteractionResult noActionTaken()
        {
            return InteractionResult.PASS;
        }
    }

    /**
     * Specifically for {@link Item#interactLivingEntity Item.interactLivingEntity}
     */
    @ApiStatus.NonExtendable
    interface ItemInteractLivingEntity
    {
        /**
         * Counts the call as a success and swings the player's arm on both sides.
         * Server: additionally fires the {@link net.minecraftforge.event.entity.player.PlayerDestroyItemEvent} if the held stack is consumed in
         * the call, triggers the {@link CriteriaTriggers#PLAYER_INTERACTED_WITH_ENTITY CriteriaTriggers.PLAYER_INTERACTED_WITH_ENTITY} advancement
         * trigger, and sends the {@link GameEvent#ENTITY_INTERACT} game event.
         * Client: additionally prevents the next hand from being checked for action, and prevents {@link Item#use} from being called.
         * Only use if returning a different value on the opposing logical side, to prevent double-swinging.
         */
        static InteractionResult succeedAndSwingArmOneSide()
        {
            return InteractionResult.SUCCESS;
        }

        /**
         * Equivalent to {@link ItemInteractLivingEntity#succeedAndSwingArmOneSide},
         * but for returning a single value on both logical sides.
         */
        static InteractionResult succeedAndSwingArmBothSides(boolean clientSide)
        {
            return InteractionResult.sidedSuccess(clientSide);
        }

        /**
         * Equivalent to {@link ItemInteractLivingEntity#succeedAndSwingArmOneSide} except that the player's arm does not swing
         */
        static InteractionResult succeedNoArmSwing()
        {
            return InteractionResult.CONSUME;
        }

        /**
         * Use this if your function didn't take effect (either through not meeting the required conditions, or through failure)
         */
        static InteractionResult noActionTaken()
        {
            return InteractionResult.PASS;
        }
    }

    /**
     * Specifically for {@link Entity#interact Entity.interact}
     */
    @ApiStatus.NonExtendable
    interface EntityInteract
    {
        /**
         * Counts the call as a success and swings the player's arm on both sides.
         * Server: additionally fires the {@link net.minecraftforge.event.entity.player.PlayerDestroyItemEvent} if the held stack is consumed in
         * the call, and triggers the {@link CriteriaTriggers#PLAYER_INTERACTED_WITH_ENTITY CriteriaTriggers.PLAYER_INTERACTED_WITH_ENTITY} advancement trigger.
         * Client: additionally prevents the next hand from being checked for action, and prevents {@link Item#use} from being called.
         * Only use if returning a different value on the opposing logical side, to prevent double-swinging.
         */
        static InteractionResult succeedAndSwingArmOneSide()
        {
            return InteractionResult.SUCCESS;
        }

        /**
         * Equivalent to {@link EntityInteract#succeedAndSwingArmOneSide},
         * but for returning a single value on both logical sides.
         */
        static InteractionResult succeedAndSwingArmBothSides(boolean clientSide)
        {
            return InteractionResult.sidedSuccess(clientSide);
        }

        /**
         * Equivalent to {@link EntityInteract#succeedAndSwingArmOneSide} except that the player's arm does not swing
         */
        static InteractionResult succeedNoArmSwing()
        {
            return InteractionResult.CONSUME;
        }

        /**
         * Use this if your function didn't take effect (either through not meeting the required conditions, or through failure);
         * proceeds onto {@link Item#interactLivingEntity}.
         */
        static InteractionResult noActionTaken()
        {
            return InteractionResult.PASS;
        }
    }

    /**
     * Specifically for {@link Entity#interactAt Entity.interactAt}.
     * Almost completely identical to {@link EntityInteract}, with the single difference being that
     * an unsuccessful response forwards the call on to {@link Entity#interact Entity.interact}.
     * Refer to {@link EntityInteract} for responses not listed below.
     */
    @ApiStatus.NonExtendable
    interface EntityInteractAt
    {
        /**
         * Use this if there is no specific action to take; this pushes the game onto Entity.interact, so any further responses can be
         * referred to from {@link EntityInteract}. Note: this only forwards to Entity.interact on the client side, but still return
         * it on the server side for consistency.
         */
        static InteractionResult noActionTaken()
        {
            return InteractionResult.PASS;
        }
    }

    /**
     * Specifically for {@link Mob#interact(Player, InteractionHand) Mob.mobInteract}.
     * Technically a subsidiary of {@link Entity#interact(Player, InteractionHand) Entity.interact},
     * but contains an additional property if returning a successful response.
     */
    @ApiStatus.NonExtendable
    interface MobInteract
    {
        /**
         * Counts the call as a success and swings the player's arm on both sides.
         * Server: additionally fires the {@link net.minecraftforge.event.entity.player.PlayerDestroyItemEvent} if the held stack is consumed in
         * the call, triggers the {@link CriteriaTriggers#PLAYER_INTERACTED_WITH_ENTITY CriteriaTriggers.PLAYER_INTERACTED_WITH_ENTITY} advancement
         * trigger, and fires the {@link GameEvent#ENTITY_INTERACT} game event.
         * Client: additionally prevents the next hand from being checked for action, and prevents {@link Item#use} from being called.
         * Only use if returning a different value on the opposing logical side, to prevent double-swinging.
         */
        static InteractionResult succeedAndSwingArmOneSide()
        {
            return InteractionResult.SUCCESS;
        }

        /**
         * Equivalent to {@link MobInteract#succeedAndSwingArmOneSide},
         * but for returning a single value on both logical sides.
         */
        static InteractionResult succeedAndSwingArmBothSides(boolean clientSide)
        {
            return InteractionResult.sidedSuccess(clientSide);
        }

        /**
         * Equivalent to {@link MobInteract#succeedAndSwingArmOneSide} except that the player's arm does not swing
         */
        static InteractionResult succeedNoArmSwing()
        {
            return InteractionResult.CONSUME;
        }

        /**
         * Use this if your function didn't take effect (either through not meeting the required conditions, or through failure);
         * proceeds onto {@link Item#interactLivingEntity}.
         */
        static InteractionResult noActionTaken()
        {
            return InteractionResult.PASS;
        }
    }

    /**
     * Specifically for {@link BlockItem#place BlockItem.place}.
     * A subsidiary of {@link Item#useOn Item.useOn}.
     * Refer to {@link ItemUseOn} for responses, with the single exception of {@link BlockItemPlace#failAndCheckFood}.
     */
    @ApiStatus.NonExtendable
    interface BlockItemPlace
    {
        /**
         * Use this if the BlockItem failed to place, but it is also {@link Item#isEdible() edible};
         * the game will then proceed to check for eating actions.
         * For everything else, use {@link ItemUseOn}'s return options.
         */
        static InteractionResult failAndCheckFood()
        {
            return InteractionResult.FAIL;
        }
    }
}
