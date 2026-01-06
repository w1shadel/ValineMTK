package com.maxwell.valine_manaita.item.material;

import com.maxwell.valine_manaita.ValineEnum;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;

public class ValineToolTier implements Tier {
    private final ValineEnum valineEnum;

    public ValineToolTier(ValineEnum valineEnum) {
        this.valineEnum = valineEnum;
    }

    @Override
    public int getUses() {
        if (valineEnum.getPower() >= 27) return Integer.MAX_VALUE;
        return (int) Math.pow(3, valineEnum.getPower()) * 10;
    }

    @Override
    public float getSpeed() {
        return (float) valineEnum.getPower() * 5.0F;
    }

    @Override
    public float getAttackDamageBonus() {
        return (float) Math.pow(3, Math.min(valineEnum.getPower(), 10));
    }

    @Override
    public int getLevel() {
        return valineEnum.getPower();
    }

    @Override
    public int getEnchantmentValue() {
        return 50;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return Ingredient.EMPTY;
    }
}