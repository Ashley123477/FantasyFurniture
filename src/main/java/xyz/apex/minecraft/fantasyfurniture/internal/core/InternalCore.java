package xyz.apex.minecraft.fantasyfurniture.internal.core;

import com.google.errorprone.annotations.DoNotCall;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.MustBeInvokedByOverriders;
import org.jetbrains.annotations.Nullable;
import xyz.apex.minecraft.fantasyfurniture.internal.Services;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.PhysicalSide;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.entity.types.BlockEntityComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.component.block.types.BlockComponentTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.hook.CreativeModeTabHooks;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.hook.EntityHooks;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.hook.MenuHooks;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.hook.RendererHooks;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.multiblock.MultiBlockTypes;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.AbstractRegistrar;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.registry.factory.MenuFactory;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.resgen.ProviderTypes;

import java.util.function.Supplier;

/**
 * Internal core bootstrap for the embedded ApexCore-derived registry/component framework.
 * <p>
 * This is NOT a separate mod: it initialises the framework used by the
 * {@code fantasyfurniture}, {@code fantasyfurniture_nordic} and
 * {@code fantasyfurniture_complete} registry owners.
 */
@ApiStatus.NonExtendable
public interface InternalCore
{
    Logger LOGGER = LogManager.getLogger("FantasyFurniture");

    /**
     * Namespace used by the embedded framework for its own data keys (shared component types, shared block tags).
     */
    String ID = "fantasyfurniture";

    @ApiStatus.Internal InternalCore INSTANCE = Services.singleton(InternalCore.class);
    @ApiStatus.Internal CreativeModeTabHooks CREATIVE_MODE_TAB_HOOKS = Services.singleton(CreativeModeTabHooks.class);
    @ApiStatus.Internal EntityHooks ENTITY_HOOKS = Services.singleton(EntityHooks.class);
    @ApiStatus.Internal MenuHooks MENU_HOOKS = Services.singleton(MenuHooks.class);
    @ApiStatus.Internal RendererHooks RENDERER_HOOKS = Services.singleton(RendererHooks.class);

    @ApiStatus.Internal
    @MustBeInvokedByOverriders
    default void bootstrap()
    {
        Tags.bootstrap();
        BlockComponentTypes.bootstrap();
        BlockEntityComponentTypes.bootstrap();
        MultiBlockTypes.bootstrap();

        ProviderTypes.bootstrap();
    }

    @ApiStatus.Internal
    PhysicalSide physicalSide();

    @DoNotCall
    @ApiStatus.Internal
    void register(AbstractRegistrar<?> registrar);

    @ApiStatus.Internal
    SpawnEggItem createSpawnEgg(Supplier<? extends EntityType<? extends Mob>> entityType, int backgroundColor, int highlightColor, Item.Properties properties);

    @ApiStatus.Internal
    <T extends AbstractContainerMenu> MenuType<T> createMenuType(MenuFactory<T> menuFactory, Supplier<MenuType<T>> selfSupplier);

    @ApiStatus.Internal
    boolean isFakePlayer(@Nullable Entity entity);
}
