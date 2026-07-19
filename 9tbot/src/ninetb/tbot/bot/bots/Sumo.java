/*
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  net.minecraft.client.entity.EntityPlayerSP
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  org.jetbrains.annotations.NotNull
 */
package ninetb.tbot.bot.bots;

import ninetb.tbot.NineTBot;
import ninetb.tbot.bot.BotBase;
import ninetb.tbot.bot.StateManager;
import ninetb.tbot.bot.bots.Sumo;
import ninetb.tbot.bot.player.Combat;
import ninetb.tbot.bot.player.LobbyMovement;
import ninetb.tbot.bot.player.Mouse;
import ninetb.tbot.bot.player.Movement;
import ninetb.tbot.core.Config;
import ninetb.tbot.utils.EntityUtils;
import ninetb.tbot.utils.RandomUtils;
import ninetb.tbot.utils.TimeUtils;
import ninetb.tbot.utils.WorldUtils;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0014J\b\u0010\t\u001a\u00020\bH\u0014J\b\u0010\n\u001a\u00020\u000bH\u0016J\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000eJ\b\u0010\u0010\u001a\u00020\bH\u0014J\b\u0010\u0011\u001a\u00020\bH\u0014J\b\u0010\u0012\u001a\u00020\bH\u0014J\b\u0010\u0013\u001a\u00020\bH\u0014J\b\u0010\u0014\u001a\u00020\bH\u0014J\b\u0010\u0015\u001a\u00020\bH\u0014J\u000e\u0010\u0016\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0017\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2={"Lninetb/tbot/bot/bots/Sumo;", "Lninetb/tbot/bot/BotBase;", "()V", "opponentOffEdge", "", "tap50", "tapping", "beforeLeave", "", "beforeStart", "getName", "", "leftEdge", "distance", "", "nearEdge", "onAttack", "onFoundOpponent", "onGameEnd", "onGameStart", "onJoinGame", "onTick", "opponentNearEdge", "rightEdge", "9tbot"})
public final class Sumo
extends BotBase {
    private boolean tapping;
    private boolean opponentOffEdge;
    private boolean tap50;
    private long nineTBotLastJumpTime;

    public Sumo() {
        super("/play duels_sumo_duel", 0, 2, null);
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"wins", (Object)"player.stats.Duels.sumo_duel_wins"), TuplesKt.to((Object)"losses", (Object)"player.stats.Duels.sumo_duel_losses"), TuplesKt.to((Object)"ws", (Object)"player.stats.Duels.current_sumo_winstreak")};
        this.setStatKeys(MapsKt.mapOf((Pair[])pairArray));
    }

    @Override
    @NotNull
    public String getName() {
        return "Sumo";
    }

    @Override
    protected void onJoinGame() {
        Config config = NineTBot.Companion.getConfig();
        if (config == null ? false : config.getLobbyMovement()) {
            LobbyMovement.INSTANCE.sumo();
        }
    }

    @Override
    protected void beforeStart() {
        LobbyMovement.INSTANCE.stop();
    }

    @Override
    protected void beforeLeave() {
        LobbyMovement.INSTANCE.stop();
    }

    @Override
    protected void onGameStart() {
        LobbyMovement.INSTANCE.stop();
        Movement.INSTANCE.startSprinting();
        Movement.INSTANCE.startForward();
    }

    @Override
    protected void onGameEnd() {
        int timeout = RandomUtils.INSTANCE.randomIntInRange(100, 300);
        TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)onGameEnd.1.INSTANCE), timeout);
        TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>((Object)LobbyMovement.INSTANCE){

            public final void invoke() {
                ((LobbyMovement)this.receiver).postGame();
            }
        }), timeout + 50);
    }

    @Override
    protected void onAttack() {
        if (!this.tapping) {
            this.tapping = true;
            int dur = this.tap50 ? 50 : 100;
            int ticks = 20 / (1000 / dur);
            Combat.INSTANCE.wTap(dur);
            this.tap50 = !this.tap50;
            TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(this){
                final /* synthetic */ Sumo this$0;
                {
                    this.this$0 = $receiver;
                    super(0);
                }

                public final void invoke() {
                    Sumo.access$setTapping$p(this.this$0, false);
                }
            }), dur);
        }
    }

    @Override
    protected void onFoundOpponent() {
        Mouse.INSTANCE.startTracking();
    }

    public final boolean leftEdge(float distance) {
        EntityPlayerSP entityPlayerSP = this.getMc().field_71439_g;
        Intrinsics.checkNotNullExpressionValue((Object)entityPlayerSP, (String)"mc.thePlayer");
        return WorldUtils.INSTANCE.airOnLeft((EntityPlayer)entityPlayerSP, distance);
    }

    public final boolean rightEdge(float distance) {
        EntityPlayerSP entityPlayerSP = this.getMc().field_71439_g;
        Intrinsics.checkNotNullExpressionValue((Object)entityPlayerSP, (String)"mc.thePlayer");
        return WorldUtils.INSTANCE.airOnRight((EntityPlayer)entityPlayerSP, distance);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean nearEdge(float distance) {
        if (this.rightEdge(distance)) return true;
        if (this.leftEdge(distance)) return true;
        EntityPlayerSP entityPlayerSP = this.getMc().field_71439_g;
        Intrinsics.checkNotNullExpressionValue((Object)entityPlayerSP, (String)"mc.thePlayer");
        if (!WorldUtils.INSTANCE.airInBack((EntityPlayer)entityPlayerSP, distance)) return false;
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean opponentNearEdge(float distance) {
        EntityPlayer entityPlayer = this.opponent();
        Intrinsics.checkNotNull((Object)entityPlayer);
        if (WorldUtils.INSTANCE.airInBack(entityPlayer, distance)) return true;
        EntityPlayer entityPlayer2 = this.opponent();
        Intrinsics.checkNotNull((Object)entityPlayer2);
        if (WorldUtils.INSTANCE.airOnLeft(entityPlayer2, distance)) return true;
        EntityPlayer entityPlayer3 = this.opponent();
        Intrinsics.checkNotNull((Object)entityPlayer3);
        if (!WorldUtils.INSTANCE.airOnRight(entityPlayer3, distance)) return false;
        return true;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    protected void onTick() {
        if (this.opponent() == null || this.getMc().field_71439_g == null) ** GOTO lbl-1000
        v0 = this.opponent();
        Intrinsics.checkNotNull((Object)v0);
        if (WorldUtils.INSTANCE.entityOffEdge(v0)) ** GOTO lbl-1000
        if (this.opponentOffEdge) {
            v1 = (EntityPlayer)this.getMc().field_71439_g;
            v2 = this.opponent();
            Intrinsics.checkNotNull((Object)v2);
            ** if (!(EntityUtils.INSTANCE.getDistanceNoY((EntityPlayer)v1, (Entity)((Entity)v2)) > 6.0f)) goto lbl-1000
        }
        ** GOTO lbl-1000
lbl-1000:
        // 2 sources

        {
            v3 = true;
            ** GOTO lbl14
        }
lbl-1000:
        // 3 sources

        {
            v3 = this.opponentOffEdge = false;
        }
lbl14:
        // 2 sources

        if (!this.opponentOffEdge && this.getMc().field_71439_g != null && this.opponent() != null) {
            if (!this.getMc().field_71439_g.func_70051_ag()) {
                Movement.INSTANCE.startSprinting();
            }
            Mouse.INSTANCE.startTracking();
            distance = EntityUtils.INSTANCE.getDistanceNoY((EntityPlayer)this.getMc().field_71439_g, (Entity)this.opponent());
            v4 = NineTBot.Companion.getConfig();
            v5 = v4 == null ? 5 : (var3_2 = v4.getMaxDistanceAttack());
            if (distance > (float)v5) {
                Mouse.INSTANCE.stopLeftAC();
            } else {
                Mouse.INSTANCE.startLeftAC();
            }
            var3_3 = new Integer[]{0, 0};
            movePriority = CollectionsKt.arrayListOf((Object[])var3_3);
            clear = false;
            randomStrafe = false;
            if (distance > 3.0f) {
                var6_7 = this.getMc().field_71439_g;
                Intrinsics.checkNotNullExpressionValue((Object)var6_7, (String)"mc.thePlayer");
                le = WorldUtils.INSTANCE.distanceToLeftEdge((EntityPlayer)var6_7);
                var7_13 = this.getMc().field_71439_g;
                Intrinsics.checkNotNullExpressionValue((Object)var7_13, (String)"mc.thePlayer");
                re = WorldUtils.INSTANCE.distanceToRightEdge((EntityPlayer)var7_13);
                diff = Math.abs(Math.abs(le) - Math.abs(re));
                if (diff > 1) {
                    if (le < re) {
                        movePriority.set(1, ((Number)movePriority.get(1)).intValue() + 5);
                    } else if (re < le) {
                        movePriority.set(0, ((Number)movePriority.get(0)).intValue() + 5);
                    } else {
                        randomStrafe = true;
                    }
                } else {
                    randomStrafe = true;
                }
            } else {
                clear = true;
            }
            if (this.getCombo() >= 2) {
                clear = true;
            }
            if (this.getCombo() < 3 && distance >= 5.0f && this.getMc().field_71439_g.field_70122_E) {
                var5_10 = this.getMc().field_71439_g;
                Intrinsics.checkNotNullExpressionValue((Object)var5_10, (String)"mc.thePlayer");
                if (!WorldUtils.INSTANCE.airInFront((EntityPlayer)var5_10, 3.0f)) {
                    long now = System.currentTimeMillis();
                    if (now - this.nineTBotLastJumpTime >= 1000L) {
                        Movement.INSTANCE.singleJump(RandomUtils.INSTANCE.randomIntInRange(100, 150));
                        this.nineTBotLastJumpTime = now;
                    }
                }
            }
            if (this.getCombo() >= 3 && (double)distance >= 5.0 && this.getMc().field_71439_g.field_70122_E) {
                var5_10 = this.getMc().field_71439_g;
                Intrinsics.checkNotNullExpressionValue((Object)var5_10, (String)"mc.thePlayer");
                if (!WorldUtils.INSTANCE.airInFront((EntityPlayer)var5_10, 3.0f)) {
                    long now = System.currentTimeMillis();
                    if (now - this.nineTBotLastJumpTime >= 1000L) {
                        Movement.INSTANCE.singleJump(RandomUtils.INSTANCE.randomIntInRange(100, 150));
                        this.nineTBotLastJumpTime = now;
                    }
                }
            }
            if (clear) {
                Combat.INSTANCE.stopRandomStrafe();
                Movement.INSTANCE.clearLeftRight();
            } else if (!this.tapping) {
                if (randomStrafe) {
                    Combat.INSTANCE.startRandomStrafe(900, 1400);
                } else {
                    Combat.INSTANCE.stopRandomStrafe();
                    var5_11 = movePriority.get(0);
                    Intrinsics.checkNotNullExpressionValue(var5_11, (String)"movePriority[0]");
                    v6 = ((Number)var5_11).intValue();
                    var5_11 = movePriority.get(1);
                    Intrinsics.checkNotNullExpressionValue(var5_11, (String)"movePriority[1]");
                    if (v6 > ((Number)var5_11).intValue()) {
                        Movement.INSTANCE.stopRight();
                        Movement.INSTANCE.startLeft();
                    } else {
                        var5_11 = movePriority.get(1);
                        Intrinsics.checkNotNullExpressionValue(var5_11, (String)"movePriority[1]");
                        v7 = ((Number)var5_11).intValue();
                        var5_11 = movePriority.get(0);
                        Intrinsics.checkNotNullExpressionValue(var5_11, (String)"movePriority[0]");
                        if (v7 > ((Number)var5_11).intValue()) {
                            Movement.INSTANCE.stopLeft();
                            Movement.INSTANCE.startRight();
                        } else if (RandomUtils.INSTANCE.randomBool()) {
                            Movement.INSTANCE.startLeft();
                        } else {
                            Movement.INSTANCE.startRight();
                        }
                    }
                }
            }
            if ((double)distance < 1.2) {
                Movement.INSTANCE.stopForward();
            } else if (!this.tapping) {
                Movement.INSTANCE.startForward();
            }
            var5_12 = this.getMc().field_71439_g;
            Intrinsics.checkNotNullExpressionValue((Object)var5_12, (String)"mc.thePlayer");
            if (WorldUtils.INSTANCE.airInFront((EntityPlayer)var5_12, 2.0f) && this.getMc().field_71439_g.field_70122_E) {
                Movement.INSTANCE.startSneaking();
            } else {
                Movement.INSTANCE.stopSneaking();
            }
            var5_12 = this.getMc().field_71439_g;
            Intrinsics.checkNotNullExpressionValue((Object)var5_12, (String)"mc.thePlayer");
            if (WorldUtils.INSTANCE.airInBack((EntityPlayer)var5_12, 2.5f) && this.getMc().field_71439_g.field_70122_E) {
                Movement.INSTANCE.startForward();
                Movement.INSTANCE.clearLeftRight();
            }
        } else if (this.opponentOffEdge && StateManager.INSTANCE.getState() == StateManager.States.PLAYING) {
            Movement.INSTANCE.startSprinting();
            Movement.INSTANCE.startForward();
        }
    }

    public static final /* synthetic */ void access$setTapping$p(Sumo $this, boolean bl) {
        $this.tapping = bl;
    }
}
