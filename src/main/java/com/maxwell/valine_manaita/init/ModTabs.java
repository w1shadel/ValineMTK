package com.maxwell.valine_manaita.init;

import com.maxwell.valine_manaita.ValineManaita;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ValineManaita.MODID);
    public static final RegistryObject<CreativeModeTab> VALINE_TAB = CREATIVE_MODE_TABS.register("valine_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.VALINE_TIER1.get()))
                    .title(Component.translatable("creativetab.valine_tab"))
                    .displayItems((itemDisplayParameters, output) -> {
                        for (RegistryObject<Item> item : ModItems.ITEMS.getEntries()) {
                            output.accept(item.get());
                        }
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}