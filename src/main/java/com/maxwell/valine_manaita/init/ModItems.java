package com.maxwell.valine_manaita.init;

import com.maxwell.valine_manaita.ValineEnum;
import com.maxwell.valine_manaita.ValineManaita;
import com.maxwell.valine_manaita.item.ItemValineManaita;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, ValineManaita.MODID);

    private static RegistryObject<Item> registerManaita(ValineEnum type) {
        return ITEMS.register(
                type.getName() + "_manaita",
                () -> new ItemValineManaita(
                        new Item.Properties().rarity(type.hasSpecialEffect() ? Rarity.EPIC : Rarity.COMMON),
                        type.getPower(),
                        type.hasSpecialEffect()
                )
        );
    }

    public static final RegistryObject<Item> VALINE_TIER1 = registerManaita(ValineEnum.TIER_1);
    public static final RegistryObject<Item> VALINE_TIER2 = registerManaita(ValineEnum.TIER_2);
    public static final RegistryObject<Item> VALINE_TIER3 = registerManaita(ValineEnum.TIER_3);
    public static final RegistryObject<Item> VALINE_GOD = registerManaita(ValineEnum.TIER_GOD);
    public static final RegistryObject<Item> VALINE_ULTRA = registerManaita(ValineEnum.TIER_ULTRA);
    public static final RegistryObject<Item> VALINE_HYPER = registerManaita(ValineEnum.TIER_HYPER);
    public static final RegistryObject<Item> VALINE_GIGA = registerManaita(ValineEnum.TIER_GIGA);
    public static final RegistryObject<Item> VALINE_TERA = registerManaita(ValineEnum.TIER_TERA);
    public static final RegistryObject<Item> VALINE_OMEGA = registerManaita(ValineEnum.TIER_OMEGA);
    public static final RegistryObject<Item> VALINE_HYPER_TERA = registerManaita(ValineEnum.TIER_HYPER_TERA);
    public static final RegistryObject<Item> VALINE_INFINITY = registerManaita(ValineEnum.TIER_INFINITY);

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}