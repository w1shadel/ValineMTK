package com.maxwell.valine_manaita.datagen;

import com.maxwell.valine_manaita.ValineManaita;
import com.maxwell.valine_manaita.init.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, ValineManaita.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        generateManaita(ModItems.VALINE_TIER1);
        generateManaita(ModItems.VALINE_TIER2);
        generateManaita(ModItems.VALINE_TIER3);
        generateManaita(ModItems.VALINE_GOD);
        generateManaita(ModItems.VALINE_ULTRA);
        generateManaita(ModItems.VALINE_HYPER);
        generateManaita(ModItems.VALINE_GIGA);
        generateManaita(ModItems.VALINE_TERA);
        generateManaita(ModItems.VALINE_OMEGA);
        generateManaita(ModItems.VALINE_HYPER_TERA);
        generateManaita(ModItems.VALINE_INFINITY);
    }

    private void generateManaita(RegistryObject<Item> item) {
        simpleItem(item);
    }

    private ItemModelBuilder simpleItem(RegistryObject<Item> item) {
        return withExistingParent(item.getId().getPath(),
                new ResourceLocation("item/generated"))
                .texture("layer0",
                        new ResourceLocation(ValineManaita.MODID, "item/" + item.getId().getPath()));
    }
}