package com.upgrader;

import net.minecraft.item.Item;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod(
    modid = "upgrader",
    name = "Upgrader",
    version = "1.0",
    acceptedMinecraftVersions = "[1.12.2]"
)
@Mod.EventBusSubscriber
public class UpgraderMod {

    public static final Item UPGRADER = new Item()
        .setRegistryName("upgrader", "upgrader")
        .setUnlocalizedName("upgrader.upgrader")
        .setCreativeTab(CreativeTabs.TOOLS)
        .setMaxStackSize(1);

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        event.getRegistry().register(UPGRADER);
    }
}
