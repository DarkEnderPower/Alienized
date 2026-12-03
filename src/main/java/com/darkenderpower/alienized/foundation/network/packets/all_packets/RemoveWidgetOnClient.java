package com.darkenderpower.alienized.foundation.network.packets.all_packets;

import com.darkenderpower.alienized.InternalClient;
import com.darkenderpower.alienized.foundation.network.packets.ClientPacketBase;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;


public class RemoveWidgetOnClient
    extends ClientPacketBase<RemoveWidgetOnClient> {

    private String uuid;

    public RemoveWidgetOnClient() {
    }

    public RemoveWidgetOnClient(String uuid) {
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
    protected void handle(RemoveWidgetOnClient message, MessageContext ctx) {
        InternalClient.overlayClient.removeWidget(message.uuid);
    }

}
