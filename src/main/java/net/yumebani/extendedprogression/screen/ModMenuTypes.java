package net.yumebani.extendedprogression.screen;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.network.IContainerFactory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.yumebani.extendedprogression.ExtendedProgressionMod;

public class ModMenuTypes {

    public static final DeferredRegister<MenuType<?>> MenusRegister =
            DeferredRegister.create(Registries.MENU, ExtendedProgressionMod.MODID);

    private static <T extends AbstractContainerMenu>DeferredHolder<MenuType<?>, MenuType<T>> registerMenuType(String name, IContainerFactory<T> factory){
        return MenusRegister.register(name, () -> IMenuTypeExtension.create(factory));
    }

    public static void register(IEventBus eventBus){
        MenusRegister.register(eventBus);
    }

    public static final DeferredHolder<MenuType<?>, MenuType<ExtendedCrafterMenu>> EXTENDED_CRAFTER_MENU =
            registerMenuType("extended_crafter_menu", ExtendedCrafterMenu::new);
}
