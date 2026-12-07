package net.yumebani.extendedprogression.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.yumebani.extendedprogression.ExtendedProgressionMod;
import net.yumebani.extendedprogression.item.*;

public class ModItemModelProvider extends ItemModelProvider {

    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, ExtendedProgressionMod.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {

        simpleItem(ModItems.CREATIVITY_CATALYST);
        simpleItem(ModItems.DENSE_CREATIVITY_CATALYST);

        simpleItem(ModItems.NUTRITIONAL_SUSTENANCE_PACK);
        simpleItem(ModItems.CRABBY_SUSTENANCE_PACK);
        simpleItem(ModItems.DELIGHTFUL_SUSTENANCE_PACK);
        simpleItem(ModItems.ENDER_SUSTENANCE_PACK);
        simpleItem(ModItems.NETHER_SUSTENANCE_PACK);
        simpleItem(ModItems.MINERS_SUSTENANCE_PACK);

        simpleItem(ModItems.TWILIGHT_FRAGMENT);
        simpleItem(ModItems.AETHER_FRAGMENT);

        simpleItem(ExtendedMekanismItems.LAYERED_ULTIMATE_CONTROL_CIRCUIT);
        simpleItem(ExtendedMekanismItems.GRAVITEK_CONTROL_CIRCUIT);
        simpleItem(ExtendedMekanismItems.VIBRANT_INGOT);
        simpleItem(ExtendedMekanismItems.GRAVITEK_PLATING);
        simpleItem(ExtendedMekanismItems.DENSE_ATOMIC_ALLOY);
        simpleItem(ExtendedMekanismItems.GRAVITEK_ALLOY);
        simpleItem(ExtendedMekanismItems.GRAVITON_CORE);

        simpleItem(ExtendedPneumaticItems.ULTRACOMPRESSED_IRON_INGOT);
        simpleItem(ExtendedPneumaticItems.HYPER_PNEUMATIC_CYLINDER);
        simpleItem(ExtendedPneumaticItems.EMPTY_COMPUTATIONAL_MODULE);
        simpleItem(ExtendedPneumaticItems.UNASSEMBLED_COMPUTATION_MODULE);
        simpleItem(ExtendedPneumaticItems.COMPUTATION_MODULE);
        simpleItem(ExtendedPneumaticItems.COMPUTATION_BOARD);
        simpleItem(ExtendedPneumaticItems.ATOM_COMPRESSOR);

        simpleItem(ExtendedAE2Items.CALCULATION_ARRAY);
        simpleItem(ExtendedAE2Items.CALCULATION_MATRIX);
        simpleItem(ExtendedAE2Items.LOGIC_ARRAY);
        simpleItem(ExtendedAE2Items.LOGIC_MATRIX);
        simpleItem(ExtendedAE2Items.ENGINEERING_ARRAY);
        simpleItem(ExtendedAE2Items.ENGINEERING_MATRIX);
        simpleItem(ExtendedAE2Items.STORAGE_TUNED_SINGULARITY);
        simpleItem(ExtendedAE2Items.NEURAL_COMPUTATION_BLOCK);

        simpleItem(ExtendedEXAE2Items.CONCURRENT_ARRAY);
        simpleItem(ExtendedEXAE2Items.CONCURRENT_MATRIX);

        simpleItem(ExtendedCreateItems.DIGITAL_MECHANISM);
        simpleItem(ExtendedCreateItems.INCOMPLETE_DIGITAL_MECHANISM);
        simpleItem(ExtendedCreateItems.INVENTIVE_ALLOY);
        simpleItem(ExtendedCreateItems.SUPER_FUEL);
        simpleItem(ExtendedCreateItems.INVENTIVE_MECHANISM);

    }

    private ItemModelBuilder simpleItem (DeferredHolder<Item, ?> item){
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.fromNamespaceAndPath("minecraft", "item/generated")).texture("layer0",
                ResourceLocation.fromNamespaceAndPath(ExtendedProgressionMod.MODID,"item/" + item.getId().getPath()));
    }

}
