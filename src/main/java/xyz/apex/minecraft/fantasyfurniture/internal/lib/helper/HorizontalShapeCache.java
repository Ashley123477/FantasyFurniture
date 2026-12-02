package xyz.apex.minecraft.fantasyfurniture.internal.lib.helper;

import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.shapes.VoxelShape;

/** Reuse immutable rotations during state-cache rebuilds, including server joining. */
final class HorizontalShapeCache {
    private static final LoadingCache<VoxelShape, ConcurrentMap<Direction, VoxelShape>> SHAPES =
            CacheBuilder.newBuilder().weakKeys().maximumSize(512).build(new CacheLoader<>() {
                @Override
                public ConcurrentMap<Direction, VoxelShape> load(VoxelShape shape) {
                    return new ConcurrentHashMap<>();
                }
            });

    private HorizontalShapeCache() {}

    static VoxelShape get(VoxelShape source, Direction facing) {
        // Weak keys use identity, so geometrically similar shapes cannot share a
        // rotation accidentally. The size bound also limits dynamic-shape callers.
        return SHAPES.getUnchecked(source).computeIfAbsent(facing,
                side -> VoxelShapeHelper.rotate(source, box -> VoxelShapeHelper.rotateHorizontal(box, side)));
    }
}
