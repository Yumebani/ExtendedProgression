package net.yumebani.extendedprogression.datagen;


import alabaster.crabbersdelight.common.registry.CDModItems;
import appeng.core.definitions.AEBlocks;
import appeng.core.definitions.AEItems;
import com.aetherteam.aether.block.AetherBlocks;
import com.aetherteam.aether.item.AetherItems;
import com.glodblock.github.extendedae.common.EAESingletons;
import com.sammy.minersdelight.setup.MDItems;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import com.simibubi.create.api.data.recipe.ItemApplicationRecipeGen;
import com.simibubi.create.api.data.recipe.MixingRecipeGen;
import com.simibubi.create.api.data.recipe.SequencedAssemblyRecipeGen;
import com.simibubi.create.content.kinetics.deployer.DeployerApplicationRecipe;
import com.simibubi.create.content.processing.recipe.HeatCondition;
import com.simibubi.create.content.processing.sequenced.SequencedAssemblyRecipeBuilder;
import com.soytutta.mynethersdelight.common.registry.MNDItems;
import me.desht.pneumaticcraft.api.crafting.recipe.AssemblyRecipe;
import me.desht.pneumaticcraft.common.registry.ModBlocks;
import me.desht.pneumaticcraft.datagen.recipe.AssemblyRecipeBuilder;
import me.desht.pneumaticcraft.datagen.recipe.PressureChamberRecipeBuilder;
import mekanism.api.chemical.ChemicalStack;
import mekanism.api.datagen.recipe.builder.ItemStackChemicalToItemStackRecipeBuilder;
import mekanism.api.datagen.recipe.builder.ItemStackToChemicalRecipeBuilder;
import mekanism.api.datagen.recipe.builder.NucleosynthesizingRecipeBuilder;
import mekanism.api.recipes.ingredients.creator.IngredientCreatorAccess;
import mekanism.common.recipe.ingredients.creator.ChemicalStackIngredientCreator;
import mekanism.common.registries.MekanismBlocks;
import mekanism.common.registries.MekanismChemicals;
import mekanism.common.registries.MekanismItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;
import net.neoforged.neoforge.common.conditions.ModLoadedCondition;
import net.neoforged.neoforge.common.conditions.OrCondition;
import net.neoforged.neoforge.common.crafting.SizedIngredient;
import net.yumebani.extendedprogression.ExtendedProgressionMod;
import net.yumebani.extendedprogression.chemicals.ModChemicals;
import net.yumebani.extendedprogression.item.*;
import net.yumebani.extendedprogression.recipe.OptionalItemIngredient;
import net.yumebani.extendedprogression.recipe.ShapelessExtendedCraftRecipeBuilder;
import twilightforest.init.TFBlocks;
import twilightforest.init.TFItems;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {

    protected final CompletableFuture<HolderLookup.Provider> registries;

    public ModRecipeProvider(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> registries) {
        super(pOutput, registries);
        this.registries = registries;
    }

    private void upgradeSmithing(ItemLike template, ItemLike upgradable, ItemLike material, Item result, RecipeOutput consumer) {
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(template),
                        Ingredient.of(upgradable),
                        Ingredient.of(material),
                        RecipeCategory.MISC, result)
                .unlocks("has_" + getItemName(material), has(material))
                .unlocks("has_" + getItemName(template), has(template))
                .save(consumer, ExtendedProgressionMod.MODID + ":" + getItemName(result) + "_smithing");
    }

    @Override
    protected void buildRecipes(RecipeOutput consumer) {

        RecipeOutput catalystOutput = consumer.withConditions(new OrCondition(List.of(
                        new ModLoadedCondition("mekanismgenerators"),
                        new ModLoadedCondition("pneumaticcraft"),
                        new ModLoadedCondition("ae2"),
                        new ModLoadedCondition("create")
                )));

        ShapelessExtendedCraftRecipeBuilder.shapeless(ModItems.CREATIVITY_CATALYST.get(), 2)
                .addIngredient(new OptionalItemIngredient(ExtendedMekanismItems.GRAVITON_CORE.getId()), 1)
                .addIngredient(new OptionalItemIngredient(ExtendedPneumaticItems.ATOM_COMPRESSOR.getId()), 1)
                .addIngredient(new OptionalItemIngredient(ExtendedAE2Items.NEURAL_COMPUTATION_BLOCK.getId()), 1)
                .addIngredient(new OptionalItemIngredient(ExtendedCreateItems.INVENTIVE_MECHANISM.getId()), 2)
                .addIngredient(new OptionalItemIngredient(ModItems.TWILIGHT_FRAGMENT.getId()), 1)
                .addIngredient(new OptionalItemIngredient(ModItems.AETHER_FRAGMENT.getId()), 1)
                .addIngredient(new OptionalItemIngredient(ModItems.NUTRITIONAL_SUSTENANCE_PACK.getId()), 1)
                .addIngredient(new OptionalItemIngredient(ModItems.CRABBY_SUSTENANCE_PACK.getId()), 1)
                .addIngredient(new OptionalItemIngredient(ModItems.ENDER_SUSTENANCE_PACK.getId()), 1)
                .addIngredient(new OptionalItemIngredient(ModItems.DELIGHTFUL_SUSTENANCE_PACK.getId()), 1)
                .addIngredient(new OptionalItemIngredient(ModItems.MINERS_SUSTENANCE_PACK.getId()), 1)
                .addIngredient(new OptionalItemIngredient(ModItems.NETHER_SUSTENANCE_PACK.getId()), 1)
                .save(catalystOutput, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "extended_crafting/creativity_catalyst"));

        ShapelessExtendedCraftRecipeBuilder.shapeless(ModItems.DENSE_CREATIVITY_CATALYST.get(), 1)
                .addIngredient(new OptionalItemIngredient(ModItems.CREATIVITY_CATALYST.getId()), 49)
                .save(consumer, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "extended_crafting/dense_creativity_catalyst"));

        upgradeSmithing(Items.NETHER_STAR, Items.CRAFTING_TABLE, Items.NETHERITE_INGOT, net.yumebani.extendedprogression.block.ModBlocks.EXTENDED_CRAFTER.get().asItem(), consumer);

        buildNutritionalPlanRecipes(consumer);
        buildCrabbersDelightRecipes(consumer);
        buildEndsDelightRecipes(consumer);
        buildFarmersDelightRecipes(consumer);
        buildMinersDelightRecipes(consumer);
        buildMyNethersDelightRecipes(consumer);

        buildMekanismRecipes(consumer);
        buildPneumaticCraftRecipes(consumer);
        buildAE2Recipes(consumer);
        buildEXAE2Recipes(consumer);
        buildCreateRecipes(consumer);

        buildTwilightForestRecipes(consumer);
        buildAetherRecipes(consumer);

        buildStorageDrawersRecipes(consumer);

    }

    private void buildNutritionalPlanRecipes(RecipeOutput consumer) {

        RecipeOutput output = consumer.withConditions(new ModLoadedCondition("nutritionalplan"));

        ShapelessExtendedCraftRecipeBuilder.shapeless(ModItems.NUTRITIONAL_SUSTENANCE_PACK.get(), 1)
                .addIngredient(new OptionalItemIngredient(net.yumebani.nutritionalplan.item.ModItems.NUTRI_BISCUIT.getId()), 1)
                .addIngredient(new OptionalItemIngredient(net.yumebani.nutritionalplan.item.ModItems.NUTRI_BAR.getId()), 1)
                .addIngredient(new OptionalItemIngredient(net.yumebani.nutritionalplan.item.ModItems.NUTRI_BLOCK.getId()), 1)
                .addIngredient(new OptionalItemIngredient(net.yumebani.nutritionalplan.item.ModItems.NUTRIENT_VIAL.getId()), 1)
                .addIngredient(new OptionalItemIngredient(net.yumebani.nutritionalplan.item.ModItems.SUPPLEMENT_PILL.getId()), 1)
                .addIngredient(new OptionalItemIngredient(net.yumebani.nutritionalplan.item.ModItems.VITAMIN_PILL.getId()), 1)
                .addIngredient(new OptionalItemIngredient(net.yumebani.nutritionalplan.item.ModItems.STIMULANT_VIAL.getId()), 1)
                .addIngredient(new OptionalItemIngredient(net.yumebani.nutritionalplan.item.ModItems.HYPERSTIM_VIAL.getId()), 1)
                .save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "extended_crafting/nutritional_sustenance_pack"));
    }

    private void buildCrabbersDelightRecipes(RecipeOutput consumer) {

        RecipeOutput output = consumer.withConditions(new ModLoadedCondition("crabbersdelight"));

        ShapelessExtendedCraftRecipeBuilder.shapeless(ModItems.CRABBY_SUSTENANCE_PACK.get(), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(CDModItems.COOKED_CRAB.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(CDModItems.COOKED_CLAWSTER.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(CDModItems.COOKED_SHRIMP.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(CDModItems.COOKED_CLAM_MEAT.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(CDModItems.COOKED_SQUID_TENTACLES.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(CDModItems.COOKED_GLOW_SQUID_TENTACLES.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(CDModItems.FRIED_FISH.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(CDModItems.FISH_SANDWICH.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(CDModItems.CRAB_CAKES.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(CDModItems.FISH_STICK.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(CDModItems.SURF_AND_TURF.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(CDModItems.SHRIMP_SKEWER.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(CDModItems.CLAM_BAKE.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(CDModItems.COOKED_TROPICAL_FISH.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(CDModItems.COOKED_PUFFERFISH_SLICE.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(CDModItems.SQUID_KEBAB.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(CDModItems.JAR_OF_PICKLES.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(CDModItems.KELP_SHAKE.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(CDModItems.SEA_PICKLE_JUICE.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(CDModItems.BISQUE.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(CDModItems.SEAFOOD_GUMBO.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(CDModItems.CLAM_CHOWDER.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(CDModItems.SHRIMP_FRIED_RICE.get())), 1)
                .save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "extended_crafting/crabby_sustenance_pack"));
    }

    private void buildEndsDelightRecipes(RecipeOutput consumer) {

        RecipeOutput output = consumer.withConditions(new ModLoadedCondition("ends_delight"));

        ShapelessExtendedCraftRecipeBuilder.shapeless(ModItems.ENDER_SUSTENANCE_PACK.get(), 1)
                .addIngredient(new OptionalItemIngredient(cn.foggyhillside.ends_delight.registry.ModItems.FRIED_DRAGON_EGG.getId()), 1)
                .addIngredient(new OptionalItemIngredient(cn.foggyhillside.ends_delight.registry.ModItems.ROASTED_SHULKER_MEAT.getId()), 1)
                .addIngredient(new OptionalItemIngredient(cn.foggyhillside.ends_delight.registry.ModItems.SMOKED_DRAGON_LEG.getId()), 1)
                .addIngredient(new OptionalItemIngredient(cn.foggyhillside.ends_delight.registry.ModItems.ROASTED_DRAGON_MEAT.getId()), 1)
                .addIngredient(new OptionalItemIngredient(cn.foggyhillside.ends_delight.registry.ModItems.DRIED_ENDERMITE_MEAT.getId()), 1)
                .addIngredient(new OptionalItemIngredient(cn.foggyhillside.ends_delight.registry.ModItems.CHORUS_SAUCE.getId()), 1)
                .addIngredient(new OptionalItemIngredient(cn.foggyhillside.ends_delight.registry.ModItems.SHULKER_OMELETTE.getId()), 1)
                .addIngredient(new OptionalItemIngredient(cn.foggyhillside.ends_delight.registry.ModItems.ENDER_SAUSAGE.getId()), 1)
                .addIngredient(new OptionalItemIngredient(cn.foggyhillside.ends_delight.registry.ModItems.ENDER_BAMBOO_RICE.getId()), 1)
                .addIngredient(new OptionalItemIngredient(cn.foggyhillside.ends_delight.registry.ModItems.STUFFED_RICE_CAKE.getId()), 1)
                .addIngredient(new OptionalItemIngredient(cn.foggyhillside.ends_delight.registry.ModItems.CHORUS_FLOWER_PIE.getId()), 1)
                .addIngredient(new OptionalItemIngredient(cn.foggyhillside.ends_delight.registry.ModItems.CHORUS_COOKIE.getId()), 1)
                .addIngredient(new OptionalItemIngredient(cn.foggyhillside.ends_delight.registry.ModItems.CHORUS_FRUIT_POPSICLE.getId()), 1)
                .addIngredient(new OptionalItemIngredient(cn.foggyhillside.ends_delight.registry.ModItems.CHORUS_FRUIT_MILK_TEA.getId()), 1)
                .addIngredient(new OptionalItemIngredient(cn.foggyhillside.ends_delight.registry.ModItems.BUBBLE_TEA.getId()), 1)
                .addIngredient(new OptionalItemIngredient(cn.foggyhillside.ends_delight.registry.ModItems.DRAGON_BREATH_SODA.getId()), 1)
                .addIngredient(new OptionalItemIngredient(cn.foggyhillside.ends_delight.registry.ModItems.CHORUS_FLOWER_TEA.getId()), 1)
                .addIngredient(new OptionalItemIngredient(cn.foggyhillside.ends_delight.registry.ModItems.CHORUS_FRUIT_PIE.getId()), 1)
                .addIngredient(new OptionalItemIngredient(cn.foggyhillside.ends_delight.registry.ModItems.ENDER_CONGEE.getId()), 1)
                .addIngredient(new OptionalItemIngredient(cn.foggyhillside.ends_delight.registry.ModItems.DRAGON_BREATH_AND_CHORUS_SOUP.getId()), 1)
                .addIngredient(new OptionalItemIngredient(cn.foggyhillside.ends_delight.registry.ModItems.SHULKER_SOUP.getId()), 1)
                .addIngredient(new OptionalItemIngredient(cn.foggyhillside.ends_delight.registry.ModItems.ENDER_NOODLE.getId()), 1)
                .addIngredient(new OptionalItemIngredient(cn.foggyhillside.ends_delight.registry.ModItems.ENDERMAN_GRISTLE_STEW.getId()), 1)
                .addIngredient(new OptionalItemIngredient(cn.foggyhillside.ends_delight.registry.ModItems.STIR_FRIED_SHULKER_MEAT.getId()), 1)
                .addIngredient(new OptionalItemIngredient(cn.foggyhillside.ends_delight.registry.ModItems.ROASTED_DRAGON_STEAK.getId()), 1)
                .addIngredient(new OptionalItemIngredient(cn.foggyhillside.ends_delight.registry.ModItems.END_MIXED_SALAD.getId()), 1)
                .addIngredient(new OptionalItemIngredient(cn.foggyhillside.ends_delight.registry.ModItems.ASSORTED_SALAD.getId()), 1)
                .addIngredient(new OptionalItemIngredient(cn.foggyhillside.ends_delight.registry.ModItems.END_BARBECUE_STICK.getId()), 1)
                .addIngredient(new OptionalItemIngredient(cn.foggyhillside.ends_delight.registry.ModItems.DRAGON_LEG_WITH_SAUCE.getId()), 1)
                .addIngredient(new OptionalItemIngredient(cn.foggyhillside.ends_delight.registry.ModItems.STEAMED_DRAGON_EGG.getId()), 1)
                .addIngredient(new OptionalItemIngredient(cn.foggyhillside.ends_delight.registry.ModItems.DRAGON_MEAT_STEW.getId()), 1)
                .addIngredient(new OptionalItemIngredient(cn.foggyhillside.ends_delight.registry.ModItems.GRILLED_SHULKER.getId()), 1)
                .save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "extended_crafting/ender_sustenance_pack"));
    }

    private void buildFarmersDelightRecipes(RecipeOutput consumer) {

        RecipeOutput output = consumer.withConditions(new ModLoadedCondition("farmersdelight"));

        ShapelessExtendedCraftRecipeBuilder.shapeless(ModItems.DELIGHTFUL_SUSTENANCE_PACK.get(), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.HOT_COCOA.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.APPLE_CIDER.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.MELON_JUICE.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.APPLE_PIE.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.SWEET_BERRY_CHEESECAKE.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.CHOCOLATE_PIE.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.MELON_POPSICLE.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.GLOW_BERRY_CUSTARD.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.FRUIT_SALAD.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.MIXED_SALAD.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.NETHER_SALAD.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.BARBECUE_STICK.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.EGG_SANDWICH.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.CHICKEN_SANDWICH.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.HAMBURGER.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.BACON_SANDWICH.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.MUTTON_WRAP.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.DUMPLINGS.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.STUFFED_POTATO.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.CABBAGE_ROLLS.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.SALMON_ROLL.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.COD_ROLL.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.KELP_ROLL.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.COOKED_RICE.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.BONE_BROTH.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.BEEF_STEW.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.CHICKEN_SOUP.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.VEGETABLE_SOUP.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.FISH_STEW.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.FRIED_RICE.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.PUMPKIN_SOUP.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.BAKED_COD_STEW.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.NOODLE_SOUP.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.ONION_SOUP.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.BACON_AND_EGGS.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.PASTA_WITH_MEATBALLS.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.PASTA_WITH_MUTTON_CHOP.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.MUSHROOM_RICE.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.ROASTED_MUTTON_CHOPS.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.VEGETABLE_NOODLES.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.STEAK_AND_POTATOES.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.RATATOUILLE.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.SQUID_INK_PASTA.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.GRILLED_SALMON.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.ROAST_CHICKEN.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.STUFFED_PUMPKIN.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.HONEY_GLAZED_HAM.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.SHEPHERDS_PIE.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(vectorwing.farmersdelight.common.registry.ModItems.GLEAMING_SALAD.get())), 1)
                .save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "extended_crafting/delightful_sustenance_pack"));
    }

    private void buildMinersDelightRecipes(RecipeOutput consumer) {

        RecipeOutput output = consumer.withConditions(new ModLoadedCondition("minersdelight"));

        ShapelessExtendedCraftRecipeBuilder.shapeless(ModItems.MINERS_SUSTENANCE_PACK.get(), 1)
                .addIngredient(new OptionalItemIngredient(MDItems.BAKED_CAVE_CARROT.getId()), 1)
                .addIngredient(new OptionalItemIngredient(MDItems.COPPER_CARROT.getId()), 1)
                .addIngredient(new OptionalItemIngredient(MDItems.PASTA_WITH_VEGGIEBALLS.getId()), 1)
                .addIngredient(new OptionalItemIngredient(MDItems.CAVE_SOUP.getId()), 1)
                .addIngredient(new OptionalItemIngredient(MDItems.VEGAN_HAMBURGER.getId()), 1)
                .addIngredient(new OptionalItemIngredient(MDItems.VEGAN_WRAP.getId()), 1)
                .addIngredient(new OptionalItemIngredient(MDItems.VEGAN_STEAK_AND_POTATOES.getId()), 1)
                .addIngredient(new OptionalItemIngredient(MDItems.FAKE_MEATLOAF.getId()), 1)
                .addIngredient(new OptionalItemIngredient(MDItems.BAT_ROLLS.getId()), 1)
                .addIngredient(new OptionalItemIngredient(MDItems.CAVE_HAMBURGER.getId()), 1)
                .addIngredient(new OptionalItemIngredient(MDItems.BAT_SOUP.getId()), 1)
                .addIngredient(new OptionalItemIngredient(MDItems.IMPROVISED_BARBECUE_STICK.getId()), 1)
                .addIngredient(new OptionalItemIngredient(MDItems.BAT_COOKIE.getId()), 1)
                .addIngredient(new OptionalItemIngredient(MDItems.BAKED_SPIDER_LEG.getId()), 1)
                .addIngredient(new OptionalItemIngredient(MDItems.GLAZED_ARACHNID_LIMBS.getId()), 1)
                .addIngredient(new OptionalItemIngredient(MDItems.WEIRD_CAVIAR.getId()), 1)
                .addIngredient(new OptionalItemIngredient(MDItems.INSECT_SANDWICH.getId()), 1)
                .addIngredient(new OptionalItemIngredient(MDItems.INSECT_WRAP.getId()), 1)
                .addIngredient(new OptionalItemIngredient(MDItems.INSECT_STEW.getId()), 1)
                .addIngredient(new OptionalItemIngredient(MDItems.SEASONED_ARTHROPODS.getId()), 1)
                .addIngredient(new OptionalItemIngredient(MDItems.CRUNCHY_BAR.getId()), 1)
                .addIngredient(new OptionalItemIngredient(MDItems.NUTRITIONAL_BAR.getId()), 1)
                .addIngredient(new OptionalItemIngredient(MDItems.GLOW_INK_PASTA.getId()), 1)
                .addIngredient(new OptionalItemIngredient(MDItems.BAKED_SQUID.getId()), 1)
                .addIngredient(new OptionalItemIngredient(MDItems.SQUID_SANDWICH.getId()), 1)
                .addIngredient(new OptionalItemIngredient(MDItems.TAKOYAKI.getId()), 1)
                .addIngredient(new OptionalItemIngredient(MDItems.TENTACLES_ON_A_STICK.getId()), 1)
                .addIngredient(new OptionalItemIngredient(MDItems.STUFFED_SQUID.getId()), 1)
                .save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "extended_crafting/miners_sustenance_pack"));
    }

    private void buildMyNethersDelightRecipes(RecipeOutput consumer) {

        RecipeOutput output = consumer.withConditions(new ModLoadedCondition("mynethersdelight"));

        ShapelessExtendedCraftRecipeBuilder.shapeless(ModItems.NETHER_SUSTENANCE_PACK.get(), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.HOTDOG.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.HOTDOG_WITH_MIXED_SALAD.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.HOTDOG_WITH_NETHER_SALAD.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.SAUSAGE_AND_POTATOES.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.BREAKFAST_SAMPLER.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.NETHER_BURGER.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.BLUE_TENDERLOIN_STEAK.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.FRIED_HOGLIN_CHOP.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.RED_LOIN_STICK.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.BACON_WRAPPED_SAUSAGE_STICK.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.ROAST_STUFFED_HOGLIN.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.DEVILED_EGG.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.SCOTCH_EGGS.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.EGG_SOUP.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.BLEEDING_TARTAR.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.STRIDER_WITH_GRILLED_FUNGUS.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.STRIDER_STEW.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.CRIMSON_STROGANOFF.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.STRIDERLOAF.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.TEAR_POPSICLE.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.TWISTED_GHASTA.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.SPICY_NOODLE_SOUP.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.FRIES_GHASTA.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.SPICY_COTTON.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.GHAST_SALAD.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.DRIED_GHAST_WITH_MILK.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.SIZZLING_PUDDING.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.GHASTA_WITH_CREAM.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.GIANT_TAKOYAKI.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.BREAD_LOAF_BLOCK.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.STUFFED_PEPPER.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.SPICY_SKEWER.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.CHILIDOG.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.SPICY_HOGLIN_STEW.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.HOT_WINGS.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.SPICY_CURRY.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.ROCK_SOUP.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.BURNT_ROLL.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.MAGMA_CAKE.get())), 1)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(MNDItems.HOT_CREAM_CONE.get())), 1)
                .save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "extended_crafting/nether_sustenance_pack"));
    }

    private void buildPneumaticCraftRecipes(RecipeOutput consumer) {

        RecipeOutput output = consumer.withConditions(new ModLoadedCondition("pneumaticcraft"));

        new PressureChamberRecipeBuilder(
                List.of(SizedIngredient.of(me.desht.pneumaticcraft.common.registry.ModItems.EMPTY_PCB.get(), 4),
                        SizedIngredient.of(Items.COPPER_INGOT, 8),
                        SizedIngredient.of(Items.REDSTONE, 16),
                        SizedIngredient.of(Items.QUARTZ, 32)),
                18.0f,
                new ItemStack(ExtendedPneumaticItems.EMPTY_COMPUTATIONAL_MODULE)
        ).save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "pressure_chamber/empty_computational_module"));

        new AssemblyRecipeBuilder(
                SizedIngredient.of(ExtendedPneumaticItems.EMPTY_COMPUTATIONAL_MODULE.get(), 1),
                new ItemStack(ExtendedPneumaticItems.UNASSEMBLED_COMPUTATION_MODULE.get()),
                AssemblyRecipe.AssemblyProgramType.LASER
        ).save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "assembly/unassembled_computation_module"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ExtendedPneumaticItems.COMPUTATION_MODULE.get())
                .requires(ExtendedPneumaticItems.UNASSEMBLED_COMPUTATION_MODULE.get())
                .requires(me.desht.pneumaticcraft.common.registry.ModItems.PRINTED_CIRCUIT_BOARD.get(), 6)
                .unlockedBy("has_module", has(ExtendedPneumaticItems.COMPUTATION_MODULE.get()))
                .unlockedBy("has_pcb", has(me.desht.pneumaticcraft.common.registry.ModItems.PRINTED_CIRCUIT_BOARD.get()))
                .save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "crafting/computation_module"));

        new AssemblyRecipeBuilder(
                SizedIngredient.of(ExtendedPneumaticItems.COMPUTATION_MODULE.get(), 16),
                new ItemStack(ExtendedPneumaticItems.COMPUTATION_BOARD.get()),
                AssemblyRecipe.AssemblyProgramType.LASER
        ).save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "assembly/computation_board"));

        new PressureChamberRecipeBuilder(
                List.of(SizedIngredient.of(ModBlocks.COMPRESSED_IRON_BLOCK.get(), 16),
                        SizedIngredient.of(Items.NETHERITE_INGOT, 4)),
                18.0f,
                new ItemStack(ExtendedPneumaticItems.ULTRACOMPRESSED_IRON_INGOT)
        ).save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "pressure_chamber/ultracompressed_iron_ingot"));

        new PressureChamberRecipeBuilder(
                List.of(SizedIngredient.of(me.desht.pneumaticcraft.common.registry.ModItems.PNEUMATIC_CYLINDER, 16),
                        SizedIngredient.of(ExtendedPneumaticItems.COMPUTATION_MODULE.get(), 4)),
                18.0f,
                new ItemStack(ExtendedPneumaticItems.HYPER_PNEUMATIC_CYLINDER)
        ).save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "pressure_chamber/hyper_pneumatic_cylinder"));


        ShapelessExtendedCraftRecipeBuilder.shapeless(ExtendedPneumaticItems.ATOM_COMPRESSOR.get(), 1)
                .addIngredient(new OptionalItemIngredient(ModBlocks.AERIAL_INTERFACE.getId()), 2)
                .addIngredient(new OptionalItemIngredient(ExtendedPneumaticItems.COMPUTATION_BOARD.getId()), 4)
                .addIngredient(new OptionalItemIngredient(me.desht.pneumaticcraft.common.registry.ModItems.AIR_CANISTER_ARRAY.getId()), 4)
                .addIngredient(new OptionalItemIngredient(ExtendedPneumaticItems.HYPER_PNEUMATIC_CYLINDER.getId()), 4)
                .addIngredient(new OptionalItemIngredient(ExtendedPneumaticItems.ULTRACOMPRESSED_IRON_INGOT.getId()), 8)
                .save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "extended_crafting/atom_compressor"));

        ShapelessExtendedCraftRecipeBuilder.shapeless(ModBlocks.CREATIVE_COMPRESSED_IRON_BLOCK, 1)
                .addIngredient(new OptionalItemIngredient(ModItems.CREATIVITY_CATALYST.getId()), 1)
                .addIngredient(new OptionalItemIngredient(ModBlocks.COMPRESSED_IRON_BLOCK.getId()), 16)
                .save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "extended_crafting/creative_compressed_iron_block"));

        ShapelessExtendedCraftRecipeBuilder.shapeless(ModBlocks.CREATIVE_COMPRESSOR, 1)
                .addIngredient(new OptionalItemIngredient(ModItems.CREATIVITY_CATALYST.getId()), 3)
                .addIngredient(new OptionalItemIngredient(ModBlocks.ADVANCED_AIR_COMPRESSOR.getId()), 4)
                .addIngredient(new OptionalItemIngredient(ModBlocks.ADVANCED_LIQUID_COMPRESSOR.getId()), 4)
                .addIngredient(new OptionalItemIngredient(ModBlocks.FLUX_COMPRESSOR.getId()), 4)
                .addIngredient(new OptionalItemIngredient(ModBlocks.SOLAR_COMPRESSOR.getId()), 4)
                .save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "extended_crafting/creative_compressor"));
    }

    private void buildMekanismRecipes(RecipeOutput consumer) {

        RecipeOutput output = consumer.withConditions(new ModLoadedCondition("mekanismgenerators"));

        ItemStackToChemicalRecipeBuilder.oxidizing(
                IngredientCreatorAccess.item().from(MekanismItems.REFINED_GLOWSTONE_INGOT.get(), 1),
                new ChemicalStack(ModChemicals.GLOWSTONE.getDelegate(), 10)
        ).build(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "oxidizing/glowstone"));

        ItemStackToChemicalRecipeBuilder.chemicalConversion(
                IngredientCreatorAccess.item().from(MekanismItems.REFINED_GLOWSTONE_INGOT.get(), 1),
                new ChemicalStack(ModChemicals.GLOWSTONE.getDelegate(), 10)
        ).build(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "chemical_conversion/glowstone"));

        ItemStackToChemicalRecipeBuilder.oxidizing(
                IngredientCreatorAccess.item().from(MekanismBlocks.REFINED_GLOWSTONE_BLOCK.get(), 1),
                new ChemicalStack(ModChemicals.GLOWSTONE.getDelegate(), 90)
        ).build(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "oxidizing/glowstone_block"));

        ItemStackToChemicalRecipeBuilder.chemicalConversion(
                IngredientCreatorAccess.item().from(MekanismBlocks.REFINED_GLOWSTONE_BLOCK.get(), 1),
                new ChemicalStack(ModChemicals.GLOWSTONE.getDelegate(), 90)
        ).build(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "chemical_conversion/glowstone_block"));

        ItemStackChemicalToItemStackRecipeBuilder.metallurgicInfusing(
                IngredientCreatorAccess.item().from(MekanismItems.REFINED_OBSIDIAN_INGOT.get(), 16),
                ChemicalStackIngredientCreator.INSTANCE.fromHolder(ModChemicals.GLOWSTONE.getDelegate(), 160),
                new ItemStack(ExtendedMekanismItems.VIBRANT_INGOT.get()),
                false
        ).build(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "metallurgic_infusing/vibrant_ingot"));

        NucleosynthesizingRecipeBuilder.nucleosynthesizing(
                IngredientCreatorAccess.item().from(ExtendedMekanismItems.VIBRANT_INGOT.get(), 32),
                ChemicalStackIngredientCreator.INSTANCE.fromHolder(MekanismChemicals.ANTIMATTER.getDelegate(), 500),
                new ItemStack(ExtendedMekanismItems.GRAVITEK_PLATING.get()),
                2000,
                false
        ).build(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "nucleosynthesizing/gravitek_plating"));

        ItemStackChemicalToItemStackRecipeBuilder.compressing(
                IngredientCreatorAccess.item().from(MekanismItems.ULTIMATE_CONTROL_CIRCUIT.get(), 16),
                ChemicalStackIngredientCreator.INSTANCE.fromHolder(MekanismChemicals.OSMIUM.getDelegate(), 400),
                new ItemStack(ExtendedMekanismItems.LAYERED_ULTIMATE_CONTROL_CIRCUIT.get()),
                false
        ).build(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "compressing/layered_ultimate_control_circuit"));

        NucleosynthesizingRecipeBuilder.nucleosynthesizing(
                IngredientCreatorAccess.item().from(ExtendedMekanismItems.LAYERED_ULTIMATE_CONTROL_CIRCUIT.get(), 32),
                ChemicalStackIngredientCreator.INSTANCE.fromHolder(MekanismChemicals.ANTIMATTER.getDelegate(), 1000),
                new ItemStack(ExtendedMekanismItems.GRAVITEK_CONTROL_CIRCUIT.get()),
                2000,
                false
        ).build(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "nucleosynthesizing/gravitek_control_circuit"));

        ItemStackChemicalToItemStackRecipeBuilder.compressing(
                IngredientCreatorAccess.item().from(MekanismItems.ATOMIC_ALLOY.get(), 16),
                ChemicalStackIngredientCreator.INSTANCE.fromHolder(MekanismChemicals.OSMIUM.getDelegate(), 400),
                new ItemStack(ExtendedMekanismItems.DENSE_ATOMIC_ALLOY.get()),
                false
        ).build(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "compressing/dense_atomic_alloy"));

        NucleosynthesizingRecipeBuilder.nucleosynthesizing(
                IngredientCreatorAccess.item().from(ExtendedMekanismItems.DENSE_ATOMIC_ALLOY.get(), 32),
                ChemicalStackIngredientCreator.INSTANCE.fromHolder(MekanismChemicals.ANTIMATTER.getDelegate(), 1000),
                new ItemStack(ExtendedMekanismItems.GRAVITEK_ALLOY.get()),
                2000,
                false
        ).build(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "nucleosynthesizing/gravitek_alloy"));

        ShapelessExtendedCraftRecipeBuilder.shapeless(ExtendedMekanismItems.GRAVITON_CORE.get(), 1)
                .addIngredient(new OptionalItemIngredient(MekanismItems.MODULE_GRAVITATIONAL_MODULATING.getId()), 1)
                .addIngredient(new OptionalItemIngredient(MekanismItems.SUPERMASSIVE_QIO_DRIVE.getId()), 1)
                .addIngredient(new OptionalItemIngredient(ExtendedMekanismItems.GRAVITEK_CONTROL_CIRCUIT.getId()), 4)
                .addIngredient(new OptionalItemIngredient(ExtendedMekanismItems.GRAVITEK_PLATING.getId()), 8)
                .addIngredient(new OptionalItemIngredient(ExtendedMekanismItems.GRAVITEK_ALLOY.getId()), 8)
                .save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "extended_crafting/graviton_core"));

        ShapelessExtendedCraftRecipeBuilder.shapeless(MekanismBlocks.CREATIVE_FLUID_TANK.get(), 1)
                .addIngredient(new OptionalItemIngredient(ModItems.CREATIVITY_CATALYST.getId()), 6)
                .addIngredient(new OptionalItemIngredient(MekanismBlocks.ULTIMATE_FLUID_TANK.getId()), 16)
                .save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "extended_crafting/creative_fluid_tank"));

        ShapelessExtendedCraftRecipeBuilder.shapeless(MekanismBlocks.CREATIVE_CHEMICAL_TANK.get(), 1)
                .addIngredient(new OptionalItemIngredient(ModItems.CREATIVITY_CATALYST.getId()), 6)
                .addIngredient(new OptionalItemIngredient(MekanismBlocks.ULTIMATE_CHEMICAL_TANK.getId()), 16)
                .save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "extended_crafting/creative_chemical_tank"));

        ShapelessExtendedCraftRecipeBuilder.shapeless(MekanismBlocks.CREATIVE_ENERGY_CUBE.get(), 1)
                .addIngredient(new OptionalItemIngredient(ModItems.CREATIVITY_CATALYST.getId()), 2)
                .addIngredient(new OptionalItemIngredient(MekanismBlocks.ULTIMATE_ENERGY_CUBE.getId()), 16)
                .save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "extended_crafting/creative_energy_cube"));

    }

    private void buildAE2Recipes(RecipeOutput consumer) {

        RecipeOutput output = consumer.withConditions(new ModLoadedCondition("ae2"));

        ShapelessExtendedCraftRecipeBuilder.shapeless(ExtendedAE2Items.LOGIC_ARRAY.get(), 1)
                .addIngredient(new OptionalItemIngredient(AEItems.LOGIC_PROCESSOR.id()), 32)
                .addIngredient(new OptionalItemIngredient(AEBlocks.ENERGY_CELL.id()), 4)
                .addIngredient(new OptionalItemIngredient(AEItems.CELL_COMPONENT_64K.id()), 1)
                .save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "extended_crafting/logic_array"));

        ShapelessExtendedCraftRecipeBuilder.shapeless(ExtendedAE2Items.LOGIC_MATRIX.get(), 1)
                .addIngredient(new OptionalItemIngredient(ExtendedAE2Items.LOGIC_ARRAY.getId()), 32)
                .addIngredient(new OptionalItemIngredient(AEBlocks.CONTROLLER.id()), 1)
                .addIngredient(new OptionalItemIngredient(AEBlocks.DENSE_ENERGY_CELL.id()), 4)
                .addIngredient(new OptionalItemIngredient(AEItems.CELL_COMPONENT_256K.id()), 1)
                .save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "extended_crafting/logic_matrix"));

        ShapelessExtendedCraftRecipeBuilder.shapeless(ExtendedAE2Items.CALCULATION_ARRAY.get(), 1)
                .addIngredient(new OptionalItemIngredient(AEItems.CALCULATION_PROCESSOR.id()), 32)
                .addIngredient(new OptionalItemIngredient(AEBlocks.ENERGY_CELL.id()), 4)
                .addIngredient(new OptionalItemIngredient(AEItems.CELL_COMPONENT_64K.id()), 1)
                .save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "extended_crafting/calculation_array"));

        ShapelessExtendedCraftRecipeBuilder.shapeless(ExtendedAE2Items.CALCULATION_MATRIX.get(), 1)
                .addIngredient(new OptionalItemIngredient(ExtendedAE2Items.CALCULATION_ARRAY.getId()), 32)
                .addIngredient(new OptionalItemIngredient(AEBlocks.CONTROLLER.id()), 1)
                .addIngredient(new OptionalItemIngredient(AEBlocks.DENSE_ENERGY_CELL.id()), 4)
                .addIngredient(new OptionalItemIngredient(AEItems.CELL_COMPONENT_256K.id()), 1)
                .save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "extended_crafting/calculation_matrix"));

        ShapelessExtendedCraftRecipeBuilder.shapeless(ExtendedAE2Items.ENGINEERING_ARRAY.get(), 1)
                .addIngredient(new OptionalItemIngredient(AEItems.ENGINEERING_PROCESSOR.id()), 32)
                .addIngredient(new OptionalItemIngredient(AEBlocks.ENERGY_CELL.id()), 4)
                .addIngredient(new OptionalItemIngredient(AEItems.CELL_COMPONENT_64K.id()), 1)
                .save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "extended_crafting/engineering_array"));

        ShapelessExtendedCraftRecipeBuilder.shapeless(ExtendedAE2Items.ENGINEERING_MATRIX.get(), 1)
                .addIngredient(new OptionalItemIngredient(ExtendedAE2Items.ENGINEERING_ARRAY.getId()), 32)
                .addIngredient(new OptionalItemIngredient(AEBlocks.CONTROLLER.id()), 1)
                .addIngredient(new OptionalItemIngredient(AEBlocks.DENSE_ENERGY_CELL.id()), 4)
                .addIngredient(new OptionalItemIngredient(AEItems.CELL_COMPONENT_256K.id()), 1)
                .save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "extended_crafting/engineering_matrix"));

        ShapelessExtendedCraftRecipeBuilder.shapeless(ExtendedAE2Items.STORAGE_TUNED_SINGULARITY.get(), 1)
                .addIngredient(new OptionalItemIngredient(AEItems.CELL_COMPONENT_256K.id()), 32)
                .addIngredient(new OptionalItemIngredient(AEBlocks.CONTROLLER.id()), 1)
                .addIngredient(new OptionalItemIngredient(AEBlocks.DENSE_ENERGY_CELL.id()), 4)
                .addIngredient(new OptionalItemIngredient(AEItems.SINGULARITY.id()), 8)
                .save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "extended_crafting/storage_tuned_singularity"));

        ShapelessExtendedCraftRecipeBuilder.shapeless(ExtendedAE2Items.NEURAL_COMPUTATION_BLOCK.get(), 1)
                .addIngredient(new OptionalItemIngredient(ExtendedAE2Items.LOGIC_MATRIX.getId()), 2)
                .addIngredient(new OptionalItemIngredient(ExtendedAE2Items.CALCULATION_MATRIX.getId()), 2)
                .addIngredient(new OptionalItemIngredient(ExtendedAE2Items.ENGINEERING_MATRIX.getId()), 2)
                .addIngredient(new OptionalItemIngredient(ExtendedEXAE2Items.CONCURRENT_MATRIX.getId()), 2)
                .addIngredient(new OptionalItemIngredient(ExtendedAE2Items.STORAGE_TUNED_SINGULARITY.getId()), 1)
                .addIngredient(new OptionalItemIngredient(AEBlocks.CONTROLLER.id()), 16)
                .save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "extended_crafting/neural_computation_block"));

        ShapelessExtendedCraftRecipeBuilder.shapeless(AEItems.CREATIVE_CELL.get(), 1)
                .addIngredient(new OptionalItemIngredient(ModItems.CREATIVITY_CATALYST.getId()), 6)
                .addIngredient(new OptionalItemIngredient(AEItems.ITEM_CELL_256K.id()), 16)
                .save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "extended_crafting/creative_ae2_cell"));

        ShapelessExtendedCraftRecipeBuilder.shapeless(AEBlocks.CREATIVE_ENERGY_CELL.item(), 1)
                .addIngredient(new OptionalItemIngredient(ModItems.CREATIVITY_CATALYST.getId()), 1)
                .addIngredient(new OptionalItemIngredient(AEBlocks.DENSE_ENERGY_CELL.id()), 32)
                .save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "extended_crafting/creative_ae2_energy_cell"));


    }

    private void buildEXAE2Recipes(RecipeOutput consumer) {

        RecipeOutput output = consumer.withConditions(new ModLoadedCondition("extendedae"));

        ShapelessExtendedCraftRecipeBuilder.shapeless(ExtendedEXAE2Items.CONCURRENT_ARRAY.get(), 1)
                .addIngredient(new OptionalItemIngredient(EAESingletons.CONCURRENT_PROCESSOR.getRegistryName()), 32)
                .addIngredient(new OptionalItemIngredient(AEBlocks.ENERGY_CELL.id()), 4)
                .addIngredient(new OptionalItemIngredient(AEItems.CELL_COMPONENT_64K.id()), 1)
                .save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "extended_crafting/concurrent_array"));

        ShapelessExtendedCraftRecipeBuilder.shapeless(ExtendedEXAE2Items.CONCURRENT_MATRIX.get(), 1)
                .addIngredient(new OptionalItemIngredient(ExtendedEXAE2Items.CONCURRENT_ARRAY.getId()), 32)
                .addIngredient(new OptionalItemIngredient(AEBlocks.CONTROLLER.id()), 1)
                .addIngredient(new OptionalItemIngredient(AEBlocks.DENSE_ENERGY_CELL.id()), 4)
                .addIngredient(new OptionalItemIngredient(AEItems.CELL_COMPONENT_256K.id()), 1)
                .save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "extended_crafting/concurrent_matrix"));

    }

    private void buildCreateRecipes(RecipeOutput consumer) {

        RecipeOutput output = consumer.withConditions(new ModLoadedCondition("create"));

        new SequencedAssemblyRecipeBuilder(ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "sequenced/digital_mechanism"))
                .require(AllItems.STURDY_SHEET.get()).transitionTo(ExtendedCreateItems.INCOMPLETE_DIGITAL_MECHANISM.get()).loops(16)
                .addStep(DeployerApplicationRecipe::new,
                        builder -> builder.require(SizedIngredient.of(AllItems.PRECISION_MECHANISM.get(), 1).ingredient()))
                .addStep(DeployerApplicationRecipe::new,
                        builder -> builder.require(SizedIngredient.of(AllItems.PRECISION_MECHANISM.get(), 1).ingredient()))
                .addStep(DeployerApplicationRecipe::new,
                        builder -> builder.require(SizedIngredient.of(AllItems.ELECTRON_TUBE.get(), 1).ingredient()))
                .addStep(DeployerApplicationRecipe::new,
                        builder -> builder.require(SizedIngredient.of(AllItems.ELECTRON_TUBE.get(), 1).ingredient()))
                .addStep(DeployerApplicationRecipe::new,
                        builder -> builder.require(SizedIngredient.of(AllItems.BRASS_SHEET.get(), 1).ingredient()))
                .addOutput(ExtendedCreateItems.DIGITAL_MECHANISM.get(), 1)
                .build(consumer);

        ShapelessExtendedCraftRecipeBuilder.shapeless(ExtendedCreateItems.INVENTIVE_MECHANISM.get(), 1)
                .addIngredient(new OptionalItemIngredient(ExtendedCreateItems.DIGITAL_MECHANISM.getId()), 4)
                .addIngredient(new OptionalItemIngredient(ExtendedCreateItems.INVENTIVE_ALLOY.getId()), 20)
                .addIngredient(new OptionalItemIngredient(ExtendedCreateItems.SUPER_FUEL.getId()), 8)
                .save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "extended_crafting/inventive_mechanism"));

        ShapelessExtendedCraftRecipeBuilder.shapeless(AllItems.CREATIVE_BLAZE_CAKE, 1)
                .addIngredient(new OptionalItemIngredient(ModItems.CREATIVITY_CATALYST.getId()), 1)
                .addIngredient(new OptionalItemIngredient(AllItems.BLAZE_CAKE.getId()), 16)
                .save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "extended_crafting/creative_blaze_cake"));

        ShapelessExtendedCraftRecipeBuilder.shapeless(AllBlocks.CREATIVE_MOTOR, 1)
                .addIngredient(new OptionalItemIngredient(ModItems.CREATIVITY_CATALYST.getId()), 6)
                .addIngredient(new OptionalItemIngredient(AllBlocks.STEAM_ENGINE.getId()), 16)
                .save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "extended_crafting/creative_motor"));

        ShapelessExtendedCraftRecipeBuilder.shapeless(AllBlocks.CREATIVE_FLUID_TANK, 1)
                .addIngredient(new OptionalItemIngredient(ModItems.CREATIVITY_CATALYST.getId()), 6)
                .addIngredient(new OptionalItemIngredient(AllBlocks.FLUID_TANK.getId()), 16)
                .save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "extended_crafting/create_creative_fluid_tank"));

        ShapelessExtendedCraftRecipeBuilder.shapeless(AllBlocks.CREATIVE_CRATE, 1)
                .addIngredient(new OptionalItemIngredient(ModItems.DENSE_CREATIVITY_CATALYST.getId()), 32)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(Items.CHEST)), 16)
                .save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "extended_crafting/creative_crate"));

        ShapelessExtendedCraftRecipeBuilder.shapeless(AllItems.WORLDSHAPER, 1)
                .addIngredient(new OptionalItemIngredient(ModItems.DENSE_CREATIVITY_CATALYST.getId()), 32)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(Items.NETHERITE_PICKAXE)), 4)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(Items.NETHERITE_AXE)), 4)
                .addIngredient(new OptionalItemIngredient(BuiltInRegistries.ITEM.getKey(Items.NETHERITE_SHOVEL)), 4)
                .save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "extended_crafting/creative_worldshaper"));

    }

    private void buildTwilightForestRecipes(RecipeOutput consumer) {

        RecipeOutput output = consumer.withConditions(new ModLoadedCondition("twilightforest"));

        ShapelessExtendedCraftRecipeBuilder.shapeless(ModItems.TWILIGHT_FRAGMENT.get(), 4)
                .addIngredient(new OptionalItemIngredient(TFBlocks.NAGA_TROPHY.getId()), 1)
                .addIngredient(new OptionalItemIngredient(TFBlocks.LICH_TROPHY.getId()), 1)
                .addIngredient(new OptionalItemIngredient(TFBlocks.MINOSHROOM_TROPHY.getId()), 1)
                .addIngredient(new OptionalItemIngredient(TFBlocks.HYDRA_TROPHY.getId()), 1)
                .addIngredient(new OptionalItemIngredient(TFBlocks.KNIGHT_PHANTOM_TROPHY.getId()), 1)
                .addIngredient(new OptionalItemIngredient(TFBlocks.UR_GHAST_TROPHY.getId()), 1)
                .addIngredient(new OptionalItemIngredient(TFBlocks.ALPHA_YETI_TROPHY.getId()), 1)
                .addIngredient(new OptionalItemIngredient(TFBlocks.SNOW_QUEEN_TROPHY.getId()), 1)
                .addIngredient(new OptionalItemIngredient(TFBlocks.QUEST_RAM_TROPHY.getId()), 1)
                .addIngredient(new OptionalItemIngredient(TFBlocks.IRONWOOD_BLOCK.getId()), 4)
                .addIngredient(new OptionalItemIngredient(TFBlocks.STEELEAF_BLOCK.getId()), 4)
                .addIngredient(new OptionalItemIngredient(TFBlocks.FIERY_BLOCK.getId()), 4)
                .addIngredient(new OptionalItemIngredient(TFBlocks.KNIGHTMETAL_BLOCK.getId()), 4)
                .addIngredient(new OptionalItemIngredient(TFBlocks.ARCTIC_FUR_BLOCK.getId()), 4)
                .save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "extended_crafting/twilight_fragment"));
    }

    private void buildAetherRecipes(RecipeOutput consumer) {

        RecipeOutput output = consumer.withConditions(new ModLoadedCondition("aether"));

        ShapelessExtendedCraftRecipeBuilder.shapeless(ModItems.AETHER_FRAGMENT.get(), 4)
                .addIngredient(new OptionalItemIngredient(AetherItems.BRONZE_DUNGEON_KEY.getId()), 1)
                .addIngredient(new OptionalItemIngredient(AetherItems.SILVER_DUNGEON_KEY.getId()), 1)
                .addIngredient(new OptionalItemIngredient(AetherItems.GOLD_DUNGEON_KEY.getId()), 1)
                .addIngredient(new OptionalItemIngredient(AetherBlocks.AMBROSIUM_BLOCK.getId()), 4)
                .addIngredient(new OptionalItemIngredient(AetherBlocks.ZANITE_BLOCK.getId()), 4)
                .addIngredient(new OptionalItemIngredient(AetherBlocks.ENCHANTED_GRAVITITE.getId()), 16)
                .save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "extended_crafting/aether_fragment"));
    }

    private void buildStorageDrawersRecipes(RecipeOutput consumer) {

        RecipeOutput output = consumer.withConditions(new ModLoadedCondition("storagedrawers"));

        ShapelessExtendedCraftRecipeBuilder.shapeless(com.jaquadro.minecraft.storagedrawers.core.ModItems.CREATIVE_STORAGE_UPGRADE.get(), 1)
                .addIngredient(new OptionalItemIngredient(ModItems.CREATIVITY_CATALYST.getId()), 4)
                .addIngredient(new OptionalItemIngredient(com.jaquadro.minecraft.storagedrawers.core.ModItems.NETHERITE_STORAGE_UPGRADE.getId()), 16)
                .save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "extended_crafting/creative_storage_upgrade"));

        ShapelessExtendedCraftRecipeBuilder.shapeless(com.jaquadro.minecraft.storagedrawers.core.ModItems.CREATIVE_VENDING_UPGRADE.get(), 1)
                .addIngredient(new OptionalItemIngredient(ModItems.DENSE_CREATIVITY_CATALYST.getId()), 32)
                .addIngredient(new OptionalItemIngredient(com.jaquadro.minecraft.storagedrawers.core.ModItems.NETHERITE_STORAGE_UPGRADE.getId()), 16)
                .save(output, ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID, "extended_crafting/creative_vending_upgrade"));

    }
}
