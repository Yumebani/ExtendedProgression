package net.yumebani.extendedprogression;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.yumebani.extendedprogression.block.ModBlockEntities;
import net.yumebani.extendedprogression.block.ModBlocks;
import net.yumebani.extendedprogression.chemicals.ModChemicals;
import net.yumebani.extendedprogression.item.ModItems;
import net.yumebani.extendedprogression.recipe.ModIngredientTypes;
import net.yumebani.extendedprogression.recipe.ModRecipes;
import net.yumebani.extendedprogression.screen.ModMenuTypes;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(ExtendedProgressionMod.MODID)
public class ExtendedProgressionMod {

    public static final String MODID = "extendedprogression";

    public ExtendedProgressionMod(IEventBus modEventBus, ModContainer modContainer) {

        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModChemicals.register(modEventBus);
        ModIngredientTypes.register(modEventBus);
        ModRecipes.register(modEventBus);

        ModBlockEntities.register(modEventBus);
        ModMenuTypes.register(modEventBus);

        CreativeModeTabs.register(modEventBus);
    }
}
