package com.darkenderpower.alienized.foundation.network.packets;

import com.darkenderpower.alienized.foundation.network.packets.all_packets.*;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.relauncher.Side;

public class PacketHandler {

    public static SimpleNetworkWrapper INSTANCE;

    public static void init() {
        PacketHandler.INSTANCE = NetworkRegistry.INSTANCE.newSimpleChannel("@{MOD_ID}");
        int idx = 0;
        //client -> server
        PacketHandler.INSTANCE.registerMessage(NewWidgetPacket.class, NewWidgetPacket.class, idx++, Side.SERVER);
        PacketHandler.INSTANCE.registerMessage(DeleteWidgetPacket.class, DeleteWidgetPacket.class, idx++, Side.SERVER);
        PacketHandler.INSTANCE.registerMessage(GetWidgetsFromServerPacket.class, GetWidgetsFromServerPacket.class, idx++, Side.SERVER);
        PacketHandler.INSTANCE.registerMessage(SendNewWidgetDataToServerPacket.class, SendNewWidgetDataToServerPacket.class, idx++, Side.SERVER);

        //server -> client
        PacketHandler.INSTANCE.registerMessage(CreateWidgetOnClient.class, CreateWidgetOnClient.class, idx++, Side.CLIENT);
        PacketHandler.INSTANCE.registerMessage(RemoveWidgetOnClient.class, RemoveWidgetOnClient.class, idx++, Side.CLIENT);
        PacketHandler.INSTANCE.registerMessage(UpdateClientWidgetDataPacket.class, UpdateClientWidgetDataPacket.class, idx++, Side.CLIENT);
    }
}
