package xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.builder;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import xyz.apex.minecraft.fantasyfurniture.internal.neoforge.core.ModEvents;
import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.internal.core.InternalCore;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.PhysicalSide;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.AbstractRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.entry.MenuEntry;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.factory.MenuFactory;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.factory.ScreenFactory;

import java.util.function.Supplier;

/**
 * MenuType Builder implementation.
 * <p>
 * Used to build and register MenuType entries.
 *
 * @param <O> Type of Registrar.
 * @param <M> Type of Menu [Entry].
 * @param <S> Type of Screen.
 * @param <P> Type of Parent.
 */
public final class MenuBuilder<O extends AbstractRegistrar<O>, M extends AbstractContainerMenu, S extends Screen & MenuAccess<M>, P> extends AbstractBuilder<O, P, MenuType<?>, MenuType<M>, MenuBuilder<O, M, S, P>, MenuEntry<M>>
{
    private final MenuFactory<M> menuFactory;
    private final Supplier<Supplier<ScreenFactory<M, S>>> screenFactory;

    @ApiStatus.Internal
    public MenuBuilder(O registrar, P parent, String registrationName, MenuFactory<M> menuFactory, Supplier<Supplier<ScreenFactory<M, S>>> screenFactory)
    {
        super(registrar, parent, Registries.MENU, registrationName);

        this.menuFactory = menuFactory;
        this.screenFactory = screenFactory;
    }

    @Override
    protected void onRegister(MenuType<M> entry)
    {
        PhysicalSide.CLIENT.runWhenOn(() -> () -> ModEvents.active().addListener(RegisterMenuScreensEvent.class, event -> event.register(entry, screenFactory.get().get())));
    }

    @Override
    protected MenuEntry<M> createRegistryEntry()
    {
        return new MenuEntry<>(registrar, registryKey);
    }

    @Override
    protected MenuType<M> createEntry()
    {
        return InternalCore.INSTANCE.createMenuType(menuFactory, asSupplier());
    }

    @Override
    protected String getDescriptionId(MenuEntry<M> entry)
    {
        return registryName().toLanguageKey("menu_type");
    }
}
