package com.darkenderpower.alienized.widgetsTest;

import com.darkenderpower.alienized.foundation.network.packets.ServerPacketBase;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class RemoveListenerPacket
    extends ServerPacketBase<RemoveListenerPacket> {

    @Override
    protected void handle(RemoveListenerPacket message, MessageContext ctx) {

    }
}
