package com.darkenderpower.alienized.test.widgetsTest;

import com.darkenderpower.alienized.Alienized;
import com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetRegistry.WidgetRegister;
import com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetRegistry.WidgetRegistryEntry;
import com.darkenderpower.alienized.foundation.network.packets.PacketHandler;
import com.darkenderpower.alienized.foundation.network.packets.all_packets.NewWidgetPacket;
import com.darkenderpower.alienized.foundation.ui.utils.Area;
import com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetData.AllDataTypes;

import java.util.UUID;

public class TimedClient {

    public static void testNewWidget() {
        newWidget(WidgetRegister.getById(Alienized.asName("widgetTest")), new Area(39, 10, 45, 152));
    }

    public static void newWidget(WidgetRegistryEntry<?> widgetRegistryEntry, Area area) {
        UUID uuid = UUID.randomUUID();

        widgetRegistryEntry.widgetData()
            .data(Alienized.asName("x"), AllDataTypes.IntData, area.getX())
            .data(Alienized.asName("y"), AllDataTypes.IntData, area.getY())
            .data(Alienized.asName("width"), AllDataTypes.IntData, area.getWidth())
            .data(Alienized.asName("height"), AllDataTypes.IntData, area.getHeight());

        PacketHandler.INSTANCE.sendToServer(
            new NewWidgetPacket(uuid.toString(), Alienized.asName("widgetTest"), widgetRegistryEntry.widgetData()));
    }

}
