package com.darkenderpower.alienized.foundation.network.packets;

public abstract class ServerPacketBase<P extends ServerPacketBase<P>>
        extends PacketBase<P> {

    @Override
    protected final boolean isClientToServerPacket() {
        return true;
    }
}
