package com.maxwell.valine_manaita.datagen;

import com.maxwell.valine_manaita.init.ModBlocks;
import com.maxwell.valine_manaita.init.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.crafting.conditions.IConditionBuilder;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;
import java.util.function.Consumer;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public ModRecipeProvider(PackOutput output) {
        super(output);
    }

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> consumer) {
        // 1. ティアの順番通りにリスト化
        List<RegistryObject<Item>> manaitaList = List.of(
                ModItems.VALINE_TIER1,
                ModItems.VALINE_TIER2,
                ModItems.VALINE_TIER3,
                ModItems.VALINE_GOD,
                ModItems.VALINE_ULTRA,
                ModItems.VALINE_HYPER,
                ModItems.VALINE_GIGA,
                ModItems.VALINE_TERA,
                ModItems.VALINE_OMEGA,
                ModItems.VALINE_HYPER_TERA,
                ModItems.VALINE_INFINITY
        );
        Item baseManaita = ForgeRegistries.ITEMS.getValue(new ResourceLocation("manaitamtk", "zikokenziyoku"));
        if (baseManaita == null || baseManaita == Items.AIR) {
            baseManaita = Items.DIAMOND;
        }
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.VALINE_TIER1.get())
                .pattern("PPP")
                .pattern("PMP")
                .pattern("PPP")
                .define('P', Items.PURPLE_DYE)
                .define('M', baseManaita)
                .unlockedBy("has_base_manaita", has(baseManaita))
                .save(consumer);
        for (int i = 1; i < manaitaList.size(); i++) {
            RegistryObject<Item> currentTier = manaitaList.get(i);
            RegistryObject<Item> previousTier = manaitaList.get(i - 1);
            ShapedRecipeBuilder.shaped(RecipeCategory.MISC, currentTier.get())
                    .pattern("###")
                    .pattern("###")
                    .pattern("###")
                    .define('#', previousTier.get())
                    .unlockedBy("has_previous_tier", has(previousTier.get()))
                    .save(consumer);
        }
        List<RegistryObject<Block>> tableList = List.of(
                ModBlocks.TIER1_TABLE,
                ModBlocks.TIER2_TABLE,
                ModBlocks.TIER3_TABLE,
                ModBlocks.GOD_TABLE,
                ModBlocks.ULTRA_TABLE,
                ModBlocks.HYPER_TABLE,
                ModBlocks.GIGA_TABLE,
                ModBlocks.TERA_TABLE,
                ModBlocks.OMEGA_TABLE,
                ModBlocks.HYPER_TERA_TABLE,
                ModBlocks.INFINITY_TABLE
        );
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModBlocks.TIER1_TABLE.get())
                .requires(ModItems.VALINE_TIER1.get())
                .requires(Items.CRAFTING_TABLE)
                .unlockedBy("has_tier1_manaita", has(ModItems.VALINE_TIER1.get()))
                .save(consumer);
        for (int i = 1; i < tableList.size(); i++) {
            RegistryObject<Block> currentTable = tableList.get(i);
            RegistryObject<Block> previousTable = tableList.get(i - 1);
            ShapedRecipeBuilder.shaped(RecipeCategory.MISC, currentTable.get())
                    .pattern("###")
                    .pattern("###")
                    .pattern("###")
                    .define('#', previousTable.get())
                    .unlockedBy("has_previous_table", has(previousTable.get()))
                    .save(consumer);
        }
    }
}