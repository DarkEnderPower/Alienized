package com.darkenderpower.alienized.foundation.network.packets;

import com.darkenderpower.alienized.foundation.utils.Side;
import io.netty.buffer.ByteBuf;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;


public abstract class PacketBase <P extends PacketBase<P>>
        implements IMessage, IMessageHandler<P, IMessage> {

    @Override
    public void toBytes(ByteBuf buf) {
    }

    @Override
    public void fromBytes(ByteBuf buf) {
    }

    @Override
    public final IMessage onMessage(P message, MessageContext ctx) {
        if(getSide() == Side.SERVER) {
            ctx.getServerHandler().player.getServerWorld().addScheduledTask(() -> handle(message, ctx));
        } else {
            Minecraft.getMinecraft().addScheduledTask(() -> handle(message, ctx));
        }

        return null;
    }

    protected abstract void handle(P message, MessageContext ctx);

    protected abstract Side getSide();

}
