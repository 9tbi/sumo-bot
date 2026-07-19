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
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.Vec3
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package ninetb.tbot.bot.bots;

import ninetb.tbot.NineTBot;
import ninetb.tbot.bot.BotBase;
import ninetb.tbot.bot.StateManager;
import ninetb.tbot.bot.bots.Boxing;
import ninetb.tbot.bot.features.MovePriority;
import ninetb.tbot.bot.player.Combat;
import ninetb.tbot.bot.player.Inventory;
import ninetb.tbot.bot.player.LobbyMovement;
import ninetb.tbot.bot.player.Mouse;
import ninetb.tbot.bot.player.Movement;
import ninetb.tbot.core.Config;
import ninetb.tbot.utils.ChatUtils;
import ninetb.tbot.utils.EntityUtils;
import ninetb.tbot.utils.RandomUtils;
import ninetb.tbot.utils.TimeUtils;
import ninetb.tbot.utils.WorldUtils;
import java.util.ArrayList;
import java.util.Timer;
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
import net.minecraft.init.Blocks;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0005\u00a2\u0006\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\tH\u0014J\u0012\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u0007H\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\tH\u0014J\b\u0010\u0010\u001a\u00020\tH\u0014J\b\u0010\u0011\u001a\u00020\tH\u0014J\b\u0010\u0012\u001a\u00020\tH\u0014J\b\u0010\u0013\u001a\u00020\tH\u0014R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"Lninetb/tbot/bot/bots/Boxing;", "Lninetb/tbot/bot/BotBase;", "Lninetb/tbot/bot/features/MovePriority;", "()V", "fishTimer", "Ljava/util/Timer;", "tapping", "", "beforeLeave", "", "beforeStart", "fishFunc", "fish", "getName", "", "onAttack", "onGameEnd", "onGameStart", "onJoinGame", "onTick", "9tbot"})
public final class Boxing
extends BotBase
implements MovePriority {
    private boolean tapping;
    @Nullable
    private Timer fishTimer;

    public Boxing() {
        super("/play duels_boxing_duel", 0, 2, null);
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"wins", (Object)"player.stats.Duels.boxing_duel_wins"), TuplesKt.to((Object)"losses", (Object)"player.stats.Duels.boxing_duel_losses"), TuplesKt.to((Object)"ws", (Object)"player.stats.Duels.current_boxing_winstreak")};
        this.setStatKeys(MapsKt.mapOf((Pair[])pairArray));
    }

    @Override
    @NotNull
    public String getName() {
        return "Boxing";
    }

    @Override
    protected void onJoinGame() {
        Config config = NineTBot.Companion.getConfig();
        if (config == null ? false : config.getLobbyMovement()) {
            Movement.INSTANCE.startJumping();
            Movement.INSTANCE.startSprinting();
            Movement.INSTANCE.startForward();
        }
    }

    @Override
    protected void beforeStart() {
        Movement.INSTANCE.stopJumping();
        Movement.INSTANCE.stopForward();
        Movement.INSTANCE.stopSprinting();
    }

    @Override
    protected void beforeLeave() {
        Movement.INSTANCE.stopJumping();
        Movement.INSTANCE.stopForward();
        Movement.INSTANCE.stopSprinting();
    }

    @Override
    protected void onGameStart() {
        Movement.INSTANCE.startSprinting();
        Movement.INSTANCE.startForward();
        Config config = NineTBot.Companion.getConfig();
        if (config == null ? false : config.getBoxingFish()) {
            TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>((Object)this){

                public final void invoke() {
                    Boxing.access$onGameStart$fishFunc((Boxing)onGameStart.1.access$getReceiver$p(this));
                }

                public static final /* synthetic */ Object access$getReceiver$p(onGameStart.1 $this) {
                    return $this.receiver;
                }
            }), RandomUtils.INSTANCE.randomIntInRange(10000, 20000));
        }
    }

    private final void fishFunc(boolean fish) {
        if (StateManager.INSTANCE.getState() == StateManager.States.PLAYING) {
            if (fish) {
                Inventory.INSTANCE.setInvItem("fish");
            } else {
                Inventory.INSTANCE.setInvItem("sword");
            }
            this.fishTimer = TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(this, fish){
                final /* synthetic */ Boxing this$0;
                final /* synthetic */ boolean $fish;
                {
                    this.this$0 = $receiver;
                    this.$fish = $fish;
                    super(0);
                }

                public final void invoke() {
                    Boxing.access$fishFunc(this.this$0, !this.$fish);
                }
            }), RandomUtils.INSTANCE.randomIntInRange(10000, 20000));
        }
    }

    static /* synthetic */ void fishFunc$default(Boxing boxing, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            bl = true;
        }
        boxing.fishFunc(bl);
    }

    @Override
    protected void onGameEnd() {
        int timeout = RandomUtils.INSTANCE.randomIntInRange(100, 300);
        TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(this){
            final /* synthetic */ Boxing this$0;
            {
                this.this$0 = $receiver;
                super(0);
            }

            public final void invoke() {
                Movement.INSTANCE.clearAll();
                Mouse.INSTANCE.stopLeftAC();
                Combat.INSTANCE.stopRandomStrafe();
                Timer timer = Boxing.access$getFishTimer$p(this.this$0);
                if (timer != null) {
                    timer.cancel();
                }
            }
        }), timeout);
        TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>((Object)LobbyMovement.INSTANCE){

            public final void invoke() {
                ((LobbyMovement)this.receiver).postGame();
            }
        }), timeout + 50);
    }

    @Override
    protected void onAttack() {
        this.tapping = true;
        ChatUtils.INSTANCE.info("W-Tap");
        Combat.INSTANCE.wTap(100);
        TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(this){
            final /* synthetic */ Boxing this$0;
            {
                this.this$0 = $receiver;
                super(0);
            }

            public final void invoke() {
                Boxing.access$setTapping$p(this.this$0, false);
            }
        }), 100);
        if (this.getCombo() >= 3) {
            Movement.INSTANCE.clearLeftRight();
        }
    }

    @Override
    protected void onTick() {
        if (this.getMc().field_71439_g != null) {
            EntityPlayerSP entityPlayerSP = this.getMc().field_71439_g;
            Intrinsics.checkNotNullExpressionValue((Object)entityPlayerSP, (String)"mc.thePlayer");
            if (!Intrinsics.areEqual((Object)WorldUtils.INSTANCE.blockInFront((EntityPlayer)entityPlayerSP, 2.0f, 0.5f), (Object)Blocks.field_150350_a) && this.getMc().field_71439_g.field_70122_E) {
                Movement.INSTANCE.singleJump(RandomUtils.INSTANCE.randomIntInRange(150, 250));
            }
        }
        if (this.opponent() != null && this.getMc().field_71441_e != null && this.getMc().field_71439_g != null) {
            int n;
            float distance = EntityUtils.INSTANCE.getDistanceNoY((EntityPlayer)this.getMc().field_71439_g, (Entity)this.opponent());
            Config config = NineTBot.Companion.getConfig();
            int n2 = config == null ? 150 : (n = config.getMaxDistanceLook());
            if (distance < (float)n2) {
                Mouse.INSTANCE.startTracking();
            } else {
                Mouse.INSTANCE.stopTracking();
            }
            if (this.getCombo() < 3) {
                Config config2 = NineTBot.Companion.getConfig();
                int n3 = config2 == null ? 10 : (n = config2.getMaxDistanceAttack());
                if (distance < (float)n3) {
                    Mouse.INSTANCE.startLeftAC();
                } else {
                    Mouse.INSTANCE.stopLeftAC();
                }
            } else if ((double)distance < 3.5) {
                Mouse.INSTANCE.startLeftAC();
            } else {
                Mouse.INSTANCE.stopLeftAC();
            }
            if (this.getCombo() >= 3 && (double)distance >= 3.2 && this.getMc().field_71439_g.field_70122_E) {
                Movement.INSTANCE.singleJump(RandomUtils.INSTANCE.randomIntInRange(100, 150));
            }
            if ((double)distance < 1.5 || (double)distance < 2.7 && this.getCombo() >= 1) {
                Movement.INSTANCE.stopForward();
            } else if (!this.tapping) {
                Movement.INSTANCE.startForward();
            }
            Object[] objectArray = new Integer[]{0, 0};
            ArrayList movePriority = CollectionsKt.arrayListOf((Object[])objectArray);
            boolean clear = false;
            boolean randomStrafe = false;
            EntityPlayerSP entityPlayerSP = this.getMc().field_71439_g;
            Intrinsics.checkNotNullExpressionValue((Object)entityPlayerSP, (String)"mc.thePlayer");
            Entity entity = (Entity)entityPlayerSP;
            EntityPlayer entityPlayer = this.opponent();
            Intrinsics.checkNotNull((Object)entityPlayer);
            if (!EntityUtils.INSTANCE.entityFacingAway(entity, (Entity)entityPlayer)) {
                boolean bl = 15.0f <= distance ? distance <= 8.0f : false;
                if (bl) {
                    randomStrafe = true;
                } else {
                    boolean bl2 = 4.0f <= distance ? distance <= 8.0f : false;
                    if (bl2) {
                        entityPlayerSP = this.getMc().field_71439_g;
                        Intrinsics.checkNotNullExpressionValue((Object)entityPlayerSP, (String)"mc.thePlayer");
                        Entity entity2 = (Entity)entityPlayerSP;
                        EntityPlayer entityPlayer2 = this.opponent();
                        Intrinsics.checkNotNull((Object)entityPlayer2);
                        if (EntityUtils.INSTANCE.entityMovingLeft(entity2, (Entity)entityPlayer2)) {
                            movePriority.set(1, ((Number)movePriority.get(1)).intValue() + 1);
                        } else {
                            movePriority.set(0, ((Number)movePriority.get(0)).intValue() + 1);
                        }
                    } else if (distance < 4.0f) {
                        EntityPlayer entityPlayer3 = this.opponent();
                        Intrinsics.checkNotNull((Object)entityPlayer3);
                        float[] rotations = EntityUtils.getRotations$default(EntityUtils.INSTANCE, entityPlayer3, (Entity)this.getMc().field_71439_g, false, false, 8, null);
                        if (rotations != null) {
                            if (rotations[0] < 0.0f) {
                                movePriority.set(1, ((Number)movePriority.get(1)).intValue() + 5);
                            } else {
                                movePriority.set(0, ((Number)movePriority.get(0)).intValue() + 5);
                            }
                        }
                    }
                }
            } else {
                entityPlayerSP = this.getMc().field_71439_g;
                Intrinsics.checkNotNullExpressionValue((Object)entityPlayerSP, (String)"mc.thePlayer");
                if (WorldUtils.INSTANCE.leftOrRightToPoint((EntityPlayer)entityPlayerSP, new Vec3(0.0, 0.0, 0.0))) {
                    movePriority.set(0, ((Number)movePriority.get(0)).intValue() + 4);
                } else {
                    movePriority.set(1, ((Number)movePriority.get(1)).intValue() + 4);
                }
            }
            this.handle(clear, randomStrafe, movePriority);
        }
    }

    @Override
    public void handle(boolean clear, boolean randomStrafe, @NotNull ArrayList<Integer> movePriority) {
        MovePriority.DefaultImpls.handle(this, clear, randomStrafe, movePriority);
    }

    public static final /* synthetic */ void access$onGameStart$fishFunc(Boxing $receiver) {
        Boxing.fishFunc$default($receiver, false, 1, null);
    }

    public static final /* synthetic */ void access$fishFunc(Boxing $this, boolean fish) {
        $this.fishFunc(fish);
    }

    public static final /* synthetic */ Timer access$getFishTimer$p(Boxing $this) {
        return $this.fishTimer;
    }

    public static final /* synthetic */ void access$setTapping$p(Boxing $this, boolean bl) {
        $this.tapping = bl;
    }
}

