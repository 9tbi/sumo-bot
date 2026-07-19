/*
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  org.jetbrains.annotations.NotNull
 */
package ninetb.tbot.bot.player;

import ninetb.tbot.bot.player.Movement;
import ninetb.tbot.utils.RandomUtils;
import ninetb.tbot.utils.TimeUtils;
import java.util.Timer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0006J\b\u0010\f\u001a\u00020\tH\u0002J\u000e\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0006J\u000e\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0006J\u0016\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006J\u0016\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006J\u0016\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006J\u0006\u0010\u0015\u001a\u00020\tJ\u000e\u0010\u0016\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2={"Lninetb/tbot/bot/player/Combat;", "", "()V", "randomStrafe", "", "randomStrafeMax", "", "randomStrafeMin", "aTap", "", "duration", "dTap", "randomStrafeFunc", "sTap", "shiftTap", "spamA", "hold", "spamD", "startRandomStrafe", "min", "max", "stopRandomStrafe", "wTap", "9tbot"})
public final class Combat {
    @NotNull
    public static final Combat INSTANCE = new Combat();
    private static boolean randomStrafe;
    private static int randomStrafeMin;
    private static int randomStrafeMax;

    private Combat() {
    }

    public final void wTap(int duration) {
        Movement.INSTANCE.stopForward();
        TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>((Object)Movement.INSTANCE){

            public final void invoke() {
                ((Movement)this.receiver).startForward();
            }
        }), duration);
    }

    public final void sTap(int duration) {
        Movement.INSTANCE.startBackward();
        TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>((Object)Movement.INSTANCE){

            public final void invoke() {
                ((Movement)this.receiver).stopBackward();
            }
        }), duration);
    }

    public final void aTap(int duration) {
        Movement.INSTANCE.startLeft();
        TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>((Object)Movement.INSTANCE){

            public final void invoke() {
                ((Movement)this.receiver).stopLeft();
            }
        }), duration);
    }

    public final void dTap(int duration) {
        Movement.INSTANCE.startRight();
        TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>((Object)Movement.INSTANCE){

            public final void invoke() {
                ((Movement)this.receiver).stopRight();
            }
        }), duration);
    }

    public final void shiftTap(int duration) {
        Movement.INSTANCE.startSneaking();
        TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>((Object)Movement.INSTANCE){

            public final void invoke() {
                ((Movement)this.receiver).stopSneaking();
            }
        }), duration);
    }

    public final void spamA(int hold, int duration) {
        Timer spamTimer2 = TimeUtils.INSTANCE.setInterval((Function0<Unit>)((Function0)new Function0<Unit>(hold){
            final /* synthetic */ int $hold;
            {
                this.$hold = $hold;
                super(0);
            }

            public final void invoke() {
                Combat.INSTANCE.aTap(this.$hold);
            }
        }), 0, hold * 2 + RandomUtils.INSTANCE.randomIntInRange(0, hold / 5));
        TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(spamTimer2){
            final /* synthetic */ Timer $spamTimer;
            {
                this.$spamTimer = $spamTimer;
                super(0);
            }

            public final void invoke() {
                Timer timer = this.$spamTimer;
                if (timer != null) {
                    timer.cancel();
                }
            }
        }), duration);
    }

    public final void spamD(int hold, int duration) {
        Timer spamTimer2 = TimeUtils.INSTANCE.setInterval((Function0<Unit>)((Function0)new Function0<Unit>(hold){
            final /* synthetic */ int $hold;
            {
                this.$hold = $hold;
                super(0);
            }

            public final void invoke() {
                Combat.INSTANCE.dTap(this.$hold);
            }
        }), 0, hold * 2 + RandomUtils.INSTANCE.randomIntInRange(0, hold / 5));
        TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(spamTimer2){
            final /* synthetic */ Timer $spamTimer;
            {
                this.$spamTimer = $spamTimer;
                super(0);
            }

            public final void invoke() {
                Timer timer = this.$spamTimer;
                if (timer != null) {
                    timer.cancel();
                }
            }
        }), duration);
    }

    public final void startRandomStrafe(int min, int max) {
        randomStrafeMin = min;
        randomStrafeMax = max;
        if (!randomStrafe) {
            randomStrafe = true;
            this.randomStrafeFunc();
        }
    }

    public final void stopRandomStrafe() {
        if (randomStrafe) {
            randomStrafe = false;
            Movement.INSTANCE.clearLeftRight();
        }
    }

    private final void randomStrafeFunc() {
        if (randomStrafe) {
            if (!Movement.INSTANCE.left() && !Movement.INSTANCE.right()) {
                if (RandomUtils.INSTANCE.randomBool()) {
                    Movement.INSTANCE.startLeft();
                } else {
                    Movement.INSTANCE.startRight();
                }
            } else {
                Movement.INSTANCE.swapLeftRight();
            }
            TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>((Object)this){

                public final void invoke() {
                    Combat.access$randomStrafeFunc((Combat)this.receiver);
                }
            }), RandomUtils.INSTANCE.randomIntInRange(randomStrafeMin, randomStrafeMax));
        }
    }

    public static final /* synthetic */ void access$randomStrafeFunc(Combat $this) {
        $this.randomStrafeFunc();
    }
}

