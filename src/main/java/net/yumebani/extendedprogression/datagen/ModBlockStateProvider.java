package net.yumebani.extendedprogression.datagen;

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.yumebani.extendedprogression.ExtendedProgressionMod;
import net.yumebani.extendedprogression.block.ModBlocks;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, ExtendedProgressionMod.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        simpleBlockWithItem(ModBlocks.EXTENDED_CRAFTER.get(),
                new ModelFile.UncheckedModelFile(modLoc("block/extended_crafter")));
    }
}
