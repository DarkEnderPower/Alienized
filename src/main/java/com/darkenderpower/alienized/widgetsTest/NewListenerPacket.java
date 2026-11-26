package com.darkenderpower.alienized.widgetsTest;

import com.darkenderpower.alienized.foundation.network.packets.ServerPacketBase;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class NewListenerPacket
    extends ServerPacketBase<NewListenerPacket> {

    @Override
    protected void handle(NewListenerPacket message, MessageContext ctx) {

    }
}
