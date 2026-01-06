package com.maxwell.valine_manaita;

public enum ValineEnum {
    TIER_1(3, "valine_tier1", false),
    TIER_2(6, "valine_tier2", false),
    TIER_3(9, "valine_tier3", false),
    TIER_GOD(12, "valine_god", false),
    TIER_ULTRA(15, "valine_ultra", false),
    TIER_HYPER(18, "valine_hyper", false),
    TIER_GIGA(21, "valine_giga", false),
    TIER_TERA(24, "valine_tera", false),
    TIER_OMEGA(27, "valine_omega", true),
    TIER_HYPER_TERA(30, "valine_hyper_tera", true),
    TIER_INFINITY(10000, "valine_infinite", true);
    private final int power;
    private final String name;
    private final boolean hasSpecialEffect;

    ValineEnum(int power, String name, boolean hasSpecialEffect) {
        this.power = power;
        this.name = name;
        this.hasSpecialEffect = hasSpecialEffect;
    }

    public int getPower() {
        return this.power;
    }

    public String getName() {
        return this.name;
    }

    public boolean hasSpecialEffect() {
        return this.hasSpecialEffect;
    }
}