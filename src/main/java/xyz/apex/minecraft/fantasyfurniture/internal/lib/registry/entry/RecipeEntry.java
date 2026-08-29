package xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.entry;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.AbstractRegistrar;

public final class RecipeEntry<T extends Recipe<?>> extends BaseRegistryEntry<RecipeSerializer<T>> implements RecipeType<T>
{
    @ApiStatus.Internal
    public RecipeEntry(AbstractRegistrar<?> registrar, ResourceKey<RecipeSerializer<T>> registryKey)
    {
        super(registrar, registryKey);
    }

    public RegistryEntry<RecipeType<T>> asRecipeType()
    {
        return getSibling(Registries.RECIPE_TYPE);
    }

    public MapCodec<T> codec()
    {
        return value().codec();
    }

    public StreamCodec<RegistryFriendlyByteBuf, T> streamCodec()
    {
        return value().streamCodec();
    }

    public static <T extends Recipe<?>> RecipeEntry<T> cast(RegistryEntry<?> registryEntry)
    {
        return RegistryEntry.cast(RecipeEntry.class, registryEntry);
    }
}
