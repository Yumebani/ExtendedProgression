package net.yumebani.extendedprogression.chemicals;

import mekanism.api.MekanismAPI;
import mekanism.api.chemical.Chemical;
import mekanism.api.chemical.ChemicalBuilder;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.yumebani.extendedprogression.ExtendedProgressionMod;

public class ModChemicals {

    public static final DeferredRegister<Chemical> chemicalRegistery =
            DeferredRegister.create(MekanismAPI.CHEMICAL_REGISTRY_NAME, ExtendedProgressionMod.MODID);

    public static void register(IEventBus modBus) {
        chemicalRegistery.register(modBus);
    }

    public static final DeferredHolder<Chemical, Chemical> GLOWSTONE = chemicalRegistery.register(
            "glowstone",
            () -> new Chemical(ChemicalBuilder.builder()
                    .tint(0xFFEA8F)
            )
    );
}

