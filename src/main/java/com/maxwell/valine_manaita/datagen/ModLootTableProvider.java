package com.maxwell.valine_manaita.datagen;

import com.maxwell.valine_manaita.init.ModBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;
import java.util.Set;

public class ModLootTableProvider {
    public static LootTableProvider create(PackOutput output) {
        return new LootTableProvider(output, Set.of(), List.of(
                new LootTableProvider.SubProviderEntry(ModBlockLootTables::new, LootContextParamSets.BLOCK)
        ));
    }

    public static class ModBlockLootTables extends BlockLootSubProvider {
        public ModBlockLootTables() {
            super(Set.of(), FeatureFlags.REGISTRY.allFlags());
        }

        @Override
        protected void generate() {
            this.dropSelf(ModBlocks.TIER1_TABLE.get());
            this.dropSelf(ModBlocks.TIER2_TABLE.get());
            this.dropSelf(ModBlocks.TIER3_TABLE.get());
            this.dropSelf(ModBlocks.GOD_TABLE.get());
            this.dropSelf(ModBlocks.ULTRA_TABLE.get());
            this.dropSelf(ModBlocks.HYPER_TABLE.get());
            this.dropSelf(ModBlocks.GIGA_TABLE.get());
            this.dropSelf(ModBlocks.TERA_TABLE.get());
            this.dropSelf(ModBlocks.OMEGA_TABLE.get());
            this.dropSelf(ModBlocks.HYPER_TERA_TABLE.get());
            this.dropSelf(ModBlocks.INFINITY_TABLE.get());
        }

        @Override
        protected Iterable<Block> getKnownBlocks() {
            return ModBlocks.BLOCKS.getEntries().stream().map(RegistryObject::get)::iterator;
        }
    }
}