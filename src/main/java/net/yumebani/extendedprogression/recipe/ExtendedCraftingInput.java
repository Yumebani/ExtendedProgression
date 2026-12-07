package net.yumebani.extendedprogression.recipe;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;

import java.util.List;

public record ExtendedCraftingInput(List<ItemStack> items) implements RecipeInput {
    public static final int WIDTH = 7;
    public static final int HEIGHT = 7;

    @Override
    public ItemStack getItem(int index) {
        return items.get(index);
    }

    public ItemStack getItem(int col, int row) {
        return items.get(row * WIDTH + col);
    }

    @Override
    public int size() {
        return WIDTH * HEIGHT;
    }
}
