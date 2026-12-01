package com.darkenderpower.alienized.foundation.network.packets.all_packets;

import com.darkenderpower.alienized.Internal;
import com.darkenderpower.alienized.foundation.network.packets.ServerPacketBase;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class GetWidgetsFromServerPacket
    extends ServerPacketBase<GetWidgetsFromServerPacket> {

    public GetWidgetsFromServerPacket() {
    }

    @Override
    protected void handle(GetWidgetsFromServerPacket message, MessageContext ctx) {
        Internal.overlayServer.sendWidgetsToClient(ctx.getServerHandler().player);
    }

}
