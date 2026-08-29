package xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.builder;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.AbstractRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.entry.RecipeEntry;


/**
 * Recipe Builder implementation.
 * <p>
 * Used to build and register Recipe entries.
 *
 * @param <O> Type of Registrar.
 * @param <T> Type of Recipe [Entry].
 * @param <P> Type of Parent.
 */
public final class RecipeBuilder<O extends AbstractRegistrar<O>, T extends Recipe<?>, P> extends AbstractBuilder<O, P, RecipeSerializer<?>, RecipeSerializer<T>, RecipeBuilder<O, T, P>, RecipeEntry<T>>
{
    private final MapCodec<T> codec;
    private final StreamCodec<RegistryFriendlyByteBuf, T> streamCodec;

    @ApiStatus.Internal
    public RecipeBuilder(O registrar, P parent, String registrationName, MapCodec<T> codec, StreamCodec<RegistryFriendlyByteBuf, T> streamCodec)
    {
        super(registrar, parent, Registries.RECIPE_SERIALIZER, registrationName);

        this.codec = codec;
        this.streamCodec = streamCodec;

        registrar.simple(Registries.RECIPE_TYPE, registrationName(), this).register();
    }

    @Override
    protected RecipeEntry<T> createRegistryEntry()
    {
        return new RecipeEntry<>(registrar, registryKey);
    }

    @Override
    protected RecipeSerializer<T> createEntry()
    {
        return new RecipeSerializerImpl<>(codec, streamCodec);
    }

    @Override
    protected String getDescriptionId(RecipeEntry<T> entry)
    {
        return registryName().toLanguageKey("recipe_type");
    }

    private record RecipeSerializerImpl<T extends Recipe<?>>(
            MapCodec<T> codec,
            StreamCodec<RegistryFriendlyByteBuf, T> streamCodec
    ) implements RecipeSerializer<T>
    {
        @Override
        public MapCodec<T> codec()
        {
            return codec;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, T> streamCodec()
        {
            return streamCodec;
        }
    }
}
