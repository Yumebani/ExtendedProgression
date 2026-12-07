package net.yumebani.extendedprogression.events;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.yumebani.extendedprogression.ExtendedProgressionMod;
import net.yumebani.extendedprogression.screen.ExtendedCrafterScreen;
import net.yumebani.extendedprogression.screen.ModMenuTypes;

@EventBusSubscriber(modid = ExtendedProgressionMod.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientEvents {

    @SubscribeEvent
    public static void menuScreensEvent(RegisterMenuScreensEvent event)
    {
        event.register(ModMenuTypes.EXTENDED_CRAFTER_MENU.get(), ExtendedCrafterScreen::new);
    }
}
