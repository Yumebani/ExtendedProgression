package net.yumebani.extendedprogression;


import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.yumebani.extendedprogression.block.ModBlocks;
import net.yumebani.extendedprogression.item.*;

public class CreativeModeTabs {

    public static final DeferredRegister<CreativeModeTab> tabRegister =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ExtendedProgressionMod.MODID);

    public static void register(IEventBus eventBus){
        tabRegister.register(eventBus);
    }

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MATERIALS_TAB = tabRegister.register("extended_progression_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.CREATIVITY_CATALYST))
                    .title(Component.translatable("creativetab.extended_progression"))
                    .displayItems(CreativeModeTabs::registerMaterialsTabItems)
                    .build());

    private static void registerMaterialsTabItems(CreativeModeTab.ItemDisplayParameters parameters, CreativeModeTab.Output output) {

        output.accept(ModBlocks.EXTENDED_CRAFTER.get());
        output.accept(ModItems.CREATIVITY_CATALYST.get());
        output.accept(ModItems.DENSE_CREATIVITY_CATALYST.get());

        if (ModList.get().isLoaded("nutritionalplan")){
            output.accept(ModItems.NUTRITIONAL_SUSTENANCE_PACK.get());
        }
        if (ModList.get().isLoaded("crabbersdelight")){
            output.accept(ModItems.CRABBY_SUSTENANCE_PACK.get());
        }
        if (ModList.get().isLoaded("ends_delight")){
            output.accept(ModItems.ENDER_SUSTENANCE_PACK.get());
        }
        if (ModList.get().isLoaded("farmersdelight")){
            output.accept(ModItems.DELIGHTFUL_SUSTENANCE_PACK.get());
        }
        if (ModList.get().isLoaded("minersdelight")){
            output.accept(ModItems.MINERS_SUSTENANCE_PACK.get());
        }
        if (ModList.get().isLoaded("mynethersdelight")){
            output.accept(ModItems.NETHER_SUSTENANCE_PACK.get());
        }

        if (ModList.get().isLoaded("mekanismgenerators")){
            output.accept(ExtendedMekanismItems.DENSE_ATOMIC_ALLOY.get());
            output.accept(ExtendedMekanismItems.GRAVITEK_ALLOY.get());
            output.accept(ExtendedMekanismItems.LAYERED_ULTIMATE_CONTROL_CIRCUIT.get());
            output.accept(ExtendedMekanismItems.GRAVITEK_CONTROL_CIRCUIT.get());
            output.accept(ExtendedMekanismItems.VIBRANT_INGOT.get());
            output.accept(ExtendedMekanismItems.GRAVITEK_PLATING.get());
            output.accept(ExtendedMekanismItems.GRAVITON_CORE.get());
        }
        if (ModList.get().isLoaded("pneumaticcraft")){
            output.accept(ExtendedPneumaticItems.EMPTY_COMPUTATIONAL_MODULE.get());
            output.accept(ExtendedPneumaticItems.UNASSEMBLED_COMPUTATION_MODULE.get());
            output.accept(ExtendedPneumaticItems.COMPUTATION_MODULE.get());
            output.accept(ExtendedPneumaticItems.COMPUTATION_BOARD.get());
            output.accept(ExtendedPneumaticItems.ULTRACOMPRESSED_IRON_INGOT.get());
            output.accept(ExtendedPneumaticItems.HYPER_PNEUMATIC_CYLINDER.get());
            output.accept(ExtendedPneumaticItems.ATOM_COMPRESSOR.get());
        }
        if (ModList.get().isLoaded("ae2")){
            output.accept(ExtendedAE2Items.LOGIC_ARRAY.get());
            output.accept(ExtendedAE2Items.LOGIC_MATRIX.get());
            output.accept(ExtendedAE2Items.CALCULATION_ARRAY.get());
            output.accept(ExtendedAE2Items.CALCULATION_MATRIX.get());
            output.accept(ExtendedAE2Items.ENGINEERING_ARRAY.get());
            output.accept(ExtendedAE2Items.ENGINEERING_MATRIX.get());
            output.accept(ExtendedAE2Items.STORAGE_TUNED_SINGULARITY.get());
            output.accept(ExtendedAE2Items.NEURAL_COMPUTATION_BLOCK.get());
        }
        if (ModList.get().isLoaded("extendedae")){
            output.accept(ExtendedEXAE2Items.CONCURRENT_ARRAY.get());
            output.accept(ExtendedEXAE2Items.CONCURRENT_MATRIX.get());
        }
        if (ModList.get().isLoaded("create")){
            output.accept(ExtendedCreateItems.DIGITAL_MECHANISM.get());
            output.accept(ExtendedCreateItems.INVENTIVE_ALLOY.get());
            output.accept(ExtendedCreateItems.SUPER_FUEL.get());
            output.accept(ExtendedCreateItems.INVENTIVE_MECHANISM.get());
        }

        if (ModList.get().isLoaded("twilightforest")){
            output.accept(ModItems.TWILIGHT_FRAGMENT.get());
        }
        if (ModList.get().isLoaded("aether")){
            output.accept(ModItems.AETHER_FRAGMENT.get());
        }
    }
}
