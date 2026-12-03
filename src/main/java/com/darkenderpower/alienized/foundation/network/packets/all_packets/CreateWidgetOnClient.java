package com.darkenderpower.alienized.foundation.network.packets.all_packets;

import com.darkenderpower.alienized.InternalClient;
import com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.WidgetBase;
import com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetRegistry.WidgetRegister;
import com.darkenderpower.alienized.foundation.network.packets.ClientPacketBase;
import com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetData.WidgetData;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class CreateWidgetOnClient
    extends ClientPacketBase<CreateWidgetOnClient> {

    private String uuid;
    private String registryId;
    private WidgetData widgetData;


    public CreateWidgetOnClient() {
    }

    public CreateWidgetOnClient(String uuid, String registryId, WidgetData widgetData) {
        this.uuid = uuid;
        this.registryId = registryId;
        this.widgetData = widgetData;
    }

    @Override
    public void toBytes(ByteBuf buf) {
        ByteBufUtils.writeUTF8String(buf, uuid);
        ByteBufUtils.writeUTF8String(buf, registryId);
        ByteBufUtils.writeTag(buf, widgetData.serializeNBT());
    }

    @Override
    public void fromBytes(ByteBuf buf) {
        uuid = ByteBufUtils.readUTF8String(buf);
        registryId = ByteBufUtils.readUTF8String(buf);
        widgetData = new WidgetData();
        widgetData.deserializeNBT(ByteBufUtils.readTag(buf));

    }

    @Override
    protected void handle(CreateWidgetOnClient message, MessageContext ctx) {
        WidgetBase<?> widget = WidgetRegister.getById(message.registryId).widget().get();
        widget.setUuid(message.uuid);
        widget.setWidgetData(message.widgetData);
        InternalClient.overlayClient.addWidget(widget);

    }

}
