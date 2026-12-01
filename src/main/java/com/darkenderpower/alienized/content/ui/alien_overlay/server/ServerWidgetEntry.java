package com.darkenderpower.alienized.content.ui.alien_overlay.server;

import com.darkenderpower.alienized.foundation.network.packets.PacketHandler;
import com.darkenderpower.alienized.foundation.network.packets.all_packets.UpdateClientWidgetDataPacket;
import com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetData.IData;
import com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetData.WidgetData;

public class ServerWidgetEntry {

    private final ServerWidgetHandler handler;
    private final String uuid;
    private final String registryId;
    private final WidgetData data;
    private final WidgetData lastData;

    ServerWidgetEntry(ServerWidgetHandler handler, String uuid, String registryId, WidgetData data) {
        this.handler = handler;
        this.uuid = uuid;
        this.registryId = registryId;
        this.data = data;

        lastData = data;
    }

    public <T> void detectAndSendChangesForData(String dataName) {
        IData<T> d = (IData<T>) lastData.getData(dataName);
        IData<T> d1 = (IData<T>) data.getData(dataName);

        if(d != null && d1 != null) {
            if(d.compare(d1.getData())) {
                PacketHandler.INSTANCE.sendTo(new UpdateClientWidgetDataPacket(uuid, dataName, d1), handler.getPlayer());

                d.setData(d1.getData());
            }
        }
    }

    public ServerWidgetHandler getHandler() {
        return handler;
    }

    public String getUuid() {
        return uuid;
    }

    public String getRegistryId() {
        return registryId;
    }

    public WidgetData getData() {
        return data;
    }

}
