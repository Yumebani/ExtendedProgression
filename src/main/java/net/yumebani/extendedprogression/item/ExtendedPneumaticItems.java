package net.yumebani.extendedprogression.item;

import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredHolder;

public class ExtendedPneumaticItems {

    public static final DeferredHolder<Item, Item> EMPTY_COMPUTATIONAL_MODULE = ModItems.ItemsRegister.register(
            "empty_computation_module", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final DeferredHolder<Item, Item> UNASSEMBLED_COMPUTATION_MODULE = ModItems.ItemsRegister.register(
            "unassembled_computation_module", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final DeferredHolder<Item, Item> COMPUTATION_MODULE = ModItems.ItemsRegister.register(
            "computation_module", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final DeferredHolder<Item, Item> COMPUTATION_BOARD = ModItems.ItemsRegister.register(
            "computation_board", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final DeferredHolder<Item, Item> ULTRACOMPRESSED_IRON_INGOT = ModItems.ItemsRegister.register(
            "ultracompressed_iron_ingot", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final DeferredHolder<Item, Item> HYPER_PNEUMATIC_CYLINDER = ModItems.ItemsRegister.register(
            "hyper_pneumatic_cylinder", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final DeferredHolder<Item, Item> ATOM_COMPRESSOR = ModItems.ItemsRegister.register(
            "atom_compressor", () -> new Item(new Item.Properties().stacksTo(64)));
}
