package com.darkenderpower.alienized.widgetsTest;

import com.darkenderpower.alienized.foundation.network.packets.PacketHandler;
import com.darkenderpower.alienized.widgetsTest.widgetData.WidgetData;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;

import java.util.ArrayList;
import java.util.List;

public class ServerWidgetHandlerEntry {

    private final EntityPlayerMP player;
    private final List<WidgetServerEntry> widgets = new ArrayList<>();

    public ServerWidgetHandlerEntry(EntityPlayerMP player) {
        this.player = player;
    }

    public void update() {

    }

    public NBTTagCompound saveToDisk() {
        if(widgets.isEmpty()) {
            return new NBTTagCompound();
        }

        NBTTagList tagList = new NBTTagList();

        for (WidgetServerEntry entry : widgets) {
            NBTTagCompound entryNbt = new NBTTagCompound();

            entryNbt.putString("uuid", entry.uuid());
            entryNbt.putString("registryId", entry.registryId());
            entryNbt.putTag("data", entry.data().serializeNBT());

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

            widgets.add(new WidgetServerEntry(entryNbt.getString("uuid"), entryNbt.getString("registryId"), widgetData));
        }
    }

    public void addWidget(WidgetServerEntry widget) {
        widgets.add(widget);

        PacketHandler.INSTANCE.sendTo(new CreateWidgetOnClient(widget), player);

        //TODO UPDATE?
    }

    public void removeWidget(String uuid) {
        if(widgets.isEmpty()) return;

        int index = -1;
        int i = 0;
        for(WidgetServerEntry widget : widgets) {
            if(widget.uuid().equals(uuid)) {
                index = i;
                break;
            }
            i++;
        }

        if(index != -1) {
            widgets.remove(index);
        }
    }

}
