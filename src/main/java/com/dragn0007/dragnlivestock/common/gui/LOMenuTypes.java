package com.dragn0007.dragnlivestock.common.gui;

import com.dragn0007.dragnlivestock.LivestockOverhaul;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class LOMenuTypes {
    public static final DeferredRegister<MenuType<?>> MENU_TYPES = DeferredRegister.create(Registries.MENU, LivestockOverhaul.MODID);
    public static final DeferredHolder<MenuType<?>, MenuType<OHorseMenu>> O_HORSE_MENU = MENU_TYPES.register("ohorse_menu",  () -> IMenuTypeExtension.create(OHorseMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<OMountMenu>> O_MOUNT_MENU = MENU_TYPES.register("omount_menu",  () -> IMenuTypeExtension.create(OMountMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<OMuleMenu>> O_MULE_MENU = MENU_TYPES.register("omule_menu", () -> IMenuTypeExtension.create( OMuleMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<ODonkeyMenu>> O_DONKEY_MENU = MENU_TYPES.register("odonkey_menu",  () -> IMenuTypeExtension.create(ODonkeyMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<OCamelMenu>> O_CAMEL_MENU = MENU_TYPES.register("ocamel_menu",  () -> IMenuTypeExtension.create(OCamelMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<CaribouMenu>> O_CARIBOU_MENU = MENU_TYPES.register("ocaribou_menu",  () -> IMenuTypeExtension.create(CaribouMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<OxMenu>> OX_MENU = MENU_TYPES.register("ox_menu",  () -> IMenuTypeExtension.create(OxMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<UnicornMenu>> UNICORN_MENU = MENU_TYPES.register("unicorn_menu",  () -> IMenuTypeExtension.create(UnicornMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<HugeWagonMenu>> HUGE_INVENTORY_WAGON = MENU_TYPES.register("huge_wagon",  () -> IMenuTypeExtension.create(HugeWagonMenu::new)); //104
    public static final DeferredHolder<MenuType<?>, MenuType<LargeWagonMenu>> LARGE_INVENTORY_WAGON = MENU_TYPES.register("large_wagon",  () -> IMenuTypeExtension.create(LargeWagonMenu::new)); //54
    public static final DeferredHolder<MenuType<?>, MenuType<DefaultWagonMenu>> DEFAULT_INVENTORY_WAGON = MENU_TYPES.register("default_wagon",  () -> IMenuTypeExtension.create(DefaultWagonMenu::new)); //36
    public static final DeferredHolder<MenuType<?>, MenuType<SmallWagonMenu>> SMALL_INVENTORY_WAGON = MENU_TYPES.register("small_wagon",  () -> IMenuTypeExtension.create(SmallWagonMenu::new)); //18
    public static final DeferredHolder<MenuType<?>, MenuType<TinyWagonMenu>> TINY_INVENTORY_WAGON = MENU_TYPES.register("tiny_wagon",  () -> IMenuTypeExtension.create(TinyWagonMenu::new)); //9
    public static final DeferredHolder<MenuType<?>, MenuType<LumberWagonMenu>> LUMBER_WAGON = MENU_TYPES.register("lumber_wagon",  () -> IMenuTypeExtension.create(LumberWagonMenu::new));
    public static final DeferredHolder<MenuType<?>, MenuType<MiningCartMenu>> MINING_CART = MENU_TYPES.register("mining_cart", () -> IMenuTypeExtension.create(MiningCartMenu::new));
    public static void register(IEventBus eventBus) {MENU_TYPES.register(eventBus);}
}
