package net.yumebani.extendedprogression.item;

import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredHolder;

public class ExtendedAE2Items {

    public static final DeferredHolder<Item, Item> LOGIC_ARRAY = ModItems.ItemsRegister.register(
            "logic_array", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final DeferredHolder<Item, Item> LOGIC_MATRIX = ModItems.ItemsRegister.register(
            "logic_matrix", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final DeferredHolder<Item, Item> CALCULATION_ARRAY = ModItems.ItemsRegister.register(
            "calculation_array", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final DeferredHolder<Item, Item> CALCULATION_MATRIX = ModItems.ItemsRegister.register(
            "calculation_matrix", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final DeferredHolder<Item, Item> ENGINEERING_ARRAY = ModItems.ItemsRegister.register(
            "engineering_array", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final DeferredHolder<Item, Item> ENGINEERING_MATRIX = ModItems.ItemsRegister.register(
            "engineering_matrix", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final DeferredHolder<Item, Item> STORAGE_TUNED_SINGULARITY = ModItems.ItemsRegister.register(
            "storage_tuned_singularity", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final DeferredHolder<Item, Item> NEURAL_COMPUTATION_BLOCK = ModItems.ItemsRegister.register(
            "neural_computation_block", () -> new Item(new Item.Properties().stacksTo(64)));
}
