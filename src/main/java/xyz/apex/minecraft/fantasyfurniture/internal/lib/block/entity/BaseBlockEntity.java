package xyz.apex.minecraft.fantasyfurniture.internal.lib.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class BaseBlockEntity extends BlockEntity
{
    private static final String NBT_NETWORK_MARKER = "__FF_INTERNAL_NETWORK_MARKER__";

    public BaseBlockEntity(BlockEntityType<?> blockEntityType, BlockPos pos, BlockState blockState)
    {
        super(blockEntityType, pos, blockState);
    }

    protected void deserializeFrom(CompoundTag tag, boolean fromNetwork, HolderLookup.Provider registries)
    {
    }

    protected void serializeInto(CompoundTag tag, boolean forNetwork, HolderLookup.Provider registries)
    {
    }

    @Override
    protected final void loadAdditional(CompoundTag tag, HolderLookup.Provider registries)
    {
        // loaded from network?
        var fromNetwork = tag.contains(NBT_NETWORK_MARKER, Tag.TAG_BYTE) && tag.getBoolean(NBT_NETWORK_MARKER);

        // should not be visible to inheritors
        if(tag.contains(NBT_NETWORK_MARKER))
            tag.remove(NBT_NETWORK_MARKER);

        super.loadAdditional(tag, registries);

        // deserialize after super has handled everything
        // to stop inheritors from potentially modifying data
        deserializeFrom(tag, fromNetwork, registries);
    }

    @Override
    protected final void saveAdditional(CompoundTag tag, HolderLookup.Provider registries)
    {
        // serialize before super writes any data
        // to stop inheritors from potentially modifying data
        serializeInto(tag, false, registries);

        super.saveAdditional(tag, registries);
    }

    @Override
    public final Packet<ClientGamePacketListener> getUpdatePacket()
    {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public final CompoundTag getUpdateTag(HolderLookup.Provider registries)
    {
        var tag = new CompoundTag();
        serializeInto(tag, true, registries);
        // add network marker
        tag.putBoolean(NBT_NETWORK_MARKER, true);
        return tag;
    }

    @Override // finalize, we dont want to accidentally override this
    public final BlockEntityType<?> getType()
    {
        return super.getType();
    }
}
