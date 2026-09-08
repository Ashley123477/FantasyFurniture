package xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.builder;

import net.minecraft.world.flag.FeatureFlag;
import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.AbstractRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.entry.RegistryEntry;

/**
 * Base interface for all feature element Builders.
 */
public interface FeaturedBuilder<O extends AbstractRegistrar<O>, P, T, R extends T, B extends FeaturedBuilder<O, P, T, R, B, E>, E extends RegistryEntry<R>> extends Builder<O, P, T, R, B, E>
{
    /**
     * Used to mark entry as requiring the given {@linkplain FeatureFlag feature flags}.
     */
    @ApiStatus.NonExtendable
    B requiredFeatures(FeatureFlag... requiredFeatures);
}
