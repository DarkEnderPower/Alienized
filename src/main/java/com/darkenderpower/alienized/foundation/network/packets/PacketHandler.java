package com.darkenderpower.alienized.foundation.network.packets;

import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;

public class PacketHandler {

    public static SimpleNetworkWrapper INSTANCE;

    public static void init() {
        PacketHandler.INSTANCE = NetworkRegistry.INSTANCE.newSimpleChannel("@{MOD_ID}");
        int idx = 0;
        //client -> server
        //PacketHandler.INSTANCE.registerMessage(OpenGuiPacket.class, OpenGuiPacket.class, idx++, Side.SERVER);
        //server -> client
        //PacketHandler.INSTANCE.registerMessage(SyncInventoriesClientPacket.class, SyncInventoriesClientPacket.class, idx++, Side.CLIENT);
    }
}
