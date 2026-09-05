package xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.DyedItemColor;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;
import xyz.apex.minecraft.fantasyfurniture.internal.core.InternalCore;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BaseBlockComponent;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentHolder;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.BlockComponentType;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.multiblock.MultiBlockComponent;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.multiblock.MultiBlockType;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

/**
 * Stores a dye color on the block state, like the historical "dyeable"
 * furniture. The color is persisted in the state, inherited from the placing
 * item (or the block being targeted), and applied to dye interactions on the
 * whole multiblock and to both halves of a door.
 * <p>
 * The dye color of cloned (popped) items is persisted through the vanilla
 * {@link DataComponents#DYED_COLOR} data component, which stores the
 * {@link DyeColor} id in its rgb value.
 */
public final class DyeColorBlockComponent extends BaseBlockComponent
{
    public static final BlockComponentType<DyeColorBlockComponent> COMPONENT_TYPE = BlockComponentType.register(InternalCore.ID, "dye_color", DyeColorBlockComponent::new);

    public static final EnumProperty<DyeColor> DYE_COLOR = EnumProperty.create("dye_color", DyeColor.class);

    public static final String TRANSLATION_KEY_PREFIX = "text.dyeable.";

    private DyeColor defaultDyeColor = DyeColor.WHITE;

    private DyeColorBlockComponent(BlockComponentHolder componentHolder)
    {
        super(componentHolder);
    }

    /**
     * Sets the dye color used by the default block state of this component's block.
     * Must be called during block registration, before the state definition is built.
     */
    public DyeColorBlockComponent withDefaultDyeColor(DyeColor defaultDyeColor)
    {
        if(isRegistered())
            throw new IllegalStateException("Can only change the default dye color during registration");

        this.defaultDyeColor = defaultDyeColor;
        return this;
    }

    @Override
    public BlockState registerDefaultBlockState(BlockState defaultBlockState)
    {
        return defaultBlockState.setValue(DYE_COLOR, defaultDyeColor);
    }

    @Override
    public void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder)
    {
        builder.add(DYE_COLOR);
    }

    /**
     * Returns true if the given state carries a dye color property.
     */
    public static boolean hasDyeColor(BlockState blockState)
    {
        return blockState.getBlock().getStateDefinition().getProperty(DYE_COLOR.getName()) != null;
    }

    /**
     * Returns the dye color of the given state, or null if the state carries no dye color.
     */
    @Nullable
    public static DyeColor getDyeColor(BlockState blockState)
    {
        return !hasDyeColor(blockState) ? null : blockState.getValue(DYE_COLOR);
    }

    @Override
    public BlockState getStateForPlacement(BlockState placementBlockState, BlockPlaceContext context)
    {
        var level = context.getLevel();
        var targetState = level.getBlockState(context.getClickedPos());

        var dyeColor = (targetState.getBlock() == getGameObject() && hasDyeColor(targetState)
                        ? Optional.of(targetState.getValue(DYE_COLOR))
                        : dyeFromItem(context.getItemInHand()))
                .orElse(defaultDyeColor);

        return placementBlockState.setValue(DYE_COLOR, dyeColor);
    }

    @Override
    public InteractionResult use(BlockState blockState, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit)
    {
        var stack = player.getItemInHand(hand);

        var dyeColor = DyeColor.getColor(stack);

        if(dyeColor == null)
            return InteractionResult.PASS;

        var changed = setDyeColor(level, pos, blockState, dyeColor);

        if(changed)
        {
            if(!player.getAbilities().instabuild)
                stack.shrink(1);

            if(level.isClientSide)
                player.swing(hand);

            return InteractionResult.sidedSuccess(level.isClientSide);
        }

        return InteractionResult.PASS;
    }

    /**
     * Sets the dye color of the block at the given position and of all of its
     * multiblock members (which includes both halves of a two-tall door).
     * Returns true if any state was changed.
     */
    public boolean setDyeColor(Level level, BlockPos pos, BlockState blockState, DyeColor dyeColor)
    {
        if(!hasDyeColor(blockState) || blockState.getValue(DYE_COLOR) == dyeColor)
            return false;

        var changed = false;

        for(var memberPos : memberPositions(pos, blockState))
        {
            var memberState = level.getBlockState(memberPos);

            if(!hasDyeColor(memberState) || memberState.getValue(DYE_COLOR) == dyeColor)
                continue;

            level.setBlock(memberPos, memberState.setValue(DYE_COLOR, dyeColor), 3);
            changed = true;
        }

        return changed;
    }

    /**
     * Returns the world positions of the block at the given position and of
     * all of its multiblock members.
     */
    private Set<BlockPos> memberPositions(BlockPos pos, BlockState blockState)
    {
        if(getComponentHolder().hasComponent(BlockComponentTypes.MULTI_BLOCK))
        {
            var multiBlockType = getComponentHolder().getComponent(BlockComponentTypes.MULTI_BLOCK).getMultiBlockType();
            var root = MultiBlockComponent.rootPosition(multiBlockType, pos, blockState);
            var positions = new LinkedHashSet<BlockPos>();

            for(var local : multiBlockType.getLocalPositions())
                positions.add(root.offset(MultiBlockComponent.correctedLocalPosition(multiBlockType, local, blockState)));

            return positions;
        }

        return Set.of(pos);
    }

    /**
     * Uses the same vanilla/NeoForge dye resolution as the interaction path.
     */
    public static boolean isDye(ItemStack stack)
    {
        return DyeColor.getColor(stack) != null;
    }

    /**
     * Returns the dye color stored on the given item stack, if any.
     */
    public static Optional<DyeColor> dyeFromItem(ItemStack stack)
    {
        var dyedColor = stack.get(DataComponents.DYED_COLOR);

        if(dyedColor == null)
            return Optional.empty();

        return Optional.of(DyeColor.byId(dyedColor.rgb()));
    }

    /**
     * Returns the dye color stored on the given item stack, or the given default value.
     */
    public static DyeColor dyeFromItemOr(ItemStack stack, DyeColor defaultValue)
    {
        return dyeFromItem(stack).orElse(defaultValue);
    }

    /**
     * Stores the dye color of the given block state on the given item stack,
     * like the historical item NBT persistence, using the vanilla dyed color
     * data component. Returns the updated stack.
     */
    public static ItemStack applyToItem(BlockState blockState, ItemStack stack)
    {
        if(!hasDyeColor(blockState))
            return stack;

        stack.set(DataComponents.DYED_COLOR, new DyedItemColor(blockState.getValue(DYE_COLOR).getId(), false));
        return stack;
    }

    /**
     * Returns the tint color of the given dye color: black dyes tint with
     * 0x212121 (matching the historical behavior, since black's texture
     * diffuse color is pure black), every other dye uses its texture
     * diffuse color.
     */
    public static int tintFromDyeColor(DyeColor dyeColor)
    {
        return dyeColor == DyeColor.BLACK ? 0x212121 : dyeColor.getTextureDiffuseColor();
    }

    /**
     * Returns a tooltip line for dyeable blocks, like the historical
     * "Right click with a dye to change color" hint.
     */
    public static MutableComponent getDyeableComponent(Block block)
    {
        return Component.translatable(TRANSLATION_KEY_PREFIX + block.getDescriptionId()).withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC);
    }

    /**
     * Appends the dye color name to the tooltip of a cloned, dyed item.
     */
    public static void appendDyeHoverText(ItemStack stack, List<Component> tooltip)
    {
        dyeFromItem(stack).ifPresent(color -> tooltip.add(Component.translatable("item.minecraft." + color.getName() + "_dye").withStyle(ChatFormatting.GRAY)));
    }
}
