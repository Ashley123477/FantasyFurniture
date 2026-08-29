package xyz.apex.minecraft.fantasyfurniture.internal.neoforge.lib.hook;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.neoforge.common.CreativeModeTabRegistry;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import org.jetbrains.annotations.ApiStatus;
import xyz.apex.minecraft.fantasyfurniture.internal.lib.hook.CreativeModeTabHooks;
import xyz.apex.minecraft.fantasyfurniture.internal.neoforge.core.ModEvents;

import java.util.function.Consumer;

@ApiStatus.Internal
public final class CreativeModeTabHooksImpl implements CreativeModeTabHooks
{
    @Override
    public CreativeModeTab.Builder createNewBuilder()
    {
        return CreativeModeTab.builder();
    }

    @Override
    public void modify(ResourceKey<CreativeModeTab> creativeModeTab, Consumer<CreativeModeTab.Output> modifier)
    {
        ModEvents.active().addListener(BuildCreativeModeTabContentsEvent.class,event -> {
            if(event.getTab() != CreativeModeTabRegistry.getTab(creativeModeTab.location()))
                return;
            modifier.accept(event);
        });
    }
}
