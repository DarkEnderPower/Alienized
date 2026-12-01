package com.darkenderpower.alienized.foundation.events;

import com.darkenderpower.alienized.AllBlocks;
import com.darkenderpower.alienized.AllItems;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraftforge.common.config.Config;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber
public class BothSideEvents {

    @SubscribeEvent
    public static void onConfigChanged(ConfigChangedEvent.OnConfigChangedEvent event) {
        if (event.getModID().equals("@{MOD_ID}")) {
            ConfigManager.sync("@{MOD_ID}", Config.Type.INSTANCE);
        }
    }

    // ================================= Items and blocks registers ================================= //

    @SubscribeEvent
    public static void onItemRegister(RegistryEvent.Register<Item> event) {
        for (Item item : AllItems.ITEMS) {
            event.getRegistry().register(item);
        }
    }

    @SubscribeEvent
    public static void onBlockRegister(RegistryEvent.Register<Block> event) {
        for (Block block : AllBlocks.BLOCKS) {
            event.getRegistry().register(block);
        }
    }

}
