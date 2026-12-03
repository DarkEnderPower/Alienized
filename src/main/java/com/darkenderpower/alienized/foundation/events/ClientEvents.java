package com.darkenderpower.alienized.foundation.events;

import com.darkenderpower.alienized.AllBlocks;
import com.darkenderpower.alienized.AllItems;
import com.darkenderpower.alienized.InternalClient;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.event.RenderTooltipEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;
import net.minecraftforge.fml.relauncher.Side;

@Mod.EventBusSubscriber(value = Side.CLIENT, modid = "@{MOD_ID}")
public class ClientEvents {

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.START) return;
        if(Minecraft.getMinecraft().world == null) return;

        InternalClient.overlayClient.update();
    }

    // ================================= Gui related ================================= //

    @SubscribeEvent
    public static void onDrawForegroundPost(GuiScreenEvent.DrawScreenEvent.Post event) {
        InternalClient.overlayClient.render();
    }

    @SubscribeEvent
    public static void onItemTooltip(RenderTooltipEvent.Pre event) {
        event.setCanceled(InternalClient.overlayClient.isVisible());
    }

    // ================================= Items and blocks visual registers ================================= //

    @SubscribeEvent
    public static void onModelRegister(ModelRegistryEvent event) {
        for(Item item : AllItems.ITEMS) {
            ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation(item.getRegistryName(), "inventory"));
        }

        for(Block block : AllBlocks.BLOCKS) {
            ModelLoader.setCustomModelResourceLocation(Item.getItemFromBlock(block), 0, new ModelResourceLocation(block.getRegistryName(), "inventory"));
        }
    }

    // ================================= Widgets related ================================= //

    @SubscribeEvent
    public static void clientDisconnectFromServer(FMLNetworkEvent.ClientDisconnectionFromServerEvent event) {
        InternalClient.overlayClient.clearWidgets();
    }

}
