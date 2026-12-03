package com.darkenderpower.alienized.content.ui.alien_overlay.server;

import com.darkenderpower.alienized.foundation.network.packets.PacketHandler;
import com.darkenderpower.alienized.foundation.network.packets.all_packets.CreateWidgetOnClient;
import com.darkenderpower.alienized.foundation.network.packets.all_packets.RemoveWidgetOnClient;
import com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetData.WidgetData;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;

import java.util.ArrayList;
import java.util.List;

public class ServerWidgetHandler {

    private final EntityPlayerMP player;
    private final List<ServerWidgetEntry> widgets = new ArrayList<>();

    public ServerWidgetHandler(EntityPlayerMP player) {
        this.player = player;
    }

    public void update() {
        widgets.forEach(ServerWidgetEntry::update);
    }

    public NBTTagCompound saveToDisk() {
        if(widgets.isEmpty()) {
            return new NBTTagCompound();
        }

        NBTTagList tagList = new NBTTagList();

        for (ServerWidgetEntry entry : widgets) {
            NBTTagCompound entryNbt = new NBTTagCompound();

            entryNbt.putString("uuid", entry.getUuid());
            entryNbt.putString("registryId", entry.getRegistryId());
            entryNbt.putTag("data", entry.getData().serializeNBT());

            tagList.appendTag(entryNbt);
        }

        NBTTagCompound nbt = new NBTTagCompound();
        nbt.putTag("widgets", tagList);

        return nbt;
    }

    public void loadFromDisk(NBTTagCompound nbt) {
        widgets.clear();

        NBTTagList tagList = (NBTTagList) nbt.getTag("widgets");

        if(tagList == null) {
            return;
        }

        for(int i = 0; i < tagList.tagCount(); i++) {
            NBTTagCompound entryNbt = tagList.getCompoundTagAt(i);

            WidgetData widgetData = new WidgetData();
            widgetData.deserializeNBT((NBTTagCompound) entryNbt.getTag("data"));

            widgets.add(new ServerWidgetEntry(this, entryNbt.getString("uuid"), entryNbt.getString("registryId"), widgetData));
        }
    }

    //TODO CHANGE
    public void createWidget(String uuid, String registryId, WidgetData data) {
        widgets.add(new ServerWidgetEntry(this, uuid, registryId, data));

        PacketHandler.INSTANCE.sendTo(new CreateWidgetOnClient(uuid, registryId, data), player);
    }

    public ServerWidgetEntry getServerWidget(String uuid) {
        for(ServerWidgetEntry entry : widgets) {
            if(entry.getUuid().equals(uuid)) {
                return entry;
            }
        }

        return null;
    }

    public void removeWidget(String uuid) {
        if(widgets.isEmpty()) return;

        int index = -1;
        int i = 0;
        for(ServerWidgetEntry widget : widgets) {
            if(widget.getUuid().equals(uuid)) {
                index = i;
                break;
            }
            i++;
        }

        if(index != -1) {
            widgets.remove(index);
        }

        PacketHandler.INSTANCE.sendTo(new RemoveWidgetOnClient(uuid), player);
    }

    public void sendWidgetsToClient(EntityPlayerMP player) {
        for(ServerWidgetEntry entry : widgets) {
            PacketHandler.INSTANCE.sendTo(new CreateWidgetOnClient(entry.getUuid(), entry.getRegistryId(), entry.getData()), player);
        }
    }

    public void newWidgetData(String uuid, String dataName, NBTTagCompound nbt) {
        ServerWidgetEntry entry = getServerWidget(uuid);
        entry.getData().getData(dataName).deserializeNBT(nbt);
        entry.detectAndSendChangesForData(dataName);
    }

    public EntityPlayerMP getPlayer() {
        return player;
    }

}
