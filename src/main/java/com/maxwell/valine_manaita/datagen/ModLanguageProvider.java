package com.maxwell.valine_manaita.datagen;

import com.maxwell.valine_manaita.ValineEnum;
import com.maxwell.valine_manaita.ValineManaita;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;

public class ModLanguageProvider extends LanguageProvider {
    private final String locale;

    public ModLanguageProvider(PackOutput output, String locale) {
        super(output, ValineManaita.MODID, locale);
        this.locale = locale;
    }

    @Override
    protected void addTranslations() {
        for (ValineEnum tier : ValineEnum.values()) {
            String itemName = tier.getName() + "_manaita";
            String blockName = tier.getName() + "_table";
            String prettyName = tier.name().replace("TIER_", "Tier ").replace("_", " ");
            if (locale.equals("en_us")) {
                add("item." + ValineManaita.MODID + "." + itemName, "Valine^3g Manaita (" + prettyName + ")");
                add("block." + ValineManaita.MODID + "." + blockName, "Valine^3g Table (" + prettyName + ")");
            } else if (locale.equals("ja_jp")) {
                add("item." + ValineManaita.MODID + "." + itemName, "Valine^3gのまな板 (" + prettyName + ")");
                add("block." + ValineManaita.MODID + "." + blockName, "Valine^3gの作業台 (" + prettyName + ")");
            }
        }
        add("creativetab.valine_tab", "ValineMTK");
        add("block.valine_manaita.crafting_table", "Valine Crafting");
    }
}