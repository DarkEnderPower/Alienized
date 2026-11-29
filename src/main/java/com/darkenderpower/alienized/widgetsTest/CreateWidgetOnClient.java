package com.darkenderpower.alienized.widgetsTest;

import com.darkenderpower.alienized.Internal;
import com.darkenderpower.alienized.foundation.network.packets.ClientPacketBase;
import com.darkenderpower.alienized.widgetsTest.widgetData.WidgetData;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class CreateWidgetOnClient
    extends ClientPacketBase<CreateWidgetOnClient> {

    private ServerWidgetEntry serverWidgetEntry;

    public CreateWidgetOnClient() {
    }

    public CreateWidgetOnClient(ServerWidgetEntry serverWidgetEntry) {
        this.serverWidgetEntry = serverWidgetEntry;
    }

    @Override
    public void toBytes(ByteBuf buf) {
        ByteBufUtils.writeUTF8String(buf, serverWidgetEntry.uuid());
        ByteBufUtils.writeUTF8String(buf, serverWidgetEntry.registryId());
        ByteBufUtils.writeTag(buf, serverWidgetEntry.data().serializeNBT());
    }

    @Override
    public void fromBytes(ByteBuf buf) {
        String uuid = ByteBufUtils.readUTF8String(buf);
        String registryId = ByteBufUtils.readUTF8String(buf);
        WidgetData widgetData = new WidgetData();
        widgetData.deserializeNBT(ByteBufUtils.readTag(buf));

        serverWidgetEntry = new ServerWidgetEntry(
            uuid,
            registryId,
            widgetData
        );
    }

    @Override
    protected void handle(CreateWidgetOnClient message, MessageContext ctx) {
        WidgetBase<?> widget = WidgetRegister.getById(message.serverWidgetEntry.registryId()).widget().get();
        widget.setUuid(message.serverWidgetEntry.uuid());
        widget.setWidgetData(message.serverWidgetEntry.data());
        Internal.alienOverlay.addWidget(widget);

    }

}
