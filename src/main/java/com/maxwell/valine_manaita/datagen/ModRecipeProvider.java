package com.maxwell.valine_manaita.datagen;

import com.maxwell.valine_manaita.init.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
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
        // 2. 最初のティア (Tier 1) のレシピ
        // ここだけは「下位ティア」がないので、手動で定義します。
        // 例: 紫の染料8個 + ベースModのダイヤまな板1個
        // 親Modのアイテムを取得 (IDは仮定です。実際のものに合わせてください)
        Item baseManaita = ForgeRegistries.ITEMS.getValue(new ResourceLocation("manaitamtk", "manaita_diamond"));
        // 見つからない場合(開発環境に親Modがない場合)のフォールバックとしてダイヤモンドを使用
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
        // 3. ループ処理で「9個固めるレシピ」を自動生成 (Tier 2 ～ Infinity)
        for (int i = 1; i < manaitaList.size(); i++) {
            RegistryObject<Item> currentTier = manaitaList.get(i);     // 作るもの (上位)
            RegistryObject<Item> previousTier = manaitaList.get(i - 1); // 素材 (下位)
            ShapedRecipeBuilder.shaped(RecipeCategory.MISC, currentTier.get())
                    .pattern("###")
                    .pattern("###")
                    .pattern("###")
                    .define('#', previousTier.get())
                    .unlockedBy("has_previous_tier", has(previousTier.get()))
                    .save(consumer);
            // もし「1個を分解して9個に戻す」レシピも欲しい場合は、以下をコメントアウト解除してください
            /*
            ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, previousTier.get(), 9)
                    .requires(currentTier.get())
                    .unlockedBy("has_current_tier", has(currentTier.get()))
                    .save(consumer, new ResourceLocation(ValineManaita.MODID, previousTier.getId().getPath() + "_from_" + currentTier.getId().getPath()));
            */
        }
    }
}