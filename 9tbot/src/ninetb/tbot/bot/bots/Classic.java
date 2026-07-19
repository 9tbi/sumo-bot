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
 *  kotlin.text.StringsKt
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.Vec3
 *  org.jetbrains.annotations.NotNull
 */
package ninetb.tbot.bot.bots;

import ninetb.tbot.NineTBot;
import ninetb.tbot.bot.BotBase;
import ninetb.tbot.bot.features.Bow;
import ninetb.tbot.bot.features.MovePriority;
import ninetb.tbot.bot.features.Rod;
import ninetb.tbot.bot.player.Combat;
import ninetb.tbot.bot.player.Inventory;
import ninetb.tbot.bot.player.LobbyMovement;
import ninetb.tbot.bot.player.Mouse;
import ninetb.tbot.bot.player.Movement;
import ninetb.tbot.core.Config;
import ninetb.tbot.utils.EntityUtils;
import ninetb.tbot.utils.RandomUtils;
import ninetb.tbot.utils.TimeUtils;
import ninetb.tbot.utils.WorldUtils;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Timer;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0005\u00a2\u0006\u0002\u0010\u0005J\b\u0010\u001b\u001a\u00020\u001cH\u0014J\b\u0010\u001d\u001a\u00020\u001cH\u0014J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u001cH\u0014J\b\u0010!\u001a\u00020\u001cH\u0014J\b\u0010\"\u001a\u00020\u001cH\u0014J\b\u0010#\u001a\u00020\u001cH\u0014J\b\u0010$\u001a\u00020\u001cH\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\rX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a\u00a8\u0006%"}, d2={"Lninetb/tbot/bot/bots/Classic;", "Lninetb/tbot/bot/BotBase;", "Lninetb/tbot/bot/features/Bow;", "Lninetb/tbot/bot/features/Rod;", "Lninetb/tbot/bot/features/MovePriority;", "()V", "lastRod", "", "getLastRod", "()J", "setLastRod", "(J)V", "maxArrows", "", "getMaxArrows", "()I", "setMaxArrows", "(I)V", "shotsFired", "getShotsFired", "setShotsFired", "tapping", "", "getTapping", "()Z", "setTapping", "(Z)V", "beforeLeave", "", "beforeStart", "getName", "", "onAttack", "onGameEnd", "onGameStart", "onJoinGame", "onTick", "9tbot"})
public final class Classic
extends BotBase
implements Bow,
Rod,
MovePriority {
    private int shotsFired;
    private int maxArrows;
    private long lastRod;
    private boolean tapping;

    public Classic() {
        super("/play duels_classic_duel", 0, 2, null);
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"wins", (Object)"player.stats.Duels.classic_duel_wins"), TuplesKt.to((Object)"losses", (Object)"player.stats.Duels.classic_duel_losses"), TuplesKt.to((Object)"ws", (Object)"player.stats.Duels.current_classic_winstreak")};
        this.setStatKeys(MapsKt.mapOf((Pair[])pairArray));
        this.maxArrows = 5;
    }

    @Override
    @NotNull
    public String getName() {
        return "Classic";
    }

    public final int getShotsFired() {
        return this.shotsFired;
    }

    public final void setShotsFired(int n) {
        this.shotsFired = n;
    }

    public final int getMaxArrows() {
        return this.maxArrows;
    }

    public final void setMaxArrows(int n) {
        this.maxArrows = n;
    }

    public final long getLastRod() {
        return this.lastRod;
    }

    public final void setLastRod(long l) {
        this.lastRod = l;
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
        TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>((Object)Movement.INSTANCE){

            public final void invoke() {
                ((Movement)this.receiver).startJumping();
            }
        }), RandomUtils.INSTANCE.randomIntInRange(400, 1200));
    }

    @Override
    protected void onGameEnd() {
        int timeout = RandomUtils.INSTANCE.randomIntInRange(100, 300);
        this.shotsFired = 0;
        this.lastRod = 0L;
        Mouse.INSTANCE.stopLeftAC();
        Timer i2 = TimeUtils.INSTANCE.setInterval((Function0<Unit>)((Function0)new Function0<Unit>((Object)Mouse.INSTANCE){

            public final void invoke() {
                ((Mouse)this.receiver).stopLeftAC();
            }
        }), 100, 100);
        TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(i2){
            final /* synthetic */ Timer $i;
            {
                this.$i = $i;
                super(0);
            }

            public final void invoke() {
                Timer timer = this.$i;
                if (timer != null) {
                    timer.cancel();
                }
                Mouse.INSTANCE.stopTracking();
                Movement.INSTANCE.clearAll();
                Combat.INSTANCE.stopRandomStrafe();
            }
        }), timeout);
        TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>((Object)LobbyMovement.INSTANCE){

            public final void invoke() {
                ((LobbyMovement)this.receiver).postGame();
            }
        }), timeout + 50);
    }

    public final boolean getTapping() {
        return this.tapping;
    }

    public final void setTapping(boolean bl) {
        this.tapping = bl;
    }

    @Override
    protected void onAttack() {
        float distance = EntityUtils.INSTANCE.getDistanceNoY((EntityPlayer)this.getMc().field_71439_g, (Entity)this.opponent());
        if (distance < 3.0f) {
            if (this.getMc().field_71439_g != null && this.getMc().field_71439_g.func_70694_bm() != null) {
                String string = this.getMc().field_71439_g.func_70694_bm().func_77977_a();
                Intrinsics.checkNotNullExpressionValue((Object)string, (String)"mc.thePlayer.heldItem.unlocalizedName");
                String string2 = string.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"this as java.lang.String).toLowerCase(Locale.ROOT)");
                String n = string2;
                if (StringsKt.contains$default((CharSequence)n, (CharSequence)"rod", (boolean)false, (int)2, null)) {
                    Combat.INSTANCE.wTap(50);
                    this.tapping = true;
                    int n2 = this.getCombo();
                    this.setCombo(n2 + -1);
                    TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(this){
                        final /* synthetic */ Classic this$0;
                        {
                            this.this$0 = $receiver;
                            super(0);
                        }

                        public final void invoke() {
                            this.this$0.setTapping(false);
                        }
                    }), 300);
                } else if (StringsKt.contains$default((CharSequence)n, (CharSequence)"sword", (boolean)false, (int)2, null)) {
                    Mouse.INSTANCE.rClick(RandomUtils.INSTANCE.randomIntInRange(80, 100));
                }
            }
        } else {
            Combat.INSTANCE.wTap(100);
            this.tapping = true;
            TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(this){
                final /* synthetic */ Classic this$0;
                {
                    this.this$0 = $receiver;
                    super(0);
                }

                public final void invoke() {
                    this.this$0.setTapping(false);
                }
            }), 100);
        }
        if (this.getCombo() >= 3) {
            Movement.INSTANCE.clearLeftRight();
        }
    }

    /*
     * Unable to fully structure code
     */
    @Override
    protected void onTick() {
        block44: {
            block52: {
                block54: {
                    block53: {
                        block51: {
                            block50: {
                                block49: {
                                    block48: {
                                        block47: {
                                            block46: {
                                                block45: {
                                                    needJump = false;
                                                    if (this.getMc().field_71439_g != null) {
                                                        var2_2 = this.getMc().field_71439_g;
                                                        Intrinsics.checkNotNullExpressionValue((Object)var2_2, (String)"mc.thePlayer");
                                                        if (!Intrinsics.areEqual((Object)WorldUtils.INSTANCE.blockInFront((EntityPlayer)var2_2, 2.0f, 0.5f), (Object)Blocks.field_150350_a) && this.getMc().field_71439_g.field_70122_E) {
                                                            needJump = true;
                                                            Movement.INSTANCE.singleJump(RandomUtils.INSTANCE.randomIntInRange(150, 250));
                                                        }
                                                    }
                                                    if (this.opponent() == null || this.getMc().field_71441_e == null || this.getMc().field_71439_g == null) break block44;
                                                    if (!this.getMc().field_71439_g.func_70051_ag()) {
                                                        Movement.INSTANCE.startSprinting();
                                                    }
                                                    distance = EntityUtils.INSTANCE.getDistanceNoY((EntityPlayer)this.getMc().field_71439_g, (Entity)this.opponent());
                                                    v0 = NineTBot.Companion.getConfig();
                                                    v1 = v0 == null ? 150 : (var4_4 = v0.getMaxDistanceLook());
                                                    if (distance < (float)v1) {
                                                        Mouse.INSTANCE.startTracking();
                                                    } else {
                                                        Mouse.INSTANCE.stopTracking();
                                                    }
                                                    v2 = NineTBot.Companion.getConfig();
                                                    v3 = v2 == null ? 10 : (var4_4 = v2.getMaxDistanceAttack());
                                                    if (distance < (float)v3) {
                                                        if (this.getMc().field_71439_g.func_70694_bm() != null) {
                                                            var3_10 = this.getMc().field_71439_g.func_70694_bm().func_77977_a();
                                                            Intrinsics.checkNotNullExpressionValue((Object)var3_10, (String)"mc.thePlayer.heldItem.unlocalizedName");
                                                            var4_5 = var3_10.toLowerCase(Locale.ROOT);
                                                            Intrinsics.checkNotNullExpressionValue((Object)var4_5, (String)"this as java.lang.String).toLowerCase(Locale.ROOT)");
                                                            if (StringsKt.contains$default((CharSequence)var4_5, (CharSequence)"sword", (boolean)false, (int)2, null)) {
                                                                Mouse.INSTANCE.startLeftAC();
                                                            }
                                                        }
                                                    } else {
                                                        Mouse.INSTANCE.stopLeftAC();
                                                    }
                                                    if ((double)distance < 4.5 && Mouse.INSTANCE.isUsingProjectile()) {
                                                        var3_10 = this.getMc().field_71439_g.func_70694_bm().func_77977_a();
                                                        Intrinsics.checkNotNullExpressionValue((Object)var3_10, (String)"mc.thePlayer.heldItem.unlocalizedName");
                                                        var4_6 = var3_10.toLowerCase(Locale.ROOT);
                                                        Intrinsics.checkNotNullExpressionValue((Object)var4_6, (String)"this as java.lang.String).toLowerCase(Locale.ROOT)");
                                                        if (StringsKt.contains$default((CharSequence)var4_6, (CharSequence)"bow", (boolean)false, (int)2, null)) {
                                                            this.cancelBow((Function0<Unit>)((Function0)new Function0<Unit>(this){
                                                                final /* synthetic */ Classic this$0;
                                                                {
                                                                    this.this$0 = $receiver;
                                                                    super(0);
                                                                }

                                                                public final void invoke() {
                                                                    Classic classic = this.this$0;
                                                                    int n = classic.getShotsFired();
                                                                    classic.setShotsFired(n + 1);
                                                                }
                                                            }));
                                                        }
                                                    }
                                                    if (!((double)distance > 8.8)) break block45;
                                                    if (this.opponent() == null) ** GOTO lbl-1000
                                                    v4 = this.opponent();
                                                    Intrinsics.checkNotNull((Object)v4);
                                                    if (v4.func_70694_bm() == null) ** GOTO lbl-1000
                                                    v5 = this.opponent();
                                                    Intrinsics.checkNotNull((Object)v5);
                                                    var3_10 = v5.func_70694_bm().func_77977_a();
                                                    Intrinsics.checkNotNullExpressionValue((Object)var3_10, (String)"opponent()!!.heldItem.unlocalizedName");
                                                    var4_7 = var3_10.toLowerCase(Locale.ROOT);
                                                    Intrinsics.checkNotNullExpressionValue((Object)var4_7, (String)"this as java.lang.String).toLowerCase(Locale.ROOT)");
                                                    if (StringsKt.contains$default((CharSequence)var4_7, (CharSequence)"bow", (boolean)false, (int)2, null)) {
                                                        var3_10 = this.getMc().field_71439_g;
                                                        Intrinsics.checkNotNullExpressionValue((Object)var3_10, (String)"mc.thePlayer");
                                                        if (Intrinsics.areEqual((Object)WorldUtils.INSTANCE.blockInFront((EntityPlayer)var3_10, 2.0f, 0.5f), (Object)Blocks.field_150350_a)) {
                                                            var3_10 = this.getMc().field_71439_g;
                                                            Intrinsics.checkNotNullExpressionValue((Object)var3_10, (String)"mc.thePlayer");
                                                            v6 = (Entity)var3_10;
                                                            v7 = this.opponent();
                                                            Intrinsics.checkNotNull((Object)v7);
                                                            if (!EntityUtils.INSTANCE.entityFacingAway(v6, (Entity)v7) && !needJump) {
                                                                Movement.INSTANCE.stopJumping();
                                                            } else {
                                                                Movement.INSTANCE.startJumping();
                                                            }
                                                        } else {
                                                            Movement.INSTANCE.startJumping();
                                                        }
                                                    } else lbl-1000:
                                                    // 3 sources

                                                    {
                                                        Movement.INSTANCE.startJumping();
                                                    }
                                                    break block46;
                                                }
                                                if (!needJump) {
                                                    var3_10 = this.getMc().field_71439_g;
                                                    Intrinsics.checkNotNullExpressionValue((Object)var3_10, (String)"mc.thePlayer");
                                                    v8 = (Entity)var3_10;
                                                    v9 = this.opponent();
                                                    Intrinsics.checkNotNull((Object)v9);
                                                    if (!EntityUtils.INSTANCE.entityFacingAway(v8, (Entity)v9)) {
                                                        Movement.INSTANCE.stopJumping();
                                                    } else {
                                                        Movement.INSTANCE.startJumping();
                                                    }
                                                }
                                            }
                                            var4_8 = new Integer[]{0, 0};
                                            movePriority = CollectionsKt.arrayListOf((Object[])var4_8);
                                            clear = false;
                                            randomStrafe = false;
                                            if (distance < 1.0f || (double)distance < 2.7 && this.getCombo() >= 1) {
                                                Movement.INSTANCE.stopForward();
                                            } else if (!this.tapping) {
                                                Movement.INSTANCE.startForward();
                                            }
                                            if ((double)distance < 1.5 && this.getMc().field_71439_g.func_70694_bm() != null) {
                                                var6_12 = this.getMc().field_71439_g.func_70694_bm().func_77977_a();
                                                Intrinsics.checkNotNullExpressionValue((Object)var6_12, (String)"mc.thePlayer.heldItem.unlocalizedName");
                                                var7_18 = var6_12.toLowerCase(Locale.ROOT);
                                                Intrinsics.checkNotNullExpressionValue((Object)var7_18, (String)"this as java.lang.String).toLowerCase(Locale.ROOT)");
                                                if (!StringsKt.contains$default((CharSequence)var7_18, (CharSequence)"sword", (boolean)false, (int)2, null)) {
                                                    Inventory.INSTANCE.setInvItem("sword");
                                                    Mouse.INSTANCE.rClickUp();
                                                    Mouse.INSTANCE.startLeftAC();
                                                }
                                            }
                                            if (4.8 <= (var6_13 = (double)distance) ? var6_13 <= 6.5 : false) break block47;
                                            var6_13 = distance;
                                            v10 = 9.0 <= var6_13 ? var6_13 <= 9.5 : false;
                                            if (!v10) break block48;
                                        }
                                        var6_14 = this.getMc().field_71439_g;
                                        Intrinsics.checkNotNullExpressionValue((Object)var6_14, (String)"mc.thePlayer");
                                        v11 = (Entity)var6_14;
                                        v12 = this.opponent();
                                        Intrinsics.checkNotNull((Object)v12);
                                        if (!EntityUtils.INSTANCE.entityFacingAway(v11, (Entity)v12) && !Mouse.INSTANCE.isUsingProjectile() && System.currentTimeMillis() - this.lastRod > 500L) {
                                            this.lastRod = System.currentTimeMillis();
                                            this.useRod();
                                        }
                                    }
                                    if (this.getCombo() >= 3 && (double)distance >= 3.2 && this.getMc().field_71439_g.field_70122_E) {
                                        Movement.INSTANCE.singleJump(RandomUtils.INSTANCE.randomIntInRange(100, 150));
                                    }
                                    var6_15 = this.getMc().field_71439_g;
                                    Intrinsics.checkNotNullExpressionValue((Object)var6_15, (String)"mc.thePlayer");
                                    v13 = (Entity)var6_15;
                                    v14 = this.opponent();
                                    Intrinsics.checkNotNull((Object)v14);
                                    if (!EntityUtils.INSTANCE.entityFacingAway(v13, (Entity)v14)) break block49;
                                    if (7.0f <= distance ? distance <= 30.0f : false) break block50;
                                }
                                v15 = 28.0 <= (var6_16 = (double)distance) ? var6_16 <= 33.0 : false;
                                if (!v15) break block51;
                                var6_15 = this.getMc().field_71439_g;
                                Intrinsics.checkNotNullExpressionValue((Object)var6_15, (String)"mc.thePlayer");
                                v16 = (Entity)var6_15;
                                v17 = this.opponent();
                                Intrinsics.checkNotNull((Object)v17);
                                if (EntityUtils.INSTANCE.entityFacingAway(v16, (Entity)v17)) break block51;
                            }
                            if (distance > 5.0f && !Mouse.INSTANCE.isUsingProjectile() && this.shotsFired < this.maxArrows) {
                                clear = true;
                                this.useBow(distance, (Function0<Unit>)((Function0)new Function0<Unit>(this){
                                    final /* synthetic */ Classic this$0;
                                    {
                                        this.this$0 = $receiver;
                                        super(0);
                                    }

                                    public final void invoke() {
                                        Classic classic = this.this$0;
                                        int n = classic.getShotsFired();
                                        classic.setShotsFired(n + 1);
                                    }
                                }));
                            } else {
                                clear = false;
                                var6_15 = this.getMc().field_71439_g;
                                Intrinsics.checkNotNullExpressionValue((Object)var6_15, (String)"mc.thePlayer");
                                if (WorldUtils.INSTANCE.leftOrRightToPoint((EntityPlayer)var6_15, new Vec3(0.0, 0.0, 0.0))) {
                                    movePriority.set(0, ((Number)movePriority.get(0)).intValue() + 4);
                                } else {
                                    movePriority.set(1, ((Number)movePriority.get(1)).intValue() + 4);
                                }
                            }
                            break block52;
                        }
                        var6_17 = this.getMc().field_71439_g;
                        Intrinsics.checkNotNullExpressionValue((Object)var6_17, (String)"mc.thePlayer");
                        v18 = (Entity)var6_17;
                        v19 = this.opponent();
                        Intrinsics.checkNotNull((Object)v19);
                        if (!EntityUtils.INSTANCE.entityFacingAway(v18, (Entity)v19)) break block53;
                        var6_17 = this.getMc().field_71439_g;
                        Intrinsics.checkNotNullExpressionValue((Object)var6_17, (String)"mc.thePlayer");
                        if (WorldUtils.INSTANCE.leftOrRightToPoint((EntityPlayer)var6_17, new Vec3(0.0, 0.0, 0.0))) {
                            movePriority.set(0, ((Number)movePriority.get(0)).intValue() + 4);
                        } else {
                            movePriority.set(1, ((Number)movePriority.get(1)).intValue() + 4);
                        }
                        break block52;
                    }
                    v20 = 15.0f <= distance ? distance <= 8.0f : false;
                    if (!v20) break block54;
                    randomStrafe = true;
                    break block52;
                }
                randomStrafe = false;
                if (this.opponent() == null) ** GOTO lbl-1000
                v21 = this.opponent();
                Intrinsics.checkNotNull((Object)v21);
                if (v21.func_70694_bm() == null) ** GOTO lbl-1000
                v22 = this.opponent();
                Intrinsics.checkNotNull((Object)v22);
                var6_17 = v22.func_70694_bm().func_77977_a();
                Intrinsics.checkNotNullExpressionValue((Object)var6_17, (String)"opponent()!!.heldItem.unlocalizedName");
                var7_18 = var6_17.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue((Object)var7_18, (String)"this as java.lang.String).toLowerCase(Locale.ROOT)");
                if (StringsKt.contains$default((CharSequence)var7_18, (CharSequence)"bow", (boolean)false, (int)2, null)) ** GOTO lbl-1000
                v23 = this.opponent();
                Intrinsics.checkNotNull((Object)v23);
                var6_17 = v23.func_70694_bm().func_77977_a();
                Intrinsics.checkNotNullExpressionValue((Object)var6_17, (String)"opponent()!!.heldItem.unlocalizedName");
                var7_18 = var6_17.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue((Object)var7_18, (String)"this as java.lang.String).toLowerCase(Locale.ROOT)");
                if (StringsKt.contains$default((CharSequence)var7_18, (CharSequence)"rod", (boolean)false, (int)2, null)) lbl-1000:
                // 2 sources

                {
                    randomStrafe = true;
                    if (distance < 15.0f && !needJump) {
                        Movement.INSTANCE.stopJumping();
                    }
                } else if (distance < 8.0f) {
                    v24 = this.opponent();
                    Intrinsics.checkNotNull((Object)v24);
                    rotations = EntityUtils.getRotations$default(EntityUtils.INSTANCE, v24, (Entity)this.getMc().field_71439_g, false, false, 8, null);
                    if (rotations != null) {
                        if (rotations[0] < 0.0f) {
                            movePriority.set(1, ((Number)movePriority.get(1)).intValue() + 5);
                        } else {
                            movePriority.set(0, ((Number)movePriority.get(0)).intValue() + 5);
                        }
                    }
                }
            }
            this.handle(clear, randomStrafe, movePriority);
        }
    }

    @Override
    public void useBow(float distance, @NotNull Function0<Unit> cb) {
        Bow.DefaultImpls.useBow(this, distance, cb);
    }

    @Override
    public void cancelBow(@NotNull Function0<Unit> cb) {
        Bow.DefaultImpls.cancelBow(this, cb);
    }

    @Override
    public void useRod() {
        Rod.DefaultImpls.useRod(this);
    }

    @Override
    public void handle(boolean clear, boolean randomStrafe, @NotNull ArrayList<Integer> movePriority) {
        MovePriority.DefaultImpls.handle(this, clear, randomStrafe, movePriority);
    }
}

