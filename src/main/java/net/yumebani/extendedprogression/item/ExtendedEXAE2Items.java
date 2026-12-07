package net.yumebani.extendedprogression.item;

import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredHolder;

public class ExtendedEXAE2Items {

    public static final DeferredHolder<Item, Item> CONCURRENT_ARRAY = ModItems.ItemsRegister.register(
            "concurrent_array", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final DeferredHolder<Item, Item> CONCURRENT_MATRIX = ModItems.ItemsRegister.register(
            "concurrent_matrix", () -> new Item(new Item.Properties().stacksTo(64)));
}
