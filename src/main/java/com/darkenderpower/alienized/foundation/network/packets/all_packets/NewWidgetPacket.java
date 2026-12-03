package com.darkenderpower.alienized.foundation.network.packets.all_packets;

import com.darkenderpower.alienized.InternalServer;
import com.darkenderpower.alienized.foundation.network.packets.ServerPacketBase;
import com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetData.WidgetData;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class NewWidgetPacket
    extends ServerPacketBase<NewWidgetPacket> {

    private String uuid;
    private String registryId;
    private WidgetData widgetData;

    public NewWidgetPacket() {
    }

    public NewWidgetPacket(String uuid, String registryId, WidgetData widgetData) {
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

    @SuppressWarnings("ConstantConditions")
    @Override
    public void fromBytes(ByteBuf buf) {
        uuid = ByteBufUtils.readUTF8String(buf);
        registryId = ByteBufUtils.readUTF8String(buf);
        widgetData = new WidgetData();
        widgetData.deserializeNBT(ByteBufUtils.readTag(buf));
    }

    @Override
    protected void handle(NewWidgetPacket message, MessageContext ctx) {
        InternalServer.overlayServer.createWidget(ctx.getServerHandler().player, message.uuid, message.registryId, message.widgetData);
    }

}
