package net.yumebani.extendedprogression.jei;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.level.block.Blocks;
import net.yumebani.extendedprogression.ExtendedProgressionMod;
import net.yumebani.extendedprogression.block.ModBlocks;
import net.yumebani.extendedprogression.recipe.ShapelessExtendedCraftRecipe;
import net.yumebani.extendedprogression.screen.ExtendedCrafterScreen;

import java.util.List;

@JeiPlugin
public class JEIExCPlugin implements IModPlugin {

    @Override
    public ResourceLocation getPluginUid() {
        return ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "jei_plugin");
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        registration.addRecipeCategories(new ExtendedCraftCategory(registration.getJeiHelpers().getGuiHelper()));
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.EXTENDED_CRAFTER.get()), ExtendedCraftCategory.SHAPELESS_EXTENDED_CRAFT_RECIPE_TYPE);
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        RecipeManager recipeManager = Minecraft.getInstance().level.getRecipeManager();

        List<ShapelessExtendedCraftRecipe> recipes = recipeManager.getAllRecipesFor(ShapelessExtendedCraftRecipe.Type.INSTANCE).stream().map(entry -> entry.value()).toList();
        registration.addRecipes(ExtendedCraftCategory.SHAPELESS_EXTENDED_CRAFT_RECIPE_TYPE, recipes);
    }

    @Override
    public void registerGuiHandlers(IGuiHandlerRegistration registration) {
        registration.addRecipeClickArea(ExtendedCrafterScreen.class, 136, 66, 20, 24,
                ExtendedCraftCategory.SHAPELESS_EXTENDED_CRAFT_RECIPE_TYPE);
    }
}
