package com.darkenderpower.alienized.foundation.network.packets;


import com.darkenderpower.alienized.foundation.utils.Side;

public abstract class ClientPacketBase <P extends ClientPacketBase<P>>
        extends PacketBase<P> {

    @Override
    protected Side getSide() {
        return Side.CLIENT;
    }

}
