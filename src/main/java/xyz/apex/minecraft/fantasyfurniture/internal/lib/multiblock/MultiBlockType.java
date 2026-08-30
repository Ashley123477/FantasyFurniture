package xyz.apex.minecraft.fantasyfurniture.internal.lib.multiblock;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

import java.util.Collection;
import java.util.List;

public final class MultiBlockType
{
    private static final Map<Integer, IntegerProperty> BLOCK_STATE_PROPERTIES = new ConcurrentHashMap<>();

    private final List<BlockPos> localPositions;
    private final boolean renderAtOriginOnly;
    private final boolean modelFrame;

    private MultiBlockType(List<String[]> pattern, boolean renderAtOriginOnly, boolean modelFrame)
    {
        this.renderAtOriginOnly = renderAtOriginOnly;
        this.modelFrame = modelFrame;

        var positions = Sets.<BlockPos>newHashSet();

        for(var y = 0; y < pattern.size(); y++)
        {
            var aisle = pattern.get(y);

            for(var x = 0; x < aisle.length; x++)
            {
                var str = aisle[x];

                for(var z = 0; z < str.length(); z++)
                {
                    var c = str.charAt(z);

                    if(!Character.isWhitespace(c))
                        positions.add(new BlockPos(x, y, z));
                }
            }
        }

        localPositions = ImmutableList.copyOf(positions);
    }

    private MultiBlockType(Collection<BlockPos> positions, boolean renderAtOriginOnly, boolean modelFrame)
    {
        this.renderAtOriginOnly = renderAtOriginOnly;
        this.modelFrame = modelFrame;
        this.localPositions = ImmutableList.copyOf(positions);
    }

    public boolean renderAtOriginOnly()
    {
        return renderAtOriginOnly;
    }

    /**
     * {@code true} when the pattern's canonical frame is the model frame, i.e. the geometry
     * and blockstate rotation used for {@code facing = NORTH} (no rotation). The default is
     * {@code false}, preserving the historical local-position rotation table. See
     * {@link MultiBlockComponent#rotateLocalPosition(MultiBlockType, BlockPos, Direction)}.
     */
    public boolean isModelFrame()
    {
        return modelFrame;
    }

    public List<BlockPos> getLocalPositions()
    {
        return localPositions;
    }

    public int size()
    {
        return localPositions.size();
    }

    public IntegerProperty getProperty()
    {
        // The property's max value is the last valid local-position index (size - 1).
        // Passing the size itself would create a phantom block state whose index is
        // out of range for {@link #getLocalPositions()}, which crashes any consumer
        // that maps a state to a position (e.g. shape computation during registry bake).
        return property(localPositions.size() - 1);
    }

    public static Builder builder()
    {
        return new Builder();
    }

    public static IntegerProperty property(int max)
    {
        return BLOCK_STATE_PROPERTIES.computeIfAbsent(max, $ -> IntegerProperty.create("multi_block_index", 0, $));
    }

    public static final class Builder
    {
        private final List<String[]> pattern = Lists.newArrayList();
        private List<BlockPos> positions = null;
        private boolean renderAtOriginOnly = false;
        private boolean modelFrame = false;

        private Builder()
        {
        }

        public Builder with(String... aisle)
        {
            pattern.add(aisle);
            return this;
        }

        /**
         * Defines the pattern's local positions explicitly, in index order. Unlike the row
         * based {@link #with(String...)} form this supports arbitrary offsets (including
         * negative coordinates), which is required by models whose geometry extends behind
         * the pattern root in the canonical (north-facing) model frame.
         */
        public Builder withPositions(BlockPos firstPosition, BlockPos... positions)
        {
            if(this.positions == null)
                this.positions = Lists.newArrayList();

            this.positions.add(firstPosition);
            this.positions.addAll(List.of(positions));
            return this;
        }

        public Builder renderAtOriginOnly()
        {
            renderAtOriginOnly = true;
            return this;
        }

        /**
         * Marks the pattern as defined in the model frame (see {@link MultiBlockType#isModelFrame()}).
         */
        public Builder modelFrame()
        {
            modelFrame = true;
            return this;
        }

        public MultiBlockType build()
        {
            if(positions != null)
                return new MultiBlockType(positions, renderAtOriginOnly, modelFrame);

            return new MultiBlockType(pattern, renderAtOriginOnly, modelFrame);
        }
    }
}