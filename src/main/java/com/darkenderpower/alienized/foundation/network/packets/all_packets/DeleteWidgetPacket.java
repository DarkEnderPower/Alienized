package com.darkenderpower.alienized.foundation.network.packets.all_packets;

import com.darkenderpower.alienized.InternalServer;
import com.darkenderpower.alienized.foundation.network.packets.ServerPacketBase;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class DeleteWidgetPacket
    extends ServerPacketBase<DeleteWidgetPacket> {

    private String uuid;

    public DeleteWidgetPacket() {
    }

    public DeleteWidgetPacket(String uuid) {
        this.uuid = uuid;
    }

    @Override
    public void toBytes(ByteBuf buf) {
        ByteBufUtils.writeUTF8String(buf, uuid);
    }

    @Override
    public void fromBytes(ByteBuf buf) {
        uuid = ByteBufUtils.readUTF8String(buf);
    }

    @Override
    protected void handle(DeleteWidgetPacket message, MessageContext ctx) {
        InternalServer.overlayServer.removeWidget(ctx.getServerHandler().player, message.uuid);
    }

}
