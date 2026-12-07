package net.yumebani.extendedprogression.recipe;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementRewards;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.RecipeUnlockedTrigger;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ShapelessExtendedCraftRecipeBuilder implements RecipeBuilder {
    private final ItemStack result;
    private final List<OptionalItemIngredient> ingredients = new ArrayList<>();
    private final Map<String, Criterion<?>> criteria = new LinkedHashMap<>();

    public ShapelessExtendedCraftRecipeBuilder(ItemLike result, int count) {
        this.result = new ItemStack(result, count);
    }

    public static ShapelessExtendedCraftRecipeBuilder shapeless(ItemLike result, int count) {
        return new ShapelessExtendedCraftRecipeBuilder(result, count);
    }

    public ShapelessExtendedCraftRecipeBuilder addIngredient(OptionalItemIngredient ingredient, int count) {
        for (int i = 0; i < count; i++){
            ingredients.add(new OptionalItemIngredient(ingredient.itemId()));
        }
        return this;
    }


    @Override
    public ShapelessExtendedCraftRecipeBuilder unlockedBy(String name, Criterion<?> criterion) {
        this.criteria.put(name, criterion);
        return this;
    }

    @Override
    public RecipeBuilder group(@Nullable String s) {
        return this;
    }

    @Override
    public Item getResult() {
        return this.result.getItem();
    }

    @Override
    public void save(RecipeOutput output, ResourceLocation id) {

        Advancement.Builder advancement = output.advancement()
                .addCriterion("has_the_recipe", RecipeUnlockedTrigger.unlocked(id))
                .rewards(AdvancementRewards.Builder.recipe(id))
                .requirements(AdvancementRequirements.Strategy.OR);
        this.criteria.forEach(advancement::addCriterion);

        ShapelessExtendedCraftRecipe recipe = new ShapelessExtendedCraftRecipe(ingredients, this.result);

        output.accept(id, recipe, advancement.build(id.withPrefix("recipes/")));
    }
}
