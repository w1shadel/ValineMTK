package com.maxwell.valine_manaita.init;

import com.maxwell.valine_manaita.ValineEnum;
import com.maxwell.valine_manaita.ValineManaita;
import com.maxwell.valine_manaita.block.BlockValineCraftingTable;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, ValineManaita.MODID);

    private static <T extends Block> RegistryObject<T> registerTable(ValineEnum type, Supplier<T> block) {
        String name = type.getName() + "_table";
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        ModItems.ITEMS.register(name, () -> new BlockItem(toReturn.get(),
                new Item.Properties().rarity(type.hasSpecialEffect() ? Rarity.EPIC : Rarity.COMMON)));
        return toReturn;
    }

    public static final RegistryObject<Block> TIER1_TABLE = registerTable(ValineEnum.TIER_1, () -> new BlockValineCraftingTable(ValineEnum.TIER_1));
    public static final RegistryObject<Block> TIER2_TABLE = registerTable(ValineEnum.TIER_2, () -> new BlockValineCraftingTable(ValineEnum.TIER_2));
    public static final RegistryObject<Block> TIER3_TABLE = registerTable(ValineEnum.TIER_3, () -> new BlockValineCraftingTable(ValineEnum.TIER_3));
    public static final RegistryObject<Block> GOD_TABLE = registerTable(ValineEnum.TIER_GOD, () -> new BlockValineCraftingTable(ValineEnum.TIER_GOD));
    public static final RegistryObject<Block> ULTRA_TABLE = registerTable(ValineEnum.TIER_ULTRA, () -> new BlockValineCraftingTable(ValineEnum.TIER_ULTRA));
    public static final RegistryObject<Block> HYPER_TABLE = registerTable(ValineEnum.TIER_HYPER, () -> new BlockValineCraftingTable(ValineEnum.TIER_HYPER));
    public static final RegistryObject<Block> GIGA_TABLE = registerTable(ValineEnum.TIER_GIGA, () -> new BlockValineCraftingTable(ValineEnum.TIER_GIGA));
    public static final RegistryObject<Block> TERA_TABLE = registerTable(ValineEnum.TIER_TERA, () -> new BlockValineCraftingTable(ValineEnum.TIER_TERA));
    public static final RegistryObject<Block> OMEGA_TABLE = registerTable(ValineEnum.TIER_OMEGA, () -> new BlockValineCraftingTable(ValineEnum.TIER_OMEGA));
    public static final RegistryObject<Block> HYPER_TERA_TABLE = registerTable(ValineEnum.TIER_HYPER_TERA, () -> new BlockValineCraftingTable(ValineEnum.TIER_HYPER_TERA));
    public static final RegistryObject<Block> INFINITY_TABLE = registerTable(ValineEnum.TIER_INFINITY, () -> new BlockValineCraftingTable(ValineEnum.TIER_INFINITY));

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}