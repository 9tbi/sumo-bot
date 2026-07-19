/*
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  net.minecraft.network.Packet
 *  net.minecraftforge.fml.common.eventhandler.Cancelable
 *  net.minecraftforge.fml.common.eventhandler.Event
 *  org.jetbrains.annotations.NotNull
 */
package ninetb.tbot.events.packet;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.network.Packet;
import net.minecraftforge.fml.common.eventhandler.Cancelable;
import net.minecraftforge.fml.common.eventhandler.Event;
import org.jetbrains.annotations.NotNull;

@Cancelable
@Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001:\u0002\b\tB\u0011\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u00a2\u0006\u0002\u0010\u0004J\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003R\u0012\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lninetb/tbot/events/packet/PacketEvent;", "Lnet/minecraftforge/fml/common/eventhandler/Event;", "packet", "Lnet/minecraft/network/Packet;", "(Lnet/minecraft/network/Packet;)V", "getPacket", "setPacket", "", "Incoming", "Outgoing", "9tbot"})
public class PacketEvent
extends Event {
    @NotNull
    private Packet<?> packet;

    public PacketEvent(@NotNull Packet<?> packet) {
        Intrinsics.checkNotNullParameter(packet, (String)"packet");
        this.packet = packet;
    }

    @NotNull
    public final Packet<?> getPacket() {
        return this.packet;
    }

    public final void setPacket(@NotNull Packet<?> packet) {
        Intrinsics.checkNotNullParameter(packet, (String)"packet");
        this.packet = packet;
    }

    @Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005"}, d2={"Lninetb/tbot/events/packet/PacketEvent$Outgoing;", "Lninetb/tbot/events/packet/PacketEvent;", "packetIn", "Lnet/minecraft/network/Packet;", "(Lnet/minecraft/network/Packet;)V", "9tbot"})
    public static final class Outgoing
    extends PacketEvent {
        public Outgoing(@NotNull Packet<?> packetIn) {
            Intrinsics.checkNotNullParameter(packetIn, (String)"packetIn");
            super(packetIn);
        }
    }

    @Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005"}, d2={"Lninetb/tbot/events/packet/PacketEvent$Incoming;", "Lninetb/tbot/events/packet/PacketEvent;", "packetIn", "Lnet/minecraft/network/Packet;", "(Lnet/minecraft/network/Packet;)V", "9tbot"})
    public static final class Incoming
    extends PacketEvent {
        public Incoming(@NotNull Packet<?> packetIn) {
            Intrinsics.checkNotNullParameter(packetIn, (String)"packetIn");
            super(packetIn);
        }
    }
}

