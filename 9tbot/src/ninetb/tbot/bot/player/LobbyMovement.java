/*
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$BooleanRef
 *  net.minecraft.client.entity.EntityPlayerSP
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$ClientTickEvent
 *  org.jetbrains.annotations.NotNull
 */
package ninetb.tbot.bot.player;

import ninetb.tbot.NineTBot;
import ninetb.tbot.bot.BotBase;
import ninetb.tbot.bot.StateManager;
import ninetb.tbot.bot.player.LobbyMovement;
import ninetb.tbot.bot.player.Mouse;
import ninetb.tbot.bot.player.Movement;
import ninetb.tbot.core.Config;
import ninetb.tbot.utils.RandomUtils;
import ninetb.tbot.utils.TimeUtils;
import ninetb.tbot.utils.WorldUtils;
import java.util.ArrayList;
import java.util.Timer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0006\u0010\r\u001a\u00020\nJ\u0006\u0010\u000e\u001a\u00020\nJ\u0006\u0010\u000f\u001a\u00020\nJ\b\u0010\u0010\u001a\u00020\nH\u0002J\u0006\u0010\u0011\u001a\u00020\nJ\b\u0010\u0012\u001a\u00020\nH\u0002R\"\u0010\u0003\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0005`\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2={"Lninetb/tbot/bot/player/LobbyMovement;", "", "()V", "intervals", "Ljava/util/ArrayList;", "Ljava/util/Timer;", "Lkotlin/collections/ArrayList;", "tickYawChange", "", "onTick", "", "ev", "Lnet/minecraftforge/fml/common/gameevent/TickEvent$ClientTickEvent;", "postGame", "stop", "sumo", "sumo1", "twerk", "twerk1", "9tbot"})
public final class LobbyMovement {
    @NotNull
    public static final LobbyMovement INSTANCE = new LobbyMovement();
    private static float tickYawChange;
    @NotNull
    private static ArrayList<Timer> intervals;

    private LobbyMovement() {
    }

    public final void postGame() {
        boolean doTwerk = RandomUtils.INSTANCE.randomBool();
        int twerkTime = RandomUtils.INSTANCE.randomIntInRange(1000, 3000);
        int startRunning = RandomUtils.INSTANCE.randomIntInRange(0, 500);
        if (doTwerk) {
            startRunning = twerkTime - RandomUtils.INSTANCE.randomIntInRange(0, twerkTime);
        }
        Config config = NineTBot.Companion.getConfig();
        if (config == null ? false : config.getLobbyMovement()) {
            Mouse.INSTANCE.startLeftAC();
            if (doTwerk) {
                this.twerk1();
                TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>((Object)this){

                    public final void invoke() {
                        ((LobbyMovement)this.receiver).stop();
                    }
                }), twerkTime);
            }
            TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)postGame.2.INSTANCE), startRunning);
        }
    }

    public final void twerk() {
        this.twerk1();
    }

    public final void sumo() {
        int opt = RandomUtils.INSTANCE.randomIntInRange(0, 1);
        switch (opt) {
            case 0: {
                this.sumo1();
                break;
            }
            case 1: {
                this.twerk1();
            }
        }
    }

    public final void stop() {
        Movement.INSTANCE.clearAll();
        tickYawChange = 0.0f;
        Iterable $this$forEach$iv = intervals;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            Timer it = (Timer)element$iv;
            boolean bl = false;
            Timer timer = it;
            if (timer == null) continue;
            timer.cancel();
        }
    }

    private final void sumo1() {
        if (NineTBot.Companion.getMc().field_71439_g != null) {
            Ref.BooleanRef left = new Ref.BooleanRef();
            left.element = RandomUtils.INSTANCE.randomBool();
            float speed = (float)RandomUtils.INSTANCE.randomDoubleInRange(3.0, 9.0);
            tickYawChange = left.element ? -speed : speed;
            TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(left){
                final /* synthetic */ Ref.BooleanRef $left;
                {
                    this.$left = $left;
                    super(0);
                }

                public final void invoke() {
                    Movement.INSTANCE.startForward();
                    Movement.INSTANCE.startSprinting();
                    TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)sumo1.1.INSTANCE), RandomUtils.INSTANCE.randomIntInRange(400, 800));
                    LobbyMovement.access$getIntervals$p().add(TimeUtils.INSTANCE.setInterval((Function0<Unit>)((Function0)new Function0<Unit>(this.$left){
                        final /* synthetic */ Ref.BooleanRef $left;
                        {
                            this.$left = $left;
                            super(0);
                        }

                        public final void invoke() {
                            float f;
                            EntityPlayerSP entityPlayerSP = NineTBot.Companion.getMc().field_71439_g;
                            Intrinsics.checkNotNullExpressionValue((Object)entityPlayerSP, (String)"NineTBot.mc.thePlayer");
                            if (WorldUtils.INSTANCE.airInFront((EntityPlayer)entityPlayerSP, 7.0f)) {
                                entityPlayerSP = NineTBot.Companion.getMc().field_71439_g;
                                Intrinsics.checkNotNullExpressionValue((Object)entityPlayerSP, (String)"NineTBot.mc.thePlayer");
                                f = WorldUtils.INSTANCE.airInFront((EntityPlayer)entityPlayerSP, 3.0f) ? (float)RandomUtils.INSTANCE.randomDoubleInRange(this.$left.element ? 9.5 : -9.5, this.$left.element ? 13.0 : -13.0) : (float)RandomUtils.INSTANCE.randomDoubleInRange(this.$left.element ? 4.5 : -4.5, this.$left.element ? 7.0 : -7.0);
                            } else {
                                f = 0.0f;
                            }
                            LobbyMovement.access$setTickYawChange$p(f);
                        }
                    }), 0, RandomUtils.INSTANCE.randomIntInRange(50, 100)));
                    LobbyMovement.access$getIntervals$p().add(TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(this.$left){
                        final /* synthetic */ Ref.BooleanRef $left;
                        {
                            this.$left = $left;
                            super(0);
                        }

                        public final void invoke() {
                            LobbyMovement.access$getIntervals$p().add(TimeUtils.INSTANCE.setInterval((Function0<Unit>)((Function0)new Function0<Unit>(this.$left){
                                final /* synthetic */ Ref.BooleanRef $left;
                                {
                                    this.$left = $left;
                                    super(0);
                                }

                                public final void invoke() {
                                    this.$left.element = !this.$left.element;
                                }
                            }), 0, RandomUtils.INSTANCE.randomIntInRange(5000, 10000)));
                        }
                    }), RandomUtils.INSTANCE.randomIntInRange(5000, 10000)));
                }
            }), RandomUtils.INSTANCE.randomIntInRange(100, 250));
        }
    }

    private final void twerk1() {
        intervals.add(TimeUtils.INSTANCE.setInterval((Function0<Unit>)((Function0)twerk1.1.INSTANCE), RandomUtils.INSTANCE.randomIntInRange(500, 900), RandomUtils.INSTANCE.randomIntInRange(100, 200)));
    }

    @SubscribeEvent
    public final void onTick(@NotNull TickEvent.ClientTickEvent ev) {
        Intrinsics.checkNotNullParameter((Object)ev, (String)"ev");
        BotBase botBase = NineTBot.Companion.getBot();
        if ((botBase == null ? false : botBase.toggled()) && !(tickYawChange == 0.0f) && NineTBot.Companion.getMc().field_71439_g != null && StateManager.INSTANCE.getState() != StateManager.States.PLAYING) {
            EntityPlayerSP entityPlayerSP = NineTBot.Companion.getMc().field_71439_g;
            entityPlayerSP.field_70177_z += tickYawChange;
        }
    }

    public static final /* synthetic */ ArrayList access$getIntervals$p() {
        return intervals;
    }

    public static final /* synthetic */ void access$setTickYawChange$p(float f) {
        tickYawChange = f;
    }

    static {
        intervals = new ArrayList();
    }
}

