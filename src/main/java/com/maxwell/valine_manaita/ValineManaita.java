package com.maxwell.valine_manaita;

import com.maxwell.valine_manaita.config.ValineConfig;
import com.maxwell.valine_manaita.init.ModBlocks;
import com.maxwell.valine_manaita.init.ModItems;
import com.maxwell.valine_manaita.init.ModMenus;
import com.maxwell.valine_manaita.init.ModTabs;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(ValineManaita.MODID)
public class ValineManaita {
    public static final String MODID = "valine_manaita";

    public ValineManaita(FMLJavaModLoadingContext context) {
        IEventBus modEventBus = context.getModEventBus();
        ModItems.register(modEventBus);
        ModMenus.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, ValineConfig.COMMON_SPEC);
        ModTabs.register(modEventBus);
    }
}
