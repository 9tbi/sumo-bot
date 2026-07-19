/*
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  net.minecraft.client.entity.EntityPlayerSP
 *  net.minecraft.client.settings.KeyBinding
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$ClientTickEvent
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package ninetb.tbot.bot.player;

import ninetb.tbot.NineTBot;
import ninetb.tbot.bot.BotBase;
import ninetb.tbot.core.Config;
import ninetb.tbot.utils.EntityUtils;
import ninetb.tbot.utils.RandomUtils;
import ninetb.tbot.utils.TimeUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u0016\u001a\u00020\u0004J\u0006\u0010\u0017\u001a\u00020\u0004J\u0006\u0010\u0018\u001a\u00020\u0004J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\u0006\u0010\u001b\u001a\u00020\u001aJ\u0010\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J\u000e\u0010\u001f\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u000bJ\b\u0010\f\u001a\u00020\u001aH\u0002J\u0006\u0010!\u001a\u00020\u001aJ\u000e\u0010\"\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u0004J\u000e\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\u0004J\u000e\u0010&\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020\u0004J\u0006\u0010(\u001a\u00020\u001aJ\u0006\u0010)\u001a\u00020\u001aJ\u0006\u0010*\u001a\u00020\u001aJ\u0006\u0010+\u001a\u00020\u001aR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006,"}, d2={"Lninetb/tbot/bot/player/Mouse;", "", "()V", "_runningAway", "", "_usingPotion", "_usingProjectile", "lastLeftClick", "", "leftAC", "leftClickDur", "", "rClickDown", "getRClickDown", "()Z", "setRClickDown", "(Z)V", "runningRotations", "", "splashAim", "", "tracking", "isRunningAway", "isUsingPotion", "isUsingProjectile", "leftACFunc", "", "leftClick", "onTick", "ev", "Lnet/minecraftforge/fml/common/gameevent/TickEvent$ClientTickEvent;", "rClick", "duration", "rClickUp", "setRunningAway", "runningAway", "setUsingPotion", "potion", "setUsingProjectile", "proj", "startLeftAC", "startTracking", "stopLeftAC", "stopTracking", "9tbot"})
public final class Mouse {
    @NotNull
    public static final Mouse INSTANCE = new Mouse();
    private static boolean leftAC;
    private static boolean rClickDown;
    private static boolean tracking;
    private static boolean _usingProjectile;
    private static boolean _usingPotion;
    private static boolean _runningAway;
    private static int leftClickDur;
    private static long lastLeftClick;
    @Nullable
    private static float[] runningRotations;
    private static double splashAim;

    private Mouse() {
    }

    public final boolean getRClickDown() {
        return rClickDown;
    }

    public final void setRClickDown(boolean bl) {
        rClickDown = bl;
    }

    public final void leftClick() {
        BotBase botBase = NineTBot.Companion.getBot();
        if ((botBase == null ? false : botBase.toggled()) && NineTBot.Companion.getMc().field_71439_g != null && !NineTBot.Companion.getMc().field_71439_g.func_71039_bw()) {
            NineTBot.Companion.getMc().field_71439_g.func_71038_i();
            KeyBinding.func_74510_a((int)NineTBot.Companion.getMc().field_71474_y.field_74312_F.func_151463_i(), (boolean)true);
            if (NineTBot.Companion.getMc().field_71476_x != null && NineTBot.Companion.getMc().field_71476_x.field_72308_g != null) {
                NineTBot.Companion.getMc().field_71442_b.func_78764_a((EntityPlayer)NineTBot.Companion.getMc().field_71439_g, NineTBot.Companion.getMc().field_71476_x.field_72308_g);
            }
        }
    }

    public final void rClick(int duration) {
        BotBase botBase = NineTBot.Companion.getBot();
        if ((botBase == null ? false : botBase.toggled()) && !rClickDown) {
            this.rClickDown();
            TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>((Object)this){

                public final void invoke() {
                    ((Mouse)this.receiver).rClickUp();
                }
            }), duration);
        }
    }

    public final void startLeftAC() {
        BotBase botBase = NineTBot.Companion.getBot();
        if (botBase == null ? false : botBase.toggled()) {
            leftAC = true;
        }
    }

    public final void stopLeftAC() {
        leftAC = false;
    }

    public final void startTracking() {
        tracking = true;
    }

    public final void stopTracking() {
        tracking = false;
    }

    public final void setUsingProjectile(boolean proj) {
        _usingProjectile = proj;
    }

    public final boolean isUsingProjectile() {
        return _usingProjectile;
    }

    public final void setUsingPotion(boolean potion) {
        _usingPotion = potion;
        if (!_usingPotion) {
            splashAim = 0.0;
        }
    }

    public final boolean isUsingPotion() {
        return _usingPotion;
    }

    public final void setRunningAway(boolean runningAway) {
        _runningAway = runningAway;
        runningRotations = null;
    }

    public final boolean isRunningAway() {
        return _runningAway;
    }

    private final void leftACFunc() {
        BotBase botBase = NineTBot.Companion.getBot();
        if ((botBase == null ? false : botBase.toggled()) && leftAC && !NineTBot.Companion.getMc().field_71439_g.func_71039_bw()) {
            int n;
            int maxCPS;
            int n2;
            Config config = NineTBot.Companion.getConfig();
            int minCPS = config == null ? 10 : (n2 = config.getMinCPS());
            Config config2 = NineTBot.Companion.getConfig();
            int n3 = maxCPS = config2 == null ? 14 : (n = config2.getMaxCPS());
            if (System.currentTimeMillis() >= lastLeftClick + (long)(1000 / RandomUtils.INSTANCE.randomIntInRange(minCPS, maxCPS))) {
                this.leftClick();
                lastLeftClick = System.currentTimeMillis();
            }
        }
    }

    private final void rClickDown() {
        BotBase botBase = NineTBot.Companion.getBot();
        if (botBase == null ? false : botBase.toggled()) {
            rClickDown = true;
            KeyBinding.func_74510_a((int)NineTBot.Companion.getMc().field_71474_y.field_74313_G.func_151463_i(), (boolean)true);
        }
    }

    public final void rClickUp() {
        BotBase botBase = NineTBot.Companion.getBot();
        if (botBase == null ? false : botBase.toggled()) {
            rClickDown = false;
            KeyBinding.func_74510_a((int)NineTBot.Companion.getMc().field_71474_y.field_74313_G.func_151463_i(), (boolean)false);
        }
    }

    @SubscribeEvent
    public final void onTick(@NotNull TickEvent.ClientTickEvent ev) {
        block14: {
            int n;
            int n2;
            float f;
            float dpitch;
            float dyaw;
            block16: {
                float f2;
                block15: {
                    Number number;
                    Intrinsics.checkNotNullParameter((Object)ev, (String)"ev");
                    if (NineTBot.Companion.getMc().field_71439_g != null) {
                        BotBase botBase = NineTBot.Companion.getBot();
                        if (botBase == null ? false : botBase.toggled()) {
                            if (leftAC) {
                                this.leftACFunc();
                            }
                            if (leftClickDur > 0) {
                                int n3 = leftClickDur;
                                leftClickDur = n3 + -1;
                            } else {
                                KeyBinding.func_74510_a((int)NineTBot.Companion.getMc().field_71474_y.field_74312_F.func_151463_i(), (boolean)false);
                            }
                        }
                    }
                    if (NineTBot.Companion.getMc().field_71439_g == null) break block14;
                    BotBase botBase = NineTBot.Companion.getBot();
                    if (!(botBase == null ? false : botBase.toggled()) || !tracking) break block14;
                    BotBase botBase2 = NineTBot.Companion.getBot();
                    if ((botBase2 == null ? null : botBase2.opponent()) == null) break block14;
                    if (_runningAway) {
                        _usingProjectile = false;
                    }
                    BotBase botBase3 = NineTBot.Companion.getBot();
                    float[] rotations = EntityUtils.getRotations$default(EntityUtils.INSTANCE, (EntityPlayer)NineTBot.Companion.getMc().field_71439_g, (Entity)(botBase3 == null ? null : botBase3.opponent()), false, false, 8, null);
                    if (rotations == null) break block14;
                    if (_runningAway) {
                        if (runningRotations == null) {
                            runningRotations = rotations;
                            Intrinsics.checkNotNull((Object)runningRotations);
                            float[] fArray = runningRotations;
                            fArray[0] = fArray[0] + ((float)180 + (float)RandomUtils.INSTANCE.randomDoubleInRange(-5.0, 5.0));
                        }
                        Intrinsics.checkNotNull((Object)runningRotations);
                        rotations = runningRotations;
                    }
                    if (_usingPotion) {
                        if (splashAim == 0.0) {
                            splashAim = RandomUtils.INSTANCE.randomDoubleInRange(80.0, 90.0);
                        }
                        rotations[1] = (float)splashAim;
                    }
                    Config config = NineTBot.Companion.getConfig();
                    if (config == null) {
                        number = 0;
                    } else {
                        Float f3 = Float.valueOf(config.getLookRand());
                        number = f3;
                    }
                    double lookRand = ((Number)number).doubleValue();
                    dyaw = (float)((double)(rotations[0] - NineTBot.Companion.getMc().field_71439_g.field_70177_z) + RandomUtils.INSTANCE.randomDoubleInRange(-lookRand, lookRand));
                    dpitch = (float)((double)(rotations[1] - NineTBot.Companion.getMc().field_71439_g.field_70125_A) + RandomUtils.INSTANCE.randomDoubleInRange(-lookRand, lookRand));
                    EntityPlayer entityPlayer = (EntityPlayer)NineTBot.Companion.getMc().field_71439_g;
                    BotBase botBase4 = NineTBot.Companion.getBot();
                    Object object = botBase4 == null ? null : botBase4.opponent();
                    Intrinsics.checkNotNull((Object)object);
                    f2 = EntityUtils.INSTANCE.getDistanceNoY(entityPlayer, (Entity)object);
                    boolean bl = 0.0f <= f2 ? f2 <= 10.0f : false;
                    if (!bl) break block15;
                    f = 1.0f;
                    break block16;
                }
                f = (10.0f <= f2 ? f2 <= 20.0f : false) ? 0.6f : ((20.0f <= f2 ? f2 <= 30.0f : false) ? 0.4f : 0.2f);
            }
            float factor = f;
            Config config = NineTBot.Companion.getConfig();
            float maxRotH = (float)(config == null ? 10 : (n2 = config.getLookSpeedHorizontal())) * factor;
            Config config2 = NineTBot.Companion.getConfig();
            float maxRotV = (float)(config2 == null ? 5 : (n = config2.getLookSpeedVertical())) * factor;
            if (Math.abs(dyaw) > maxRotH) {
                float f4 = dyaw = dyaw > 0.0f ? maxRotH : -maxRotH;
            }
            if (Math.abs(dpitch) > maxRotV) {
                dpitch = dpitch > 0.0f ? maxRotV : -maxRotV;
            }
            EntityPlayerSP entityPlayerSP = NineTBot.Companion.getMc().field_71439_g;
            entityPlayerSP.field_70177_z += dyaw;
            entityPlayerSP = NineTBot.Companion.getMc().field_71439_g;
            entityPlayerSP.field_70125_A += dpitch;
        }
    }
}

