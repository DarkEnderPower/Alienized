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

        WidgetData widgetData = new WidgetData();
        widgetData.data(widgetRegistryEntry.dataList());

        widgetData.data(Alienized.asName("x"), new IntData(area.getX()));
        widgetData.data(Alienized.asName("y"), new IntData(area.getY()));
        widgetData.data(Alienized.asName("width"), new IntData(area.getWidth()));
        widgetData.data(Alienized.asName("height"), new IntData(area.getHeight()));

        PacketHandler.INSTANCE.sendToServer(
            new NewWidgetPacket(uuid.toString(), Alienized.asName("widgetTest"), widgetData));
    }


}
