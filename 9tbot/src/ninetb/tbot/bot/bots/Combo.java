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
 *  net.minecraft.client.entity.EntityPlayerSP
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.potion.Potion
 *  net.minecraft.potion.PotionEffect
 *  net.minecraft.util.Vec3
 *  org.jetbrains.annotations.NotNull
 */
package ninetb.tbot.bot.bots;

import ninetb.tbot.NineTBot;
import ninetb.tbot.bot.BotBase;
import ninetb.tbot.bot.features.Gap;
import ninetb.tbot.bot.features.MovePriority;
import ninetb.tbot.bot.features.Potion;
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
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001#B\u0005\u00a2\u0006\u0002\u0010\u0005J\b\u0010\u001a\u001a\u00020\u001bH\u0014J\b\u0010\u001c\u001a\u00020\u001bH\u0014J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u001bH\u0014J\b\u0010 \u001a\u00020\u001bH\u0014J\b\u0010!\u001a\u00020\u001bH\u0014J\b\u0010\"\u001a\u00020\u001bH\u0014R*\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b`\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u000eX\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u00020\u000eX\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\u000e\u0010\u0017\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006$"}, d2={"Lninetb/tbot/bot/bots/Combo;", "Lninetb/tbot/bot/BotBase;", "Lninetb/tbot/bot/features/MovePriority;", "Lninetb/tbot/bot/features/Gap;", "Lninetb/tbot/bot/features/Potion;", "()V", "armor", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "dontStartLeftAC", "", "gaps", "lastGap", "", "getLastGap", "()J", "setLastGap", "(J)V", "lastPearl", "lastPotion", "getLastPotion", "setLastPotion", "pearls", "strengthPots", "tapping", "beforeLeave", "", "beforeStart", "getName", "", "onGameEnd", "onGameStart", "onJoinGame", "onTick", "ArmorEnum", "9tbot"})
public final class Combo
extends BotBase
implements MovePriority,
Gap,
Potion {
    private boolean tapping;
    private int strengthPots;
    private long lastPotion;
    private int gaps;
    private long lastGap;
    private int pearls;
    private long lastPearl;
    private boolean dontStartLeftAC;
    @NotNull
    private HashMap<Integer, Integer> armor;

    public Combo() {
        super("/play duels_combo_duel", 0, 2, null);
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"wins", (Object)"player.stats.Duels.combo_duel_wins"), TuplesKt.to((Object)"losses", (Object)"player.stats.Duels.combo_duel_losses"), TuplesKt.to((Object)"ws", (Object)"player.stats.Duels.current_combo_winstreak")};
        this.setStatKeys(MapsKt.mapOf((Pair[])pairArray));
        this.strengthPots = 2;
        this.gaps = 32;
        this.pearls = 5;
        pairArray = new Pair[]{TuplesKt.to((Object)0, (Object)1), TuplesKt.to((Object)1, (Object)1), TuplesKt.to((Object)2, (Object)1), TuplesKt.to((Object)3, (Object)1)};
        this.armor = MapsKt.hashMapOf((Pair[])pairArray);
    }

    @Override
    @NotNull
    public String getName() {
        return "Combo";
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
    }

    @Override
    protected void onGameEnd() {
        int timeout = RandomUtils.INSTANCE.randomIntInRange(100, 300);
        TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(this){
            final /* synthetic */ Combo this$0;
            {
                this.this$0 = $receiver;
                super(0);
            }

            public final void invoke() {
                Movement.INSTANCE.clearAll();
                Mouse.INSTANCE.stopLeftAC();
                Combat.INSTANCE.stopRandomStrafe();
                Combo.access$setTapping$p(this.this$0, false);
                Combo.access$setStrengthPots$p(this.this$0, 2);
                this.this$0.setLastPotion(0L);
                Combo.access$setGaps$p(this.this$0, 32);
                this.this$0.setLastGap(0L);
                Combo.access$setPearls$p(this.this$0, 5);
                Combo.access$setLastPearl$p(this.this$0, 0L);
                Pair[] pairArray = new Pair[]{TuplesKt.to((Object)0, (Object)1), TuplesKt.to((Object)1, (Object)1), TuplesKt.to((Object)2, (Object)1), TuplesKt.to((Object)3, (Object)1)};
                Combo.access$setArmor$p(this.this$0, MapsKt.hashMapOf((Pair[])pairArray));
            }
        }), timeout);
        TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>((Object)LobbyMovement.INSTANCE){

            public final void invoke() {
                ((LobbyMovement)this.receiver).postGame();
            }
        }), timeout + 50);
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    protected void onTick() {
        int effect22;
        Object object;
        String string;
        String string2;
        boolean hasSpeed;
        float distance;
        block33: {
            block32: {
                int effect22;
                if (this.opponent() == null) return;
                if (this.getMc().field_71441_e == null) return;
                if (this.getMc().field_71439_g == null) return;
                distance = EntityUtils.INSTANCE.getDistanceNoY((EntityPlayer)this.getMc().field_71439_g, (Entity)this.opponent());
                if (!this.getMc().field_71439_g.func_70051_ag()) {
                    Movement.INSTANCE.startSprinting();
                }
                hasSpeed = false;
                for (PotionEffect effect22 : this.getMc().field_71439_g.func_70651_bq()) {
                    string2 = effect22.func_76453_d();
                    Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"effect.effectName");
                    string = string2.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue((Object)string, (String)"this as java.lang.String).toLowerCase(Locale.ROOT)");
                    if (!StringsKt.contains$default((CharSequence)string, (CharSequence)"speed", (boolean)false, (int)2, null)) continue;
                    hasSpeed = true;
                }
                Config config = NineTBot.Companion.getConfig();
                int n = config == null ? 10 : (effect22 = config.getMaxDistanceAttack());
                if (!(distance < (float)n)) break block32;
                if (this.getMc().field_71439_g.func_70694_bm() != null) {
                    object = this.getMc().field_71439_g.func_70694_bm().func_77977_a();
                    Intrinsics.checkNotNullExpressionValue((Object)object, (String)"mc.thePlayer.heldItem.unlocalizedName");
                    String effect22 = ((String)object).toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue((Object)effect22, (String)"this as java.lang.String).toLowerCase(Locale.ROOT)");
                    if (StringsKt.contains$default((CharSequence)effect22, (CharSequence)"sword", (boolean)false, (int)2, null) && !this.dontStartLeftAC) {
                        Mouse.INSTANCE.startLeftAC();
                    }
                }
                break block33;
            }
            Mouse.INSTANCE.stopLeftAC();
        }
        Config config = NineTBot.Companion.getConfig();
        int n = config == null ? 150 : (effect22 = config.getMaxDistanceLook());
        if (distance < (float)n) {
            Mouse.INSTANCE.startTracking();
        } else {
            Mouse.INSTANCE.stopTracking();
        }
        if (distance < 8.0f) {
            object = this.getMc().field_71439_g;
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"mc.thePlayer");
            Entity entity = (Entity)object;
            EntityPlayer entityPlayer = this.opponent();
            Intrinsics.checkNotNull((Object)entityPlayer);
            if (!EntityUtils.INSTANCE.entityFacingAway(entity, (Entity)entityPlayer)) {
                Movement.INSTANCE.stopJumping();
            } else if (!hasSpeed) {
                Movement.INSTANCE.startJumping();
            }
        }
        if (this.getCombo() >= 3 && (double)distance >= 3.2 && this.getMc().field_71439_g.field_70122_E) {
            Movement.INSTANCE.singleJump(RandomUtils.INSTANCE.randomIntInRange(100, 150));
        }
        if ((double)distance < 1.5 || (double)distance < 2.4 && this.getCombo() >= 1) {
            Movement.INSTANCE.stopForward();
        } else if (!this.tapping) {
            Movement.INSTANCE.startForward();
        }
        object = this.getMc().field_71439_g;
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"mc.thePlayer");
        if (!Intrinsics.areEqual((Object)WorldUtils.INSTANCE.blockInFront((EntityPlayer)object, 3.0f, 1.5f), (Object)Blocks.field_150350_a)) {
            Mouse.INSTANCE.setRunningAway(false);
        }
        if (!this.getMc().field_71439_g.func_70644_a(net.minecraft.potion.Potion.field_76420_g) && System.currentTimeMillis() - this.getLastPotion() > 5000L) {
            this.setLastPotion(System.currentTimeMillis());
            if (this.strengthPots > 0) {
                int n2 = this.strengthPots;
                this.strengthPots = n2 + -1;
                boolean bl = distance < 3.0f;
                EntityPlayer entityPlayer = this.opponent();
                Intrinsics.checkNotNull((Object)entityPlayer);
                Entity entity = (Entity)entityPlayer;
                object = this.getMc().field_71439_g;
                Intrinsics.checkNotNullExpressionValue((Object)object, (String)"mc.thePlayer");
                this.usePotion(8, bl, EntityUtils.INSTANCE.entityFacingAway(entity, (Entity)object));
            }
        }
        int n3 = 0;
        while (n3 < 4) {
            int i2;
            if (this.getMc().field_71439_g.field_71071_by.func_70440_f(i2 = n3++) != null) continue;
            Mouse.INSTANCE.stopLeftAC();
            this.dontStartLeftAC = true;
            Intrinsics.checkNotNull((Object)this.armor.get(i2));
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"armor[i]!!");
            if (((Number)((Object)string2)).intValue() <= 0) continue;
            TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(i2, this){
                final /* synthetic */ int $i;
                final /* synthetic */ Combo this$0;
                {
                    this.$i = $i;
                    this.this$0 = $receiver;
                    super(0);
                }

                public final void invoke() {
                    String string = ArmorEnum.values()[this.$i].name().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue((Object)string, (String)"this as java.lang.String).toLowerCase(Locale.ROOT)");
                    boolean a = Inventory.INSTANCE.setInvItem(string);
                    if (a) {
                        Map map = Combo.access$getArmor$p(this.this$0);
                        Integer n = this.$i;
                        V v = Combo.access$getArmor$p(this.this$0).get(this.$i);
                        Intrinsics.checkNotNull(v);
                        map.put(n, ((Number)v).intValue() - 1);
                        TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(this.this$0){
                            final /* synthetic */ Combo this$0;
                            {
                                this.this$0 = $receiver;
                                super(0);
                            }

                            public final void invoke() {
                                int r = RandomUtils.INSTANCE.randomIntInRange(100, 150);
                                Mouse.INSTANCE.rClick(r);
                                TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(this.this$0){
                                    final /* synthetic */ Combo this$0;
                                    {
                                        this.this$0 = $receiver;
                                        super(0);
                                    }

                                    public final void invoke() {
                                        Inventory.INSTANCE.setInvItem("sword");
                                        TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(this.this$0){
                                            final /* synthetic */ Combo this$0;
                                            {
                                                this.this$0 = $receiver;
                                                super(0);
                                            }

                                            public final void invoke() {
                                                Combo.access$setDontStartLeftAC$p(this.this$0, false);
                                            }
                                        }), RandomUtils.INSTANCE.randomIntInRange(200, 300));
                                    }
                                }), r + RandomUtils.INSTANCE.randomIntInRange(100, 150));
                            }
                        }), RandomUtils.INSTANCE.randomIntInRange(200, 400));
                    } else {
                        Combo.access$setDontStartLeftAC$p(this.this$0, false);
                    }
                }
            }), RandomUtils.INSTANCE.randomIntInRange(250, 500));
        }
        if ((this.getMc().field_71439_g.func_110143_aJ() < 10.0f || !this.getMc().field_71439_g.func_70644_a(net.minecraft.potion.Potion.field_76444_x)) && this.gaps > 0 && System.currentTimeMillis() - this.getLastGap() > 3500L && System.currentTimeMillis() - this.getLastPotion() > 3500L) {
            boolean bl = distance < 2.0f;
            EntityPlayerSP entityPlayerSP = this.getMc().field_71439_g;
            Intrinsics.checkNotNullExpressionValue((Object)entityPlayerSP, (String)"mc.thePlayer");
            Entity entity = (Entity)entityPlayerSP;
            EntityPlayer entityPlayer = this.opponent();
            Intrinsics.checkNotNull((Object)entityPlayer);
            this.useGap(distance, bl, EntityUtils.INSTANCE.entityFacingAway(entity, (Entity)entityPlayer));
            n3 = this.gaps;
            this.gaps = n3 + -1;
        }
        Object[] i2 = new Integer[]{0, 0};
        ArrayList movePriority = CollectionsKt.arrayListOf((Object[])i2);
        boolean clear = false;
        boolean randomStrafe = false;
        if (distance > 18.0f) {
            EntityPlayer entityPlayer = this.opponent();
            Intrinsics.checkNotNull((Object)entityPlayer);
            Entity entity = (Entity)entityPlayer;
            string = this.getMc().field_71439_g;
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"mc.thePlayer");
            if (EntityUtils.INSTANCE.entityFacingAway(entity, (Entity)string) && !Mouse.INSTANCE.isRunningAway() && System.currentTimeMillis() - this.lastPearl > 5000L && this.pearls > 0) {
                this.lastPearl = System.currentTimeMillis();
                Mouse.INSTANCE.stopLeftAC();
                this.dontStartLeftAC = true;
                TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(this){
                    final /* synthetic */ Combo this$0;
                    {
                        this.this$0 = $receiver;
                        super(0);
                    }

                    public final void invoke() {
                        if (Inventory.INSTANCE.setInvItem("pearl")) {
                            Combo combo = this.this$0;
                            int n = Combo.access$getPearls$p(combo);
                            Combo.access$setPearls$p(combo, n + -1);
                            Mouse.INSTANCE.setUsingProjectile(true);
                            TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(this.this$0){
                                final /* synthetic */ Combo this$0;
                                {
                                    this.this$0 = $receiver;
                                    super(0);
                                }

                                public final void invoke() {
                                    Mouse.INSTANCE.rClick(RandomUtils.INSTANCE.randomIntInRange(100, 150));
                                    TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(this.this$0){
                                        final /* synthetic */ Combo this$0;
                                        {
                                            this.this$0 = $receiver;
                                            super(0);
                                        }

                                        public final void invoke() {
                                            Mouse.INSTANCE.setUsingProjectile(false);
                                            Inventory.INSTANCE.setInvItem("sword");
                                            TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(this.this$0){
                                                final /* synthetic */ Combo this$0;
                                                {
                                                    this.this$0 = $receiver;
                                                    super(0);
                                                }

                                                public final void invoke() {
                                                    Combo.access$setDontStartLeftAC$p(this.this$0, false);
                                                }
                                            }), RandomUtils.INSTANCE.randomIntInRange(200, 300));
                                        }
                                    }), RandomUtils.INSTANCE.randomIntInRange(250, 300));
                                }
                            }), RandomUtils.INSTANCE.randomIntInRange(300, 600));
                        } else {
                            Combo.access$setDontStartLeftAC$p(this.this$0, false);
                        }
                    }
                }), RandomUtils.INSTANCE.randomIntInRange(250, 500));
                return;
            }
        }
        if (distance < 8.0f) {
            EntityPlayer entityPlayer = this.opponent();
            Intrinsics.checkNotNull((Object)entityPlayer);
            if (entityPlayer.func_98034_c((EntityPlayer)this.getMc().field_71439_g)) {
                clear = false;
                string = this.getMc().field_71439_g;
                Intrinsics.checkNotNullExpressionValue((Object)string, (String)"mc.thePlayer");
                if (WorldUtils.INSTANCE.leftOrRightToPoint((EntityPlayer)string, new Vec3(0.0, 0.0, 0.0))) {
                    movePriority.set(0, ((Number)movePriority.get(0)).intValue() + 4);
                } else {
                    movePriority.set(1, ((Number)movePriority.get(1)).intValue() + 4);
                }
            } else if (distance < 4.0f && this.getCombo() > 2) {
                randomStrafe = false;
                EntityPlayer entityPlayer2 = this.opponent();
                Intrinsics.checkNotNull((Object)entityPlayer2);
                float[] rotations = EntityUtils.getRotations$default(EntityUtils.INSTANCE, entityPlayer2, (Entity)this.getMc().field_71439_g, false, false, 8, null);
                if (rotations != null) {
                    if (rotations[0] < 0.0f) {
                        movePriority.set(1, ((Number)movePriority.get(1)).intValue() + 5);
                    } else {
                        movePriority.set(0, ((Number)movePriority.get(0)).intValue() + 5);
                    }
                }
            } else {
                randomStrafe = true;
            }
        }
        this.handle(clear, randomStrafe, movePriority);
    }

    @Override
    public void handle(boolean clear, boolean randomStrafe, @NotNull ArrayList<Integer> movePriority) {
        MovePriority.DefaultImpls.handle(this, clear, randomStrafe, movePriority);
    }

    @Override
    public void useGap(float distance, boolean run, boolean facingAway) {
        Gap.DefaultImpls.useGap(this, distance, run, facingAway);
    }

    @Override
    public void useSplashPotion(int damage, boolean run, boolean facingAway) {
        Potion.DefaultImpls.useSplashPotion(this, damage, run, facingAway);
    }

    @Override
    public void usePotion(int damage, boolean run, boolean facingAway) {
        Potion.DefaultImpls.usePotion(this, damage, run, facingAway);
    }

    public static final /* synthetic */ void access$setTapping$p(Combo $this, boolean bl) {
        $this.tapping = bl;
    }

    public static final /* synthetic */ void access$setStrengthPots$p(Combo $this, int n) {
        $this.strengthPots = n;
    }

    public static final /* synthetic */ void access$setGaps$p(Combo $this, int n) {
        $this.gaps = n;
    }

    public static final /* synthetic */ void access$setPearls$p(Combo $this, int n) {
        $this.pearls = n;
    }

    public static final /* synthetic */ void access$setLastPearl$p(Combo $this, long l) {
        $this.lastPearl = l;
    }

    public static final /* synthetic */ void access$setArmor$p(Combo $this, HashMap hashMap) {
        $this.armor = hashMap;
    }

    public static final /* synthetic */ HashMap access$getArmor$p(Combo $this) {
        return $this.armor;
    }

    public static final /* synthetic */ void access$setDontStartLeftAC$p(Combo $this, boolean bl) {
        $this.dontStartLeftAC = bl;
    }

    public static final /* synthetic */ int access$getPearls$p(Combo $this) {
        return $this.pearls;
    }

    @Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2={"Lninetb/tbot/bot/bots/Combo$ArmorEnum;", "", "(Ljava/lang/String;I)V", "BOOTS", "LEGGINGS", "CHESTPLATE", "HELMET", "9tbot"})
    public static final class ArmorEnum
    extends Enum<ArmorEnum> {
        public static final /* enum */ ArmorEnum BOOTS = new ArmorEnum();
        public static final /* enum */ ArmorEnum LEGGINGS = new ArmorEnum();
        public static final /* enum */ ArmorEnum CHESTPLATE = new ArmorEnum();
        public static final /* enum */ ArmorEnum HELMET = new ArmorEnum();
        private static final /* synthetic */ ArmorEnum[] $VALUES;

        public static ArmorEnum[] values() {
            return (ArmorEnum[])$VALUES.clone();
        }

        public static ArmorEnum valueOf(String value) {
            return Enum.valueOf(ArmorEnum.class, value);
        }

        static {
            $VALUES = armorEnumArray = new ArmorEnum[]{ArmorEnum.BOOTS, ArmorEnum.LEGGINGS, ArmorEnum.CHESTPLATE, ArmorEnum.HELMET};
        }
    }
}

