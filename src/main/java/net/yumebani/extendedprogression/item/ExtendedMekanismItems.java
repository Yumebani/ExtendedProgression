package net.yumebani.extendedprogression.item;

import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredHolder;

public class ExtendedMekanismItems {

    public static final DeferredHolder<Item, Item> LAYERED_ULTIMATE_CONTROL_CIRCUIT = ModItems.ItemsRegister.register(
            "layered_ultimate_control_circuit", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final DeferredHolder<Item, Item> GRAVITEK_CONTROL_CIRCUIT = ModItems.ItemsRegister.register(
            "gravitek_control_circuit", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final DeferredHolder<Item, Item> DENSE_ATOMIC_ALLOY = ModItems.ItemsRegister.register(
            "dense_atomic_alloy", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final DeferredHolder<Item, Item> GRAVITEK_ALLOY = ModItems.ItemsRegister.register(
            "gravitek_alloy", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final DeferredHolder<Item, Item> VIBRANT_INGOT = ModItems.ItemsRegister.register(
            "vibrant_ingot", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final DeferredHolder<Item, Item> GRAVITEK_PLATING = ModItems.ItemsRegister.register(
            "gravitek_plating", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final DeferredHolder<Item, Item> GRAVITON_CORE = ModItems.ItemsRegister.register(
            "graviton_core", () -> new Item(new Item.Properties().stacksTo(64)));
}
