package net.yumebani.extendedprogression.recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.yumebani.extendedprogression.ExtendedProgressionMod;

import java.util.ArrayList;
import java.util.List;

public class ShapelessExtendedCraftRecipe implements Recipe<ExtendedCraftingInput> {

    private final List<OptionalItemIngredient> ingredients;
    private final ItemStack result;

    public ShapelessExtendedCraftRecipe(List<OptionalItemIngredient> ingredients, ItemStack result){
        this.ingredients = ingredients;
        this.result = result;
    }

    public List<OptionalItemIngredient> getOptionalIngredients() {
        return ingredients;
    }

    @Override
    public boolean matches(ExtendedCraftingInput extendedCraftingInput, Level level) {
        List<ItemStack> totalsIn = new ArrayList<>();
        List<ItemStack> totalsRef = new ArrayList<>();

        for (OptionalItemIngredient ingredient : ingredients){
            ingredient.getItems().forEach(itemStack -> {
                boolean contains = false;
                for (ItemStack itemStack1 : totalsRef){
                    if (ItemStack.isSameItemSameComponents(itemStack1, itemStack)){
                        itemStack1.grow(1);
                        contains = true;
                    }
                }
                if (!contains){
                    totalsRef.add(itemStack.copy());
                }
            });
        }

        extendedCraftingInput.items().forEach(itemStack -> {
            if (!itemStack.isEmpty()){
                boolean contains = false;
                for (ItemStack itemStack1 : totalsIn){
                    if (ItemStack.isSameItemSameComponents(itemStack1, itemStack)){
                        itemStack1.grow(1);
                        contains = true;
                    }
                }
                if (!contains){
                    totalsIn.add(itemStack.copy());
                }
            }
        });

        if (totalsRef.size() != totalsIn.size()) return false;

        for (ItemStack stack : totalsRef){
            boolean contains = false;
            for (ItemStack test : totalsIn){
                if (ItemStack.isSameItemSameComponents(test, stack) && test.getCount() == stack.getCount()){
                    contains = true;
                }
            }
            if (!contains){
                return false;
            }
        }
        return true;
    }

    @Override
    public ItemStack assemble(ExtendedCraftingInput extendedCraftingInput, HolderLookup.Provider provider) {
        return result.copy();
    }

    @Override
    public boolean canCraftInDimensions(int i, int i1) {
        return true;
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider provider) {
        return result;
    }

    public ItemStack getResult() {
        return result;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return Serializer.INSTANCE;
    }

    @Override
    public RecipeType<?> getType() {
        return Type.INSTANCE;
    }

    public static class Type implements RecipeType<ShapelessExtendedCraftRecipe> {
        public static final Type INSTANCE = new Type();
        public static final String ID = "shapeless_extended_craft";
    }

    public static class Serializer implements RecipeSerializer<ShapelessExtendedCraftRecipe> {
        public static final Serializer INSTANCE = new Serializer();
        public static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "shapeless_extended_craft");

        @Override
        public MapCodec<ShapelessExtendedCraftRecipe> codec() {
            return RecordCodecBuilder.mapCodec(instance -> {
                return instance.group(
                        OptionalItemIngredient.CODEC.codec().listOf().fieldOf("ingredients").forGetter(ShapelessExtendedCraftRecipe::getOptionalIngredients),
                        ItemStack.CODEC.fieldOf("result").forGetter(ShapelessExtendedCraftRecipe::getResult)
                ).apply(instance, ShapelessExtendedCraftRecipe::new);
            });
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, ShapelessExtendedCraftRecipe> streamCodec() {
            return StreamCodec.composite(
                    OptionalItemIngredient.STREAM_CODEC.apply(ByteBufCodecs.list()), ShapelessExtendedCraftRecipe::getOptionalIngredients,
                    ItemStack.STREAM_CODEC, ShapelessExtendedCraftRecipe::getResult,
                    ShapelessExtendedCraftRecipe::new);
        }
    }
}
