package net.yumebani.extendedprogression.item;

import com.simibubi.create.content.processing.sequenced.SequencedAssemblyItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredHolder;

public class ExtendedCreateItems {

    public static final DeferredHolder<Item, Item> DIGITAL_MECHANISM = ModItems.ItemsRegister.register(
            "digital_mechanism", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final DeferredHolder<Item, Item> INCOMPLETE_DIGITAL_MECHANISM = ModItems.ItemsRegister.register(
            "incomplete_digital_mechanism", () -> new SequencedAssemblyItem(new Item.Properties().stacksTo(64)));
    public static final DeferredHolder<Item, Item> INVENTIVE_ALLOY = ModItems.ItemsRegister.register(
            "inventive_alloy", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final DeferredHolder<Item, Item> SUPER_FUEL = ModItems.ItemsRegister.register(
            "super_fuel", () -> new Item(new Item.Properties().stacksTo(64)));
    public static final DeferredHolder<Item, Item> INVENTIVE_MECHANISM = ModItems.ItemsRegister.register(
            "inventive_mechanism", () -> new Item(new Item.Properties().stacksTo(64)));
}
