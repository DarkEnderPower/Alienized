package com.darkenderpower.alienized.widgetsTest;

import com.darkenderpower.alienized.Alienized;
import com.darkenderpower.alienized.foundation.network.packets.PacketHandler;
import com.darkenderpower.alienized.foundation.ui.utils.Area;
import com.darkenderpower.alienized.widgetsTest.widgetData.IntData;
import com.darkenderpower.alienized.widgetsTest.widgetData.WidgetData;

import java.util.UUID;

public class TimedClient {

    public static void testNewWidget() {
        newWidget(WidgetRegister.getById(Alienized.asName("widgetTest")), new Area(40, 40, 40, 40));
    }

    public static void newWidget(WidgetRegistryEntry<?> widgetRegistryEntry, Area area) {
        UUID uuid = UUID.randomUUID();

        widgetRegistryEntry.widgetData()
            .intData("x", area.getX())
            .intData("y", area.getY())
            .intData("width", area.getWidth())
            .intData("height", area.getHeight());

        PacketHandler.INSTANCE.sendToServer(
            new NewWidgetPacket(uuid.toString(), Alienized.asName("widgetTest"), widgetRegistryEntry.widgetData()));
    }

}
