package com.darkenderpower.alienized.widgetsTest;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;

import java.util.HashMap;
import java.util.Map;


public class ServerWidgetHandler {

    public final Map<EntityPlayerMP, ServerWidgetHandlerEntry> widgetHandlers = new HashMap<>();

    public void newHandler(EntityPlayerMP player) {
        if(widgetHandlers.containsKey(player)) return;

        widgetHandlers.put(player, new ServerWidgetHandlerEntry(player));
    }

    public void removeHandler(EntityPlayerMP player) {
        widgetHandlers.remove(player);
    }

    public void update() {
        widgetHandlers.forEach((_, handler) -> handler.update());
    }

    public NBTTagCompound saveToDiskForAPlayer(EntityPlayerMP player) {
        return widgetHandlers.get(player).saveToDisk();
    }

    public void loadFromDiskForAPlayer(EntityPlayerMP player, NBTTagCompound nbt) {
        widgetHandlers.get(player).loadFromDisk(nbt);
    }

    public void addWidget(EntityPlayerMP player, WidgetServerEntry widget) {
        widgetHandlers.get(player).addWidget(widget);
    }

    public void removeWidget(EntityPlayerMP player, String uuid) {
        widgetHandlers.get(player).removeWidget(uuid);
    }

}
