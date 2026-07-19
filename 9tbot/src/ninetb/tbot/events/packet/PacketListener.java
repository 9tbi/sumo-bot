/*
 * 
 * Could not load the following classes:
 *  io.netty.channel.ChannelDuplexHandler
 *  io.netty.channel.ChannelHandler
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.channel.ChannelPromise
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  net.minecraft.network.Packet
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.fml.common.eventhandler.Event
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.network.FMLNetworkEvent$ClientConnectedToServerEvent
 *  org.jetbrains.annotations.NotNull
 */
package ninetb.tbot.events.packet;

import ninetb.tbot.events.packet.PacketEvent;
import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.network.Packet;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bH\u0007J \u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0016\u00a8\u0006\u000f"}, d2={"Lninetb/tbot/events/packet/PacketListener;", "Lio/netty/channel/ChannelDuplexHandler;", "()V", "channelRead", "", "ctx", "Lio/netty/channel/ChannelHandlerContext;", "msg", "", "joinEvent", "event", "Lnet/minecraftforge/fml/common/network/FMLNetworkEvent$ClientConnectedToServerEvent;", "write", "promise", "Lio/netty/channel/ChannelPromise;", "9tbot"})
public final class PacketListener
extends ChannelDuplexHandler {
    public void channelRead(@NotNull ChannelHandlerContext ctx, @NotNull Object msg) throws Exception {
        Intrinsics.checkNotNullParameter((Object)ctx, (String)"ctx");
        Intrinsics.checkNotNullParameter((Object)msg, (String)"msg");
        Packet<?> msg2 = msg;
        boolean get = true;
        if (msg2 instanceof Packet) {
            Object object = (Packet)msg2;
            Packet it = object;
            boolean bl = false;
            PacketEvent.Incoming inPacket = new PacketEvent.Incoming(it);
            MinecraftForge.EVENT_BUS.post((Event)inPacket);
            object = inPacket;
            if (object.isCanceled()) {
                get = false;
            }
            object = inPacket;
            msg2 = ((PacketEvent)((Object)object)).getPacket();
        }
        if (get) {
            super.channelRead(ctx, (Object)msg2);
        }
    }

    public void write(@NotNull ChannelHandlerContext ctx, @NotNull Object msg, @NotNull ChannelPromise promise) throws Exception {
        Intrinsics.checkNotNullParameter((Object)ctx, (String)"ctx");
        Intrinsics.checkNotNullParameter((Object)msg, (String)"msg");
        Intrinsics.checkNotNullParameter((Object)promise, (String)"promise");
        Packet<?> msg2 = msg;
        boolean send = true;
        if (msg2 instanceof Packet) {
            Object object = (Packet)msg2;
            Packet it = object;
            boolean bl = false;
            PacketEvent.Outgoing outPacket = new PacketEvent.Outgoing(it);
            MinecraftForge.EVENT_BUS.post((Event)outPacket);
            object = outPacket;
            if (object.isCanceled()) {
                send = false;
            }
            object = outPacket;
            msg2 = ((PacketEvent)((Object)object)).getPacket();
        }
        if (send) {
            super.write(ctx, (Object)msg2, promise);
        }
    }

    @SubscribeEvent
    public final void joinEvent(@NotNull FMLNetworkEvent.ClientConnectedToServerEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, (String)"event");
        if (event.manager.channel().pipeline().get("9tbot_packet_handler") == null) {
            event.manager.channel().pipeline().addBefore("packet_handler", "9tbot_packet_handler", (ChannelHandler)new PacketListener());
        }
    }
}

