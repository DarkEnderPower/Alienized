package com.darkenderpower.alienized.widgetsTest;

import com.darkenderpower.alienized.Internal;
import com.darkenderpower.alienized.foundation.network.packets.ServerPacketBase;
import com.darkenderpower.alienized.widgetsTest.widgetData.DataRegister;
import com.darkenderpower.alienized.widgetsTest.widgetData.IData;
import com.darkenderpower.alienized.widgetsTest.widgetData.WidgetData;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class NewWidgetPacket
    extends ServerPacketBase<NewWidgetPacket> {

    private String uuid;
    private String registryId;
    private WidgetData widgetData;

    public NewWidgetPacket() {
    }

    public NewWidgetPacket(String uuid, String registryId, WidgetData widgetData) {
        this.uuid = uuid;
        this.registryId = registryId;
        this.widgetData = widgetData;
    }

    @Override
    public void toBytes(ByteBuf buf) {
        ByteBufUtils.writeUTF8String(buf, uuid);
        ByteBufUtils.writeUTF8String(buf, registryId);
        int dataCount = widgetData.getAllData().size();
        buf.writeInt(dataCount);

        for(int i = 0; i <= dataCount; i++) {
            widgetData.getAllData().forEach((dataName, data) -> {
                ByteBufUtils.writeUTF8String(buf, dataName);
                ByteBufUtils.writeUTF8String(buf, data.getUniqueId());
                ByteBufUtils.writeTag(buf, data.serializeNBT());
            });
        }
    }

    @Override
    public void fromBytes(ByteBuf buf) {
        uuid = ByteBufUtils.readUTF8String(buf);
        registryId = ByteBufUtils.readUTF8String(buf);
        int dataCount = buf.readInt();

        widgetData = new WidgetData();

        for(int i = 0; i <= dataCount; i++) {
            String dataName = ByteBufUtils.readUTF8String(buf);
            String dataId = ByteBufUtils.readUTF8String(buf);
            NBTTagCompound nbt = ByteBufUtils.readTag(buf);
            IData<?> data = DataRegister.getDataById(dataId);
            data.deserializeNBT(nbt);
            widgetData.data(dataName, data);
        }
    }

    @Override
    protected void handle(NewWidgetPacket message, MessageContext ctx) {
        Internal.overlayServer.addWidget(ctx.getServerHandler().player, new WidgetServerEntry(message.uuid, message.registryId, message.widgetData));
    }
}
