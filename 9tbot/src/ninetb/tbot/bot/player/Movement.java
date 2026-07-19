/*
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  net.minecraft.client.settings.KeyBinding
 *  org.jetbrains.annotations.NotNull
 */
package ninetb.tbot.bot.player;

import ninetb.tbot.NineTBot;
import ninetb.tbot.bot.BotBase;
import ninetb.tbot.utils.TimeUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import net.minecraft.client.settings.KeyBinding;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\fJ\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0004J\u0006\u0010\b\u001a\u00020\u0004J\u000e\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\t\u001a\u00020\u0004J\u0006\u0010\n\u001a\u00020\u0004J\u0006\u0010\u0011\u001a\u00020\fJ\u0006\u0010\u0012\u001a\u00020\fJ\u0006\u0010\u0013\u001a\u00020\fJ\u0006\u0010\u0014\u001a\u00020\fJ\u0006\u0010\u0015\u001a\u00020\fJ\u0006\u0010\u0016\u001a\u00020\fJ\u0006\u0010\u0017\u001a\u00020\fJ\u0006\u0010\u0018\u001a\u00020\fJ\u0006\u0010\u0019\u001a\u00020\fJ\u0006\u0010\u001a\u001a\u00020\fJ\u0006\u0010\u001b\u001a\u00020\fJ\u0006\u0010\u001c\u001a\u00020\fJ\u0006\u0010\u001d\u001a\u00020\fJ\u0006\u0010\u001e\u001a\u00020\fJ\u0006\u0010\u001f\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006 "}, d2={"Lninetb/tbot/bot/player/Movement;", "", "()V", "backward", "", "forward", "jumping", "left", "right", "sneaking", "sprinting", "clearAll", "", "clearLeftRight", "singleJump", "holdDuration", "", "startBackward", "startForward", "startJumping", "startLeft", "startRight", "startSneaking", "startSprinting", "stopBackward", "stopForward", "stopJumping", "stopLeft", "stopRight", "stopSneaking", "stopSprinting", "swapLeftRight", "9tbot"})
public final class Movement {
    @NotNull
    public static final Movement INSTANCE = new Movement();
    private static boolean forward;
    private static boolean backward;
    private static boolean left;
    private static boolean right;
    private static boolean jumping;
    private static boolean sprinting;
    private static boolean sneaking;

    private Movement() {
    }

    public final void startForward() {
        BotBase botBase = NineTBot.Companion.getBot();
        if (botBase == null ? false : botBase.toggled()) {
            forward = true;
            KeyBinding.func_74510_a((int)NineTBot.Companion.getMc().field_71474_y.field_74351_w.func_151463_i(), (boolean)true);
        }
    }

    public final void stopForward() {
        BotBase botBase = NineTBot.Companion.getBot();
        if (botBase == null ? false : botBase.toggled()) {
            forward = false;
            KeyBinding.func_74510_a((int)NineTBot.Companion.getMc().field_71474_y.field_74351_w.func_151463_i(), (boolean)false);
        }
    }

    public final void startBackward() {
        BotBase botBase = NineTBot.Companion.getBot();
        if (botBase == null ? false : botBase.toggled()) {
            backward = true;
            KeyBinding.func_74510_a((int)NineTBot.Companion.getMc().field_71474_y.field_74368_y.func_151463_i(), (boolean)true);
        }
    }

    public final void stopBackward() {
        BotBase botBase = NineTBot.Companion.getBot();
        if (botBase == null ? false : botBase.toggled()) {
            backward = false;
            KeyBinding.func_74510_a((int)NineTBot.Companion.getMc().field_71474_y.field_74368_y.func_151463_i(), (boolean)false);
        }
    }

    public final void startLeft() {
        BotBase botBase = NineTBot.Companion.getBot();
        if (botBase == null ? false : botBase.toggled()) {
            left = true;
            KeyBinding.func_74510_a((int)NineTBot.Companion.getMc().field_71474_y.field_74370_x.func_151463_i(), (boolean)true);
        }
    }

    public final void stopLeft() {
        BotBase botBase = NineTBot.Companion.getBot();
        if (botBase == null ? false : botBase.toggled()) {
            left = false;
            KeyBinding.func_74510_a((int)NineTBot.Companion.getMc().field_71474_y.field_74370_x.func_151463_i(), (boolean)false);
        }
    }

    public final void startRight() {
        BotBase botBase = NineTBot.Companion.getBot();
        if (botBase == null ? false : botBase.toggled()) {
            right = true;
            KeyBinding.func_74510_a((int)NineTBot.Companion.getMc().field_71474_y.field_74366_z.func_151463_i(), (boolean)true);
        }
    }

    public final void stopRight() {
        BotBase botBase = NineTBot.Companion.getBot();
        if (botBase == null ? false : botBase.toggled()) {
            right = false;
            KeyBinding.func_74510_a((int)NineTBot.Companion.getMc().field_71474_y.field_74366_z.func_151463_i(), (boolean)false);
        }
    }

    public final void startJumping() {
        BotBase botBase = NineTBot.Companion.getBot();
        if (botBase == null ? false : botBase.toggled()) {
            jumping = true;
            KeyBinding.func_74510_a((int)NineTBot.Companion.getMc().field_71474_y.field_74314_A.func_151463_i(), (boolean)true);
        }
    }

    public final void stopJumping() {
        BotBase botBase = NineTBot.Companion.getBot();
        if (botBase == null ? false : botBase.toggled()) {
            jumping = false;
            KeyBinding.func_74510_a((int)NineTBot.Companion.getMc().field_71474_y.field_74314_A.func_151463_i(), (boolean)false);
        }
    }

    public final void startSprinting() {
        BotBase botBase = NineTBot.Companion.getBot();
        if (botBase == null ? false : botBase.toggled()) {
            sprinting = true;
            KeyBinding.func_74510_a((int)NineTBot.Companion.getMc().field_71474_y.field_151444_V.func_151463_i(), (boolean)true);
        }
    }

    public final void stopSprinting() {
        BotBase botBase = NineTBot.Companion.getBot();
        if (botBase == null ? false : botBase.toggled()) {
            sprinting = false;
            KeyBinding.func_74510_a((int)NineTBot.Companion.getMc().field_71474_y.field_151444_V.func_151463_i(), (boolean)false);
        }
    }

    public final void startSneaking() {
        BotBase botBase = NineTBot.Companion.getBot();
        if (botBase == null ? false : botBase.toggled()) {
            sneaking = true;
            KeyBinding.func_74510_a((int)NineTBot.Companion.getMc().field_71474_y.field_74311_E.func_151463_i(), (boolean)true);
        }
    }

    public final void stopSneaking() {
        BotBase botBase = NineTBot.Companion.getBot();
        if (botBase == null ? false : botBase.toggled()) {
            sneaking = false;
            KeyBinding.func_74510_a((int)NineTBot.Companion.getMc().field_71474_y.field_74311_E.func_151463_i(), (boolean)false);
        }
    }

    public final void singleJump(int holdDuration) {
        this.startJumping();
        TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>((Object)this){

            public final void invoke() {
                ((Movement)this.receiver).stopJumping();
            }
        }), holdDuration);
    }

    public final void clearAll() {
        this.stopForward();
        this.stopBackward();
        this.stopLeft();
        this.stopRight();
        this.stopJumping();
        this.stopSprinting();
        this.stopSneaking();
    }

    public final void clearLeftRight() {
        this.stopLeft();
        this.stopRight();
    }

    public final void swapLeftRight() {
        if (left) {
            this.stopLeft();
            this.startRight();
        } else if (right) {
            this.stopRight();
            this.startLeft();
        }
    }

    public final boolean forward() {
        return forward;
    }

    public final boolean backward() {
        return backward;
    }

    public final boolean left() {
        return left;
    }

    public final boolean right() {
        return right;
    }

    public final boolean jumping() {
        return jumping;
    }

    public final boolean sprinting() {
        return sprinting;
    }

    public final boolean sneaking() {
        return sneaking;
    }
}

