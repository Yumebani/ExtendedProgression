package net.yumebani.extendedprogression.block;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.yumebani.extendedprogression.ExtendedProgressionMod;

public class ModBlockEntities {

    public static final DeferredRegister<BlockEntityType<?>> blockEntityRegister =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, ExtendedProgressionMod.MODID);

    public static void register(IEventBus eventBus){
        blockEntityRegister.register(eventBus);
    }

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ExtendedCrafterEntity>> EXTENDED_CRAFTER_ENTITY =
            blockEntityRegister.register("extended_crafter_entity",
                    () -> BlockEntityType.Builder.of(ExtendedCrafterEntity::new,
                            ModBlocks.EXTENDED_CRAFTER.get()).build(null));
}
