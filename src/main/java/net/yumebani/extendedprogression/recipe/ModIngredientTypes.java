package net.yumebani.extendedprogression.recipe;


import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.crafting.IngredientType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.yumebani.extendedprogression.ExtendedProgressionMod;

public class ModIngredientTypes {

    public static final DeferredRegister<IngredientType<?>> IngredientTypesRegister =
            DeferredRegister.create(NeoForgeRegistries.Keys.INGREDIENT_TYPES, ExtendedProgressionMod.MODID);

    public static void register(IEventBus eventBus){
        IngredientTypesRegister.register(eventBus);
    }

    public static final DeferredHolder<IngredientType<?>, IngredientType<OptionalItemIngredient>> OPTIONAL_ITEM =
            IngredientTypesRegister.register("optional_item", () -> new IngredientType<>(OptionalItemIngredient.CODEC, OptionalItemIngredient.STREAM_CODEC));
}
