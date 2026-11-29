package com.darkenderpower.alienized.foundation.network.packets;


import com.darkenderpower.alienized.foundation.utils.Side;

public abstract class ServerPacketBase<P extends ServerPacketBase<P>>
        extends PacketBase<P> {

    @Override
    protected Side getSide() {
        return Side.SERVER;
    }

}
