package net.yumebani.extendedprogression.events;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.yumebani.extendedprogression.ExtendedProgressionMod;
import net.yumebani.extendedprogression.block.ModBlockEntities;

@EventBusSubscriber(modid = ExtendedProgressionMod.MODID, bus = EventBusSubscriber.Bus.MOD)
public class ModEvents {

    @SubscribeEvent
    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(
                Capabilities.ItemHandler.BLOCK,
                ModBlockEntities.EXTENDED_CRAFTER_ENTITY.get(),
                (entity, side) -> entity != null ? entity.getItemHandler(side) : null
        );
    }
}
