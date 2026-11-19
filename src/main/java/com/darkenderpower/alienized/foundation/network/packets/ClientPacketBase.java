package com.darkenderpower.alienized.foundation.network.packets;

public abstract class ClientPacketBase <P extends ClientPacketBase<P>>
        extends PacketBase<P> {

    @Override
    protected final boolean isClientToServerPacket() {
        return false;
    }
}
