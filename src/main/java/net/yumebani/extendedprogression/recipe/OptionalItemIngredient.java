package net.yumebani.extendedprogression.recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.crafting.ICustomIngredient;
import net.neoforged.neoforge.common.crafting.IngredientType;

import java.util.stream.Stream;

public record OptionalItemIngredient(ResourceLocation itemId) implements ICustomIngredient {

    public static final MapCodec<OptionalItemIngredient> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
            ResourceLocation.CODEC.fieldOf("item").forGetter(OptionalItemIngredient::itemId)
    ).apply(inst, OptionalItemIngredient::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, OptionalItemIngredient> STREAM_CODEC =
            StreamCodec.of(
                    (buf, ingredient) -> buf.writeResourceLocation(ingredient.itemId()),
                    buf -> new OptionalItemIngredient((buf.readResourceLocation())));

    public boolean isPresent() {
        return BuiltInRegistries.ITEM.containsKey(itemId);
    }

    @Override
    public boolean test(ItemStack stack) {
        if (!isPresent()) {
            return stack.isEmpty();
        }
        return stack.is(BuiltInRegistries.ITEM.get(itemId));
    }

    @Override
    public Stream<ItemStack> getItems() {
        if (!isPresent()) {
            return Stream.empty();
        }
        return Stream.of(new ItemStack(BuiltInRegistries.ITEM.get(itemId)));
    }

    @Override
    public boolean isSimple() {
        return true;
    }

    @Override
    public IngredientType<?> getType() {
        return ModIngredientTypes.OPTIONAL_ITEM.get();
    }
}
