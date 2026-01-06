package com.maxwell.valine_manaita.datagen;

import com.maxwell.valine_manaita.ValineManaita;
import com.maxwell.valine_manaita.init.ModBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, ValineManaita.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        generateTable(ModBlocks.TIER1_TABLE);
        generateTable(ModBlocks.TIER2_TABLE);
        generateTable(ModBlocks.TIER3_TABLE);
        generateTable(ModBlocks.GOD_TABLE);
        generateTable(ModBlocks.ULTRA_TABLE);
        generateTable(ModBlocks.HYPER_TABLE);
        generateTable(ModBlocks.GIGA_TABLE);
        generateTable(ModBlocks.TERA_TABLE);
        generateTable(ModBlocks.OMEGA_TABLE);
        generateTable(ModBlocks.HYPER_TERA_TABLE);
        generateTable(ModBlocks.INFINITY_TABLE);
    }

    private void generateTable(RegistryObject<Block> block) {
        simpleBlockWithItem(block.get(), cubeAll(block.get()));
    }
}