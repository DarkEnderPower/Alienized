package com.darkenderpower.alienized.foundation.events;

import com.darkenderpower.alienized.Alienized;
import com.darkenderpower.alienized.InternalClient;
import com.darkenderpower.alienized.InternalServer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.CompressedStreamTools;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

@Mod.EventBusSubscriber
public class CommonEvents {

    @SubscribeEvent
    public static void serverTick(TickEvent.ServerTickEvent event) {
        if (event.phase == TickEvent.Phase.START) return;

        InternalServer.overlayServer.update();
    }

    // ================================= Widgets related ================================= //

    @SubscribeEvent
    public static void onPlayerLogout(net.minecraftforge.fml.common.gameevent.PlayerEvent.PlayerLoggedOutEvent event) {
        EntityPlayerMP player = (EntityPlayerMP) event.player;
        InternalServer.overlayServer.removeHandler(player);
    }

    @SubscribeEvent
    public static void onPlayerLoad(PlayerEvent.LoadFromFile event) {
        EntityPlayerMP player = (EntityPlayerMP) event.getEntityPlayer();
        InternalServer.overlayServer.createHandler(player);

        File file = event.getPlayerFile(Alienized.asName("widgets"));
        if (!file.exists()) return;

        try (FileInputStream fis = new FileInputStream(file)) {
            NBTTagCompound nbt = CompressedStreamTools.readCompressed(fis);

            InternalServer.overlayServer.loadFromDiskForAPlayer(player, nbt);
        } catch (IOException e) {
            // Log the error
        }
    }

    @SubscribeEvent
    public static void onPlayerSave(PlayerEvent.SaveToFile event) {
        File file = event.getPlayerFile(Alienized.asName("widgets"));
        NBTTagCompound nbt = InternalServer.overlayServer.saveWidgetsToDiskForAPlayer((EntityPlayerMP) event.getEntityPlayer());

        try (FileOutputStream fos = new FileOutputStream(file)) {
            CompressedStreamTools.writeCompressed(nbt, fos);
        } catch (IOException e) {
            // Log the error
        }
    }

}
