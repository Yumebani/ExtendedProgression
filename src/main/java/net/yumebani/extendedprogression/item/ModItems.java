package net.yumebani.extendedprogression.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.yumebani.extendedprogression.ExtendedProgressionMod;

public class ModItems {

    public static final DeferredRegister<Item> ItemsRegister =
            DeferredRegister.create(Registries.ITEM, ExtendedProgressionMod.MODID);

    public static void register(IEventBus eventBus){
        ItemsRegister.register(eventBus);
    }

    public static final DeferredHolder<Item, Item> CREATIVITY_CATALYST;
    public static final DeferredHolder<Item, Item> DENSE_CREATIVITY_CATALYST;

    public static DeferredHolder<Item, Item> NUTRITIONAL_SUSTENANCE_PACK;
    public static DeferredHolder<Item, Item> CRABBY_SUSTENANCE_PACK;
    public static DeferredHolder<Item, Item> ENDER_SUSTENANCE_PACK;
    public static DeferredHolder<Item, Item> DELIGHTFUL_SUSTENANCE_PACK;
    public static DeferredHolder<Item, Item> MINERS_SUSTENANCE_PACK;
    public static DeferredHolder<Item, Item> NETHER_SUSTENANCE_PACK;

    public static ExtendedMekanismItems MEKANISM_ITEMS;
    public static ExtendedPneumaticItems PNEUMATIC_ITEMS;
    public static ExtendedAE2Items AE2_ITEMS;
    public static ExtendedEXAE2Items EXAE2_ITEMS;
    public static ExtendedCreateItems CREATE_ITEMS;

    public static DeferredHolder<Item, Item> TWILIGHT_FRAGMENT;
    public static DeferredHolder<Item, Item> AETHER_FRAGMENT;

    static {

        CREATIVITY_CATALYST = ModItems.ItemsRegister.register(
                "creativity_catalyst", () -> new Item(new Item.Properties().stacksTo(64)));
        DENSE_CREATIVITY_CATALYST = ModItems.ItemsRegister.register(
                "dense_creativity_catalyst", () -> new Item(new Item.Properties().stacksTo(64)));

        if (ModList.get().isLoaded("nutritionalplan")){
            NUTRITIONAL_SUSTENANCE_PACK = ModItems.ItemsRegister.register(
                    "nutritional_sustenance_pack", () -> new Item(new Item.Properties().stacksTo(64)));
        }
        if (ModList.get().isLoaded("crabbersdelight")){
            CRABBY_SUSTENANCE_PACK = ModItems.ItemsRegister.register(
                    "crabby_sustenance_pack", () -> new Item(new Item.Properties().stacksTo(64)));
        }
        if (ModList.get().isLoaded("ends_delight")){
            ENDER_SUSTENANCE_PACK = ModItems.ItemsRegister.register(
                    "ender_sustenance_pack", () -> new Item(new Item.Properties().stacksTo(64)));
        }
        if (ModList.get().isLoaded("farmersdelight")){
            DELIGHTFUL_SUSTENANCE_PACK = ModItems.ItemsRegister.register(
                    "delightful_sustenance_pack", () -> new Item(new Item.Properties().stacksTo(64)));
        }
        if (ModList.get().isLoaded("minersdelight")){
            MINERS_SUSTENANCE_PACK = ModItems.ItemsRegister.register(
                    "miners_sustenance_pack", () -> new Item(new Item.Properties().stacksTo(64)));
        }
        if (ModList.get().isLoaded("mynethersdelight")){
            NETHER_SUSTENANCE_PACK = ModItems.ItemsRegister.register(
                    "nether_sustenance_pack", () -> new Item(new Item.Properties().stacksTo(64)));
        }

        if (ModList.get().isLoaded("mekanismgenerators")){
            MEKANISM_ITEMS = new ExtendedMekanismItems();
        }
        if (ModList.get().isLoaded("pneumaticcraft")){
            PNEUMATIC_ITEMS = new ExtendedPneumaticItems();
        }
        if (ModList.get().isLoaded("ae2")){
            AE2_ITEMS = new ExtendedAE2Items();
        }
        if (ModList.get().isLoaded("extendedae")){
            EXAE2_ITEMS = new ExtendedEXAE2Items();
        }
        if (ModList.get().isLoaded("create")){
            CREATE_ITEMS = new ExtendedCreateItems();
        }

        if (ModList.get().isLoaded("twilightforest")){
            TWILIGHT_FRAGMENT = ModItems.ItemsRegister.register(
                    "twilight_fragment", () -> new Item(new Item.Properties().stacksTo(64)));
        }
        if (ModList.get().isLoaded("aether")){
            AETHER_FRAGMENT = ModItems.ItemsRegister.register(
                    "aether_fragment", () -> new Item(new Item.Properties().stacksTo(64)));
        }
    }
}
