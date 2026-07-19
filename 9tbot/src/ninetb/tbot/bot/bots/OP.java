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
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.util.Vec3
 *  org.jetbrains.annotations.NotNull
 */
package ninetb.tbot.bot.bots;

import ninetb.tbot.NineTBot;
import ninetb.tbot.bot.BotBase;
import ninetb.tbot.bot.features.Bow;
import ninetb.tbot.bot.features.Gap;
import ninetb.tbot.bot.features.MovePriority;
import ninetb.tbot.bot.features.Potion;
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
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006B\u0005\u00a2\u0006\u0002\u0010\u0007J\b\u00108\u001a\u000209H\u0014J\b\u0010:\u001a\u000209H\u0014J\b\u0010;\u001a\u00020<H\u0016J\b\u0010=\u001a\u000209H\u0014J\b\u0010>\u001a\u000209H\u0014J\b\u0010?\u001a\u000209H\u0014J\b\u0010@\u001a\u000209H\u0014J\b\u0010A\u001a\u000209H\u0014R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u000fX\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\u001a\u0010\u0017\u001a\u00020\u000fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001a\u0010\u001a\u001a\u00020\u000fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0011\"\u0004\b\u001c\u0010\u0013R\u001a\u0010\u001d\u001a\u00020\u000fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010\u0013R\u001a\u0010 \u001a\u00020\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u000b\"\u0004\b\"\u0010\rR\u001a\u0010#\u001a\u00020\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u000b\"\u0004\b%\u0010\rR\u001a\u0010&\u001a\u00020\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u000b\"\u0004\b(\u0010\rR\u001a\u0010)\u001a\u00020\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u000b\"\u0004\b+\u0010\rR\u001a\u0010,\u001a\u00020\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u000b\"\u0004\b.\u0010\rR\u001a\u0010/\u001a\u00020\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u000b\"\u0004\b1\u0010\rR\u001a\u00102\u001a\u000203X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107\u00a8\u0006B"}, d2={"Lninetb/tbot/bot/bots/OP;", "Lninetb/tbot/bot/BotBase;", "Lninetb/tbot/bot/features/Bow;", "Lninetb/tbot/bot/features/Rod;", "Lninetb/tbot/bot/features/MovePriority;", "Lninetb/tbot/bot/features/Potion;", "Lninetb/tbot/bot/features/Gap;", "()V", "gapsLeft", "", "getGapsLeft", "()I", "setGapsLeft", "(I)V", "lastGap", "", "getLastGap", "()J", "setLastGap", "(J)V", "lastPotion", "getLastPotion", "setLastPotion", "lastRegenUse", "getLastRegenUse", "setLastRegenUse", "lastRod", "getLastRod", "setLastRod", "lastSpeedUse", "getLastSpeedUse", "setLastSpeedUse", "maxArrows", "getMaxArrows", "setMaxArrows", "regenDamage", "getRegenDamage", "setRegenDamage", "regenPotsLeft", "getRegenPotsLeft", "setRegenPotsLeft", "shotsFired", "getShotsFired", "setShotsFired", "speedDamage", "getSpeedDamage", "setSpeedDamage", "speedPotsLeft", "getSpeedPotsLeft", "setSpeedPotsLeft", "tapping", "", "getTapping", "()Z", "setTapping", "(Z)V", "beforeLeave", "", "beforeStart", "getName", "", "onAttack", "onGameEnd", "onGameStart", "onJoinGame", "onTick", "9tbot"})
public final class OP
extends BotBase
implements Bow,
Rod,
MovePriority,
Potion,
Gap {
    private int shotsFired;
    private int maxArrows;
    private int speedDamage;
    private int regenDamage;
    private int speedPotsLeft;
    private int regenPotsLeft;
    private int gapsLeft;
    private long lastSpeedUse;
    private long lastRegenUse;
    private long lastPotion;
    private long lastGap;
    private long lastRod;
    private boolean tapping;

    public OP() {
        super("/play duels_op_duel", 0, 2, null);
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"wins", (Object)"player.stats.Duels.op_duel_wins"), TuplesKt.to((Object)"losses", (Object)"player.stats.Duels.op_duel_losses"), TuplesKt.to((Object)"ws", (Object)"player.stats.Duels.current_op_winstreak")};
        this.setStatKeys(MapsKt.mapOf((Pair[])pairArray));
        this.maxArrows = 20;
        this.speedDamage = 16386;
        this.regenDamage = 16385;
        this.speedPotsLeft = 2;
        this.regenPotsLeft = 2;
        this.gapsLeft = 6;
    }

    @Override
    @NotNull
    public String getName() {
        return "OP";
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

    public final int getSpeedDamage() {
        return this.speedDamage;
    }

    public final void setSpeedDamage(int n) {
        this.speedDamage = n;
    }

    public final int getRegenDamage() {
        return this.regenDamage;
    }

    public final void setRegenDamage(int n) {
        this.regenDamage = n;
    }

    public final int getSpeedPotsLeft() {
        return this.speedPotsLeft;
    }

    public final void setSpeedPotsLeft(int n) {
        this.speedPotsLeft = n;
    }

    public final int getRegenPotsLeft() {
        return this.regenPotsLeft;
    }

    public final void setRegenPotsLeft(int n) {
        this.regenPotsLeft = n;
    }

    public final int getGapsLeft() {
        return this.gapsLeft;
    }

    public final void setGapsLeft(int n) {
        this.gapsLeft = n;
    }

    public final long getLastSpeedUse() {
        return this.lastSpeedUse;
    }

    public final void setLastSpeedUse(long l) {
        this.lastSpeedUse = l;
    }

    public final long getLastRegenUse() {
        return this.lastRegenUse;
    }

    public final void setLastRegenUse(long l) {
        this.lastRegenUse = l;
    }

    @Override
    public long getLastPotion() {
        return this.lastPotion;
    }

    @Override
    public void setLastPotion(long l) {
        this.lastPotion = l;
    }

    @Override
    public long getLastGap() {
        return this.lastGap;
    }

    @Override
    public void setLastGap(long l) {
        this.lastGap = l;
    }

    public final long getLastRod() {
        return this.lastRod;
    }

    public final void setLastRod(long l) {
        this.lastRod = l;
    }

    public final boolean getTapping() {
        return this.tapping;
    }

    public final void setTapping(boolean bl) {
        this.tapping = bl;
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
        this.shotsFired = 0;
        this.speedPotsLeft = 2;
        this.regenPotsLeft = 2;
        this.gapsLeft = 6;
        this.lastSpeedUse = 0L;
        this.lastRegenUse = 0L;
        this.setLastPotion(0L);
        this.setLastGap(0L);
        this.lastRod = 0L;
        Mouse.INSTANCE.stopLeftAC();
        int timeout = RandomUtils.INSTANCE.randomIntInRange(100, 300);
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
        }), RandomUtils.INSTANCE.randomIntInRange(200, 400));
        TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>((Object)LobbyMovement.INSTANCE){

            public final void invoke() {
                ((LobbyMovement)this.receiver).postGame();
            }
        }), timeout + 50);
    }

    @Override
    protected void onAttack() {
        float distance = EntityUtils.INSTANCE.getDistanceNoY((EntityPlayer)this.getMc().field_71439_g, (Entity)this.opponent());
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
                    final /* synthetic */ OP this$0;
                    {
                        this.this$0 = $receiver;
                        super(0);
                    }

                    public final void invoke() {
                        this.this$0.setTapping(false);
                    }
                }), 300);
            } else if (StringsKt.contains$default((CharSequence)n, (CharSequence)"sword", (boolean)false, (int)2, null)) {
                if (distance < 2.0f) {
                    Mouse.INSTANCE.rClick(RandomUtils.INSTANCE.randomIntInRange(60, 90));
                } else {
                    Combat.INSTANCE.wTap(100);
                    this.tapping = true;
                    TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(this){
                        final /* synthetic */ OP this$0;
                        {
                            this.this$0 = $receiver;
                            super(0);
                        }

                        public final void invoke() {
                            this.this$0.setTapping(false);
                        }
                    }), 100);
                }
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    @Override
    protected void onTick() {
        block45: {
            block48: {
                block56: {
                    block55: {
                        block54: {
                            block53: {
                                block52: {
                                    block51: {
                                        block50: {
                                            block49: {
                                                block47: {
                                                    block46: {
                                                        if (this.opponent() == null || this.getMc().field_71441_e == null || this.getMc().field_71439_g == null) break block45;
                                                        if (!this.getMc().field_71439_g.func_70051_ag()) {
                                                            Movement.INSTANCE.startSprinting();
                                                        }
                                                        distance = EntityUtils.INSTANCE.getDistanceNoY((EntityPlayer)this.getMc().field_71439_g, (Entity)this.opponent());
                                                        hasSpeed = false;
                                                        for (PotionEffect effect : this.getMc().field_71439_g.func_70651_bq()) {
                                                            var5_11 = effect.func_76453_d();
                                                            Intrinsics.checkNotNullExpressionValue((Object)var5_11, (String)"effect.effectName");
                                                            var6_13 = var5_11.toLowerCase(Locale.ROOT);
                                                            Intrinsics.checkNotNullExpressionValue((Object)var6_13, (String)"this as java.lang.String).toLowerCase(Locale.ROOT)");
                                                            if (!StringsKt.contains$default((CharSequence)var6_13, (CharSequence)"speed", (boolean)false, (int)2, null)) continue;
                                                            hasSpeed = true;
                                                        }
                                                        v0 = NineTBot.Companion.getConfig();
                                                        v1 = v0 == null ? 150 : (effect = v0.getMaxDistanceLook());
                                                        if (distance < (float)v1) {
                                                            Mouse.INSTANCE.startTracking();
                                                        } else {
                                                            Mouse.INSTANCE.stopTracking();
                                                        }
                                                        v2 = NineTBot.Companion.getConfig();
                                                        v3 = v2 == null ? 10 : (effect = v2.getMaxDistanceAttack());
                                                        if (distance < (float)v3) {
                                                            if (this.getMc().field_71439_g.func_70694_bm() != null) {
                                                                var3_3 = this.getMc().field_71439_g.func_70694_bm().func_77977_a();
                                                                Intrinsics.checkNotNullExpressionValue((Object)var3_3, (String)"mc.thePlayer.heldItem.unlocalizedName");
                                                                effect = var3_3.toLowerCase(Locale.ROOT);
                                                                Intrinsics.checkNotNullExpressionValue((Object)effect, (String)"this as java.lang.String).toLowerCase(Locale.ROOT)");
                                                                if (StringsKt.contains$default((CharSequence)effect, (CharSequence)"sword", (boolean)false, (int)2, null)) {
                                                                    Mouse.INSTANCE.startLeftAC();
                                                                }
                                                            }
                                                        } else {
                                                            Mouse.INSTANCE.stopLeftAC();
                                                        }
                                                        if (!((double)distance > 8.8)) break block46;
                                                        if (this.opponent() == null) ** GOTO lbl-1000
                                                        v4 = this.opponent();
                                                        Intrinsics.checkNotNull((Object)v4);
                                                        if (v4.func_70694_bm() == null) ** GOTO lbl-1000
                                                        v5 = this.opponent();
                                                        Intrinsics.checkNotNull((Object)v5);
                                                        var3_3 = v5.func_70694_bm().func_77977_a();
                                                        Intrinsics.checkNotNullExpressionValue((Object)var3_3, (String)"opponent()!!.heldItem.unlocalizedName");
                                                        effect = var3_3.toLowerCase(Locale.ROOT);
                                                        Intrinsics.checkNotNullExpressionValue((Object)effect, (String)"this as java.lang.String).toLowerCase(Locale.ROOT)");
                                                        if (StringsKt.contains$default((CharSequence)effect, (CharSequence)"bow", (boolean)false, (int)2, null)) {
                                                            if (!Mouse.INSTANCE.isRunningAway()) {
                                                                Movement.INSTANCE.stopJumping();
                                                            }
                                                        } else if (!hasSpeed) {
                                                            Movement.INSTANCE.startJumping();
                                                        }
                                                        break block47;
                                                    }
                                                    var3_3 = this.getMc().field_71439_g;
                                                    Intrinsics.checkNotNullExpressionValue((Object)var3_3, (String)"mc.thePlayer");
                                                    v6 = (Entity)var3_3;
                                                    v7 = this.opponent();
                                                    Intrinsics.checkNotNull((Object)v7);
                                                    if (!EntityUtils.INSTANCE.entityFacingAway(v6, (Entity)v7)) {
                                                        Movement.INSTANCE.stopJumping();
                                                    } else if (!hasSpeed) {
                                                        Movement.INSTANCE.startJumping();
                                                    }
                                                }
                                                effect = new Integer[]{0, 0};
                                                movePriority = CollectionsKt.arrayListOf((Object[])effect);
                                                clear = false;
                                                randomStrafe = false;
                                                if ((double)distance < 0.7 || (double)distance < 1.4 && this.getCombo() >= 1) {
                                                    Movement.INSTANCE.stopForward();
                                                } else if (!this.tapping) {
                                                    Movement.INSTANCE.startForward();
                                                }
                                                if ((double)distance < 1.5 && this.getMc().field_71439_g.func_70694_bm() != null) {
                                                    var6_13 = this.getMc().field_71439_g.func_70694_bm().func_77977_a();
                                                    Intrinsics.checkNotNullExpressionValue((Object)var6_13, (String)"mc.thePlayer.heldItem.unlocalizedName");
                                                    var7_27 = var6_13.toLowerCase(Locale.ROOT);
                                                    Intrinsics.checkNotNullExpressionValue((Object)var7_27, (String)"this as java.lang.String).toLowerCase(Locale.ROOT)");
                                                    if (!StringsKt.contains$default((CharSequence)var7_27, (CharSequence)"sword", (boolean)false, (int)2, null) && !Mouse.INSTANCE.isUsingPotion()) {
                                                        Inventory.INSTANCE.setInvItem("sword");
                                                        Mouse.INSTANCE.rClickUp();
                                                        Mouse.INSTANCE.startLeftAC();
                                                    }
                                                }
                                                if (!hasSpeed && this.speedPotsLeft > 0 && System.currentTimeMillis() - this.lastSpeedUse > 15000L && System.currentTimeMillis() - this.getLastPotion() > 3500L) {
                                                    v8 = (double)distance < 3.5;
                                                    var6_13 = this.getMc().field_71439_g;
                                                    Intrinsics.checkNotNullExpressionValue((Object)var6_13, (String)"mc.thePlayer");
                                                    v9 = (Entity)var6_13;
                                                    v10 = this.opponent();
                                                    Intrinsics.checkNotNull((Object)v10);
                                                    this.useSplashPotion(this.speedDamage, v8, EntityUtils.INSTANCE.entityFacingAway(v9, (Entity)v10));
                                                    var6_14 = this.speedPotsLeft;
                                                    this.speedPotsLeft = var6_14 + -1;
                                                    this.lastSpeedUse = System.currentTimeMillis();
                                                }
                                                var6_15 = this.getMc().field_71439_g;
                                                Intrinsics.checkNotNullExpressionValue((Object)var6_15, (String)"mc.thePlayer");
                                                if (!Intrinsics.areEqual((Object)WorldUtils.INSTANCE.blockInFront((EntityPlayer)var6_15, 3.0f, 1.5f), (Object)Blocks.field_150350_a)) {
                                                    Mouse.INSTANCE.setRunningAway(false);
                                                }
                                                if ((distance > 3.0f && this.getMc().field_71439_g.func_110143_aJ() < 12.0f || this.getMc().field_71439_g.func_110143_aJ() < 9.0f) && this.getCombo() < 2) {
                                                    v11 = this.getMc().field_71439_g.func_110143_aJ();
                                                    v12 = this.opponent();
                                                    Intrinsics.checkNotNull((Object)v12);
                                                    if (v11 <= v12.func_110143_aJ() && !Mouse.INSTANCE.isUsingProjectile() && !Mouse.INSTANCE.isRunningAway() && !Mouse.INSTANCE.isUsingPotion() && System.currentTimeMillis() - this.getLastPotion() > 4000L) {
                                                        if (this.regenPotsLeft > 0 && System.currentTimeMillis() - this.lastRegenUse > 4000L) {
                                                            v13 = distance < 2.0f;
                                                            var6_15 = this.getMc().field_71439_g;
                                                            Intrinsics.checkNotNullExpressionValue((Object)var6_15, (String)"mc.thePlayer");
                                                            v14 = (Entity)var6_15;
                                                            v15 = this.opponent();
                                                            Intrinsics.checkNotNull((Object)v15);
                                                            this.useSplashPotion(this.regenDamage, v13, EntityUtils.INSTANCE.entityFacingAway(v14, (Entity)v15));
                                                            var6_16 = this.regenPotsLeft;
                                                            this.regenPotsLeft = var6_16 + -1;
                                                            this.lastRegenUse = System.currentTimeMillis();
                                                        } else if (this.regenPotsLeft == 0 && System.currentTimeMillis() - this.lastRegenUse > 4000L && this.gapsLeft > 0 && System.currentTimeMillis() - this.getLastGap() > 4000L) {
                                                            v16 = distance < 2.0f;
                                                            var6_15 = this.getMc().field_71439_g;
                                                            Intrinsics.checkNotNullExpressionValue((Object)var6_15, (String)"mc.thePlayer");
                                                            v17 = (Entity)var6_15;
                                                            v18 = this.opponent();
                                                            Intrinsics.checkNotNull((Object)v18);
                                                            this.useGap(distance, v16, EntityUtils.INSTANCE.entityFacingAway(v17, (Entity)v18));
                                                            var6_17 = this.gapsLeft;
                                                            this.gapsLeft = var6_17 + -1;
                                                        }
                                                    }
                                                }
                                                if ((double)distance < 4.5 && Mouse.INSTANCE.isUsingProjectile() && this.getMc().field_71439_g.func_70694_bm() != null) {
                                                    var6_18 = this.getMc().field_71439_g.func_70694_bm().func_77977_a();
                                                    Intrinsics.checkNotNullExpressionValue((Object)var6_18, (String)"mc.thePlayer.heldItem.unlocalizedName");
                                                    var7_27 = var6_18.toLowerCase(Locale.ROOT);
                                                    Intrinsics.checkNotNullExpressionValue((Object)var7_27, (String)"this as java.lang.String).toLowerCase(Locale.ROOT)");
                                                    if (StringsKt.contains$default((CharSequence)var7_27, (CharSequence)"bow", (boolean)false, (int)2, null)) {
                                                        this.cancelBow((Function0<Unit>)((Function0)new Function0<Unit>(this){
                                                            final /* synthetic */ OP this$0;
                                                            {
                                                                this.this$0 = $receiver;
                                                                super(0);
                                                            }

                                                            public final void invoke() {
                                                                OP oP = this.this$0;
                                                                int n = oP.getShotsFired();
                                                                oP.setShotsFired(n + 1);
                                                            }
                                                        }));
                                                    }
                                                }
                                                if (Mouse.INSTANCE.isUsingProjectile() || Mouse.INSTANCE.isRunningAway() || Mouse.INSTANCE.isUsingPotion() || Mouse.INSTANCE.getRClickDown() || System.currentTimeMillis() - this.getLastGap() <= 2500L) break block48;
                                                var6_19 = distance;
                                                if (4.8 <= var6_19 ? var6_19 <= 6.5 : false) break block49;
                                                var6_19 = distance;
                                                v19 = 9.0 <= var6_19 ? var6_19 <= 9.5 : false;
                                                if (!v19) break block50;
                                            }
                                            var6_20 = this.getMc().field_71439_g;
                                            Intrinsics.checkNotNullExpressionValue((Object)var6_20, (String)"mc.thePlayer");
                                            v20 = (Entity)var6_20;
                                            v21 = this.opponent();
                                            Intrinsics.checkNotNull((Object)v21);
                                            if (EntityUtils.INSTANCE.entityFacingAway(v20, (Entity)v21) || System.currentTimeMillis() - this.lastRod <= 500L) break block50;
                                            this.lastRod = System.currentTimeMillis();
                                            this.useRod();
                                            break block48;
                                        }
                                        var6_21 = this.getMc().field_71439_g;
                                        Intrinsics.checkNotNullExpressionValue((Object)var6_21, (String)"mc.thePlayer");
                                        v22 = (Entity)var6_21;
                                        v23 = this.opponent();
                                        Intrinsics.checkNotNull((Object)v23);
                                        if (!EntityUtils.INSTANCE.entityFacingAway(v22, (Entity)v23)) break block51;
                                        if (7.0f <= distance ? distance <= 30.0f : false) break block52;
                                    }
                                    v24 = 28.0 <= (var6_22 = (double)distance) ? var6_22 <= 33.0 : false;
                                    if (!v24) break block53;
                                    var6_21 = this.getMc().field_71439_g;
                                    Intrinsics.checkNotNullExpressionValue((Object)var6_21, (String)"mc.thePlayer");
                                    v25 = (Entity)var6_21;
                                    v26 = this.opponent();
                                    Intrinsics.checkNotNull((Object)v26);
                                    if (EntityUtils.INSTANCE.entityFacingAway(v25, (Entity)v26)) break block53;
                                }
                                if (distance > 10.0f && this.shotsFired < this.maxArrows && System.currentTimeMillis() - this.getLastPotion() > 5000L) {
                                    clear = true;
                                    this.useBow(distance, (Function0<Unit>)((Function0)new Function0<Unit>(this){
                                        final /* synthetic */ OP this$0;
                                        {
                                            this.this$0 = $receiver;
                                            super(0);
                                        }

                                        public final void invoke() {
                                            OP oP = this.this$0;
                                            int n = oP.getShotsFired();
                                            oP.setShotsFired(n + 1);
                                        }
                                    }));
                                } else {
                                    clear = false;
                                    var6_21 = this.getMc().field_71439_g;
                                    Intrinsics.checkNotNullExpressionValue((Object)var6_21, (String)"mc.thePlayer");
                                    if (WorldUtils.INSTANCE.leftOrRightToPoint((EntityPlayer)var6_21, new Vec3(0.0, 0.0, 0.0))) {
                                        movePriority.set(0, ((Number)movePriority.get(0)).intValue() + 4);
                                    } else {
                                        movePriority.set(1, ((Number)movePriority.get(1)).intValue() + 4);
                                    }
                                }
                                break block48;
                            }
                            v27 = this.opponent();
                            Intrinsics.checkNotNull((Object)v27);
                            if (!v27.func_98034_c((EntityPlayer)this.getMc().field_71439_g)) break block54;
                            clear = false;
                            var6_23 = this.getMc().field_71439_g;
                            Intrinsics.checkNotNullExpressionValue((Object)var6_23, (String)"mc.thePlayer");
                            if (WorldUtils.INSTANCE.leftOrRightToPoint((EntityPlayer)var6_23, new Vec3(0.0, 0.0, 0.0))) {
                                movePriority.set(0, ((Number)movePriority.get(0)).intValue() + 4);
                            } else {
                                movePriority.set(1, ((Number)movePriority.get(1)).intValue() + 4);
                            }
                            break block48;
                        }
                        var6_24 = this.getMc().field_71439_g;
                        Intrinsics.checkNotNullExpressionValue((Object)var6_24, (String)"mc.thePlayer");
                        v28 = (Entity)var6_24;
                        v29 = this.opponent();
                        Intrinsics.checkNotNull((Object)v29);
                        if (!EntityUtils.INSTANCE.entityFacingAway(v28, (Entity)v29)) break block55;
                        var6_24 = this.getMc().field_71439_g;
                        Intrinsics.checkNotNullExpressionValue((Object)var6_24, (String)"mc.thePlayer");
                        if (WorldUtils.INSTANCE.leftOrRightToPoint((EntityPlayer)var6_24, new Vec3(0.0, 0.0, 0.0))) {
                            movePriority.set(0, ((Number)movePriority.get(0)).intValue() + 4);
                        } else {
                            movePriority.set(1, ((Number)movePriority.get(1)).intValue() + 4);
                        }
                        break block48;
                    }
                    v30 = 15.0f <= distance ? distance <= 8.0f : false;
                    if (!v30) break block56;
                    randomStrafe = true;
                    break block48;
                }
                randomStrafe = false;
                if (this.opponent() == null) ** GOTO lbl-1000
                v31 = this.opponent();
                Intrinsics.checkNotNull((Object)v31);
                if (v31.func_70694_bm() == null) ** GOTO lbl-1000
                v32 = this.opponent();
                Intrinsics.checkNotNull((Object)v32);
                var6_24 = v32.func_70694_bm().func_77977_a();
                Intrinsics.checkNotNullExpressionValue((Object)var6_24, (String)"opponent()!!.heldItem.unlocalizedName");
                var7_27 = var6_24.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue((Object)var7_27, (String)"this as java.lang.String).toLowerCase(Locale.ROOT)");
                if (StringsKt.contains$default((CharSequence)var7_27, (CharSequence)"bow", (boolean)false, (int)2, null)) ** GOTO lbl-1000
                v33 = this.opponent();
                Intrinsics.checkNotNull((Object)v33);
                var6_24 = v33.func_70694_bm().func_77977_a();
                Intrinsics.checkNotNullExpressionValue((Object)var6_24, (String)"opponent()!!.heldItem.unlocalizedName");
                var7_27 = var6_24.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue((Object)var7_27, (String)"this as java.lang.String).toLowerCase(Locale.ROOT)");
                if (StringsKt.contains$default((CharSequence)var7_27, (CharSequence)"rod", (boolean)false, (int)2, null)) lbl-1000:
                // 2 sources

                {
                    randomStrafe = true;
                    if (distance < 15.0f) {
                        Movement.INSTANCE.stopJumping();
                    }
                } else if (distance < 8.0f) {
                    swap = Math.floor((double)this.getCombo() / (double)RandomUtils.INSTANCE.randomIntInRange(3, 6));
                    v34 = this.opponent();
                    Intrinsics.checkNotNull((Object)v34);
                    rotations = EntityUtils.getRotations$default(EntityUtils.INSTANCE, v34, (Entity)this.getMc().field_71439_g, false, false, 8, null);
                    if (rotations != null) {
                        if (rotations[0] < 0.0f) {
                            movePriority.set(1, ((Number)movePriority.get(1)).intValue() + 5);
                        } else {
                            movePriority.set(0, ((Number)movePriority.get(0)).intValue() + 5);
                        }
                    }
                }
            }
            var6_26 = this.getMc().field_71439_g;
            Intrinsics.checkNotNullExpressionValue((Object)var6_26, (String)"mc.thePlayer");
            if (Intrinsics.areEqual((Object)WorldUtils.INSTANCE.blockInPath((EntityPlayer)var6_26, RandomUtils.INSTANCE.randomIntInRange(3, 7), 1.0f), (Object)Blocks.field_150480_ab)) {
                Movement.INSTANCE.singleJump(RandomUtils.INSTANCE.randomIntInRange(200, 400));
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

    @Override
    public void useSplashPotion(int damage, boolean run, boolean facingAway) {
        Potion.DefaultImpls.useSplashPotion(this, damage, run, facingAway);
    }

    @Override
    public void usePotion(int damage, boolean run, boolean facingAway) {
        Potion.DefaultImpls.usePotion(this, damage, run, facingAway);
    }

    @Override
    public void useGap(float distance, boolean run, boolean facingAway) {
        Gap.DefaultImpls.useGap(this, distance, run, facingAway);
    }
}

