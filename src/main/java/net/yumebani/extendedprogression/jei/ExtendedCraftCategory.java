package net.yumebani.extendedprogression.jei;

import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.yumebani.extendedprogression.ExtendedProgressionMod;
import net.yumebani.extendedprogression.block.ModBlocks;
import net.yumebani.extendedprogression.recipe.OptionalItemIngredient;
import net.yumebani.extendedprogression.recipe.ShapelessExtendedCraftRecipe;

public class ExtendedCraftCategory implements IRecipeCategory<ShapelessExtendedCraftRecipe>  {

    public static final ResourceLocation UID = ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "shapeless_extended_craft");
    public static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID,
            "textures/gui/jei_extended_craft.png");

    public static final RecipeType<ShapelessExtendedCraftRecipe> SHAPELESS_EXTENDED_CRAFT_RECIPE_TYPE =
            new RecipeType<>(UID, ShapelessExtendedCraftRecipe.class);

    private final IDrawable background;
    private final IDrawable icon;

    public ExtendedCraftCategory(IGuiHelper helper) {
        this.background = helper.createDrawable(TEXTURE,0, 0, 193, 140);
        this.icon = helper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(ModBlocks.EXTENDED_CRAFTER.get()));
    }

    @Override
    public RecipeType<ShapelessExtendedCraftRecipe> getRecipeType() {
        return SHAPELESS_EXTENDED_CRAFT_RECIPE_TYPE;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("jei.extendedprogression.shapeless_extended_craft");
    }

    @Override
    public IDrawable getBackground() {
        return this.background;
    }

    @Override
    public IDrawable getIcon() {
        return this.icon;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder iRecipeLayoutBuilder, ShapelessExtendedCraftRecipe recipe, IFocusGroup iFocusGroup) {

        int pos = 0;
        for (OptionalItemIngredient ingredient : recipe.getOptionalIngredients()){
            if (ingredient.isPresent()){
                iRecipeLayoutBuilder.addSlot(RecipeIngredientRole.INPUT, 8 + (18 * (pos % 7)), 8 + (18 * (pos / 7)))
                        .addItemStacks(ingredient.getItems().toList());
                pos++;
            }
        }

        iRecipeLayoutBuilder.addSlot(RecipeIngredientRole.OUTPUT,164, 63)
                .addItemStack(recipe.getResultItem(null));

    }
}
