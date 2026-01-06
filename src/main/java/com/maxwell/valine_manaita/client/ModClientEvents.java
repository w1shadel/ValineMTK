package com.maxwell.valine_manaita.client;

import com.maxwell.valine_manaita.ValineManaita;
import com.maxwell.valine_manaita.client.gui.ValineCraftingScreen;
import com.maxwell.valine_manaita.init.ModBlocks;
import com.maxwell.valine_manaita.init.ModMenus;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(modid = ValineManaita.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ModClientEvents {
    @SubscribeEvent
    public static void clientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            MenuScreens.register(ModMenus.VALINE_CRAFTING.get(), ValineCraftingScreen::new);
        });
        event.enqueueWork(() -> {
            RenderType renderType = RenderType.cutout();
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.TIER1_TABLE.get(), renderType);
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.TIER2_TABLE.get(), renderType);
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.TIER3_TABLE.get(), renderType);
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.GOD_TABLE.get(), renderType);
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.ULTRA_TABLE.get(), renderType);
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.HYPER_TABLE.get(), renderType);
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.GIGA_TABLE.get(), renderType);
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.TERA_TABLE.get(), renderType);
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.OMEGA_TABLE.get(), RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.HYPER_TERA_TABLE.get(), RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.INFINITY_TABLE.get(), RenderType.translucent());
        });
    }
}