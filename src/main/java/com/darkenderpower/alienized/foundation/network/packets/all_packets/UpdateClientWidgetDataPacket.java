package com.darkenderpower.alienized.foundation.network.packets.all_packets;

import com.darkenderpower.alienized.InternalClient;
import com.darkenderpower.alienized.foundation.network.packets.ClientPacketBase;
import com.darkenderpower.alienized.content.ui.alien_overlay.client.widgets.widgetData.IData;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;


public class UpdateClientWidgetDataPacket
    extends ClientPacketBase<UpdateClientWidgetDataPacket> {

    private String uuid;
    private String dataName;
    private NBTTagCompound dataNbt;

    public UpdateClientWidgetDataPacket() {
    }

    public UpdateClientWidgetDataPacket(String uuid, String dataName, IData<?> data) {
        this.uuid = uuid;
        this.dataName = dataName;
        dataNbt = data.serializeNBT();
    }

    @Override
    public void toBytes(ByteBuf buf) {
        ByteBufUtils.writeUTF8String(buf, uuid);
        ByteBufUtils.writeUTF8String(buf, dataName);
        ByteBufUtils.writeTag(buf,dataNbt);
    }

    @Override
    public void fromBytes(ByteBuf buf) {
        uuid = ByteBufUtils.readUTF8String(buf);
        dataName = ByteBufUtils.readUTF8String(buf);
        dataNbt = ByteBufUtils.readTag(buf);
    }

    @Override
    protected void handle(UpdateClientWidgetDataPacket message, MessageContext ctx) {

        InternalClient.overlayClient.getWidgetByUuid(message.uuid)
            .getWidgetData()
            .getData(message.dataName)
            .deserializeNBT(message.dataNbt);
    }

}
