package com.darkenderpower.alienized.widgetsTest;

import com.darkenderpower.alienized.foundation.network.packets.ClientPacketBase;
import com.darkenderpower.alienized.widgetsTest.widgetData.DataRegister;
import com.darkenderpower.alienized.widgetsTest.widgetData.IData;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

//TODO
public class UpdateWidgetDataPacket
    extends ClientPacketBase<UpdateWidgetDataPacket> {

    private String dataId;
    private String dataName;
    private IData<?> data;

    public UpdateWidgetDataPacket() {
    }

    public UpdateWidgetDataPacket(String dataId, String dataName, IData<?> data) {
        this.dataId = dataId;
        this.dataName = dataName;
        this.data = data;
    }

    @Override
    public void toBytes(ByteBuf buf) {
        ByteBufUtils.writeUTF8String(buf, dataId);
        ByteBufUtils.writeUTF8String(buf, dataName);
        ByteBufUtils.writeTag(buf, data.serializeNBT());
    }

    @Override
    public void fromBytes(ByteBuf buf) {
        dataId = ByteBufUtils.readUTF8String(buf);
        dataName = ByteBufUtils.readUTF8String(buf);
        data.deserializeNBT((NBTTagCompound) DataRegister.getDataById(dataId));
    }

    @Override
    protected void handle(UpdateWidgetDataPacket message, MessageContext ctx) {

    }

}
