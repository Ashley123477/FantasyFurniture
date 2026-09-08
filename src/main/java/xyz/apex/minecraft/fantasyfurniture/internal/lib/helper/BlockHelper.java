package xyz.apex.minecraft.fantasyfurniture.internal.lib.helper;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.internal.mixin.AccessorBlock;
import xyz.apex.minecraft.fantasyfurniture.internal.mixin.InvokerBlock;

import java.util.function.Consumer;
import java.util.function.UnaryOperator;

@ApiStatus.NonExtendable
public interface BlockHelper
{
    /**
     * Fully rebuilds the block's StateDefinition and re-registers its default state.
     * Uses mixins instead of access transformers: Forge wants an AT line per block that
     * overrides createBlockStateDefinition, which cannot be added for all modded blocks.
     * BlockState init runs in the super constructor, so component states are not otherwise initialized.
     *
     * @param additionalProperties Registers extra component properties on the state-definition builder.
     * @param registerDefaultBlockState Remaps the default state before re-registration.
     */
    static void rebuildStateDefinition(Block block, Consumer<StateDefinition.Builder<Block, BlockState>> additionalProperties, UnaryOperator<BlockState> registerDefaultBlockState)
    {
        var builder = new StateDefinition.Builder<Block, BlockState>(block);
        ((InvokerBlock) block).InternalCore$createBlockStateDefinition(builder);
        additionalProperties.accept(builder);
        var stateDefinition = builder.create(Block::defaultBlockState, BlockState::new);
        ((AccessorBlock) block).InternalCore$setStateDefinition(stateDefinition);
        ((InvokerBlock) block).InternalCore$registerDefaultState(registerDefaultBlockState.apply(stateDefinition.any()));
    }
}
