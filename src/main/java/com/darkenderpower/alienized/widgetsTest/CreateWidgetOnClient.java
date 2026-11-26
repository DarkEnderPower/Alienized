package com.darkenderpower.alienized.widgetsTest;

import com.darkenderpower.alienized.Internal;
import com.darkenderpower.alienized.foundation.network.packets.ClientPacketBase;
import com.darkenderpower.alienized.widgetsTest.widgetData.WidgetData;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class CreateWidgetOnClient
    extends ClientPacketBase<CreateWidgetOnClient> {

    private WidgetServerEntry widgetServerEntry;

    public CreateWidgetOnClient() {
    }

    public CreateWidgetOnClient(WidgetServerEntry widgetServerEntry) {
        this.widgetServerEntry = widgetServerEntry;
    }

    @Override
    public void toBytes(ByteBuf buf) {
        ByteBufUtils.writeUTF8String(buf, widgetServerEntry.uuid());
        ByteBufUtils.writeUTF8String(buf, widgetServerEntry.registryId());
        ByteBufUtils.writeTag(buf, widgetServerEntry.data().serializeNBT());
    }

    @Override
    public void fromBytes(ByteBuf buf) {
        String uuid = ByteBufUtils.readUTF8String(buf);
        String registryId = ByteBufUtils.readUTF8String(buf);
        WidgetData widgetData = new WidgetData();
        widgetData.deserializeNBT(ByteBufUtils.readTag(buf));

        widgetServerEntry = new WidgetServerEntry(
            uuid,
            registryId,
            widgetData
        );
    }

    @Override
    protected void handle(CreateWidgetOnClient message, MessageContext ctx) {
        WidgetBase<?> widget = WidgetRegister.getById(message.widgetServerEntry.registryId()).widget().get();
        widget.setUuid(message.widgetServerEntry.uuid());
        widget.setWidgetData(message.widgetServerEntry.data());
        Internal.alienOverlay.addWidget(widget);

    }

}
