package com.Maxwell.valine_manaita;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(ValineManaita.MODID)
public class ValineManaita
{
    // Define mod id in a common place for everything to reference
    public static final String MODID = "valine_manaita";
    public ValineManaita(FMLJavaModLoadingContext context)
    {
        IEventBus modEventBus = context.getModEventBus();
    }
}
