package net.yumebani.extendedprogression.recipe;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.yumebani.extendedprogression.ExtendedProgressionMod;

public class ModRecipes {
    public static final DeferredRegister<RecipeSerializer<?>> SerializersRegistry =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, ExtendedProgressionMod.MODID);

    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<ShapelessExtendedCraftRecipe>> SHAPELESS_EXTENDED_CRAFT_SERIALIZER =
            SerializersRegistry.register("shapeless_extended_craft", () -> ShapelessExtendedCraftRecipe.Serializer.INSTANCE);

    public static void register(IEventBus eventBus) {
        SerializersRegistry.register(eventBus);
    }
}