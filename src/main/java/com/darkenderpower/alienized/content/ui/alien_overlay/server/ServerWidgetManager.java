package com.darkenderpower.alienized.content.ui.alien_overlay.server;

import com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetData.WidgetData;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;

import java.util.HashMap;
import java.util.Map;


public class ServerWidgetManager {

    public final Map<EntityPlayerMP, ServerWidgetHandler> widgetHandlers = new HashMap<>();

    //todo remove?
    public void update() {
        //widgetHandlers.forEach((_, handler) -> handler.update());
    }

    public void newHandler(EntityPlayerMP player) {
        if(widgetHandlers.containsKey(player)) return;

        widgetHandlers.put(player, new ServerWidgetHandler(player));
    }

    public void removeHandler(EntityPlayerMP player) {
        widgetHandlers.remove(player);
    }

    public NBTTagCompound saveToDiskForAPlayer(EntityPlayerMP player) {
        return widgetHandlers.get(player).saveToDisk();
    }

    public void loadFromDiskForAPlayer(EntityPlayerMP player, NBTTagCompound nbt) {
        widgetHandlers.get(player).loadFromDisk(nbt);
    }

    public void addWidget(EntityPlayerMP player, String uuid, String registryId, WidgetData data) {
        widgetHandlers.get(player).addWidget(uuid, registryId, data);
    }

    public void removeWidget(EntityPlayerMP player, String uuid) {
        widgetHandlers.get(player).removeServerWidget(uuid);
    }

    public void sendWidgetsToClient(EntityPlayerMP player) {
        widgetHandlers.get(player).sendWidgetsToClient(player);
    }

    public void newWidgetData(EntityPlayerMP player, String uuid, String dataName, NBTTagCompound nbt) {
        widgetHandlers.get(player).newWidgetData(uuid, dataName, nbt);
    }

}
