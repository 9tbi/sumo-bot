/*
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package ninetb.tbot.bot.features;

import ninetb.tbot.bot.features.Potion;
import ninetb.tbot.bot.player.Inventory;
import ninetb.tbot.bot.player.Mouse;
import ninetb.tbot.utils.ChatUtils;
import ninetb.tbot.utils.RandomUtils;
import ninetb.tbot.utils.TimeUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J \u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016R\u0018\u0010\u0002\u001a\u00020\u0003X\u00a6\u000e\u00a2\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0010"}, d2={"Lninetb/tbot/bot/features/Potion;", "", "lastPotion", "", "getLastPotion", "()J", "setLastPotion", "(J)V", "usePotion", "", "damage", "", "run", "", "facingAway", "useSplashPotion", "9tbot"})
public interface Potion {
    public long getLastPotion();

    public void setLastPotion(long var1);

    public void useSplashPotion(int var1, boolean var2, boolean var3);

    public void usePotion(int var1, boolean var2, boolean var3);

    /*
     * Illegal identifiers - consider using --renameillegalidents true
     */
    @Metadata(mv={1, 6, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        public static void useSplashPotion(@NotNull Potion this_, int damage, boolean run, boolean facingAway) {
            Intrinsics.checkNotNullParameter((Object)this_, (String)"this");
            this_.setLastPotion(System.currentTimeMillis());
            if (run && !facingAway) {
                Mouse.INSTANCE.setUsingProjectile(false);
                Mouse.INSTANCE.setRunningAway(true);
                TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(damage){
                    final /* synthetic */ int $damage;
                    {
                        this.$damage = $damage;
                        super(0);
                    }

                    public final void invoke() {
                        DefaultImpls.access$useSplashPotion$pot(this.$damage);
                    }
                }), RandomUtils.INSTANCE.randomIntInRange(300, 500));
            } else {
                DefaultImpls.useSplashPotion$pot(damage);
            }
        }

        public static void usePotion(@NotNull Potion this_, int damage, boolean run, boolean facingAway) {
            Intrinsics.checkNotNullParameter((Object)this_, (String)"this");
            if (run && !facingAway) {
                Mouse.INSTANCE.setUsingProjectile(false);
                Mouse.INSTANCE.setRunningAway(true);
                TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(damage){
                    final /* synthetic */ int $damage;
                    {
                        this.$damage = $damage;
                        super(0);
                    }

                    public final void invoke() {
                        DefaultImpls.access$usePotion$pot-0(this.$damage);
                    }
                }), RandomUtils.INSTANCE.randomIntInRange(300, 500));
            } else {
                DefaultImpls.usePotion$pot-0(damage);
            }
        }

        private static void useSplashPotion$pot(int dmg) {
            Mouse.INSTANCE.stopLeftAC();
            if (Inventory.INSTANCE.setInvItemByDamage(dmg)) {
                switch (dmg) {
                    case 16386: {
                        ChatUtils.INSTANCE.info("Splashing Speed");
                        break;
                    }
                    case 16385: {
                        ChatUtils.INSTANCE.info("Splashing Regen");
                    }
                }
                TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)useSplashPotion.pot.1.INSTANCE), RandomUtils.INSTANCE.randomIntInRange(50, 100));
            }
        }

        private static void usePotion$pot-0(int dmg) {
            Mouse.INSTANCE.stopLeftAC();
            if (Inventory.INSTANCE.setInvItemByDamage(dmg)) {
                if (dmg == 8) {
                    ChatUtils.INSTANCE.info("Using Strength");
                }
                TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)usePotion.pot.1.INSTANCE), RandomUtils.INSTANCE.randomIntInRange(200, 400));
            } else {
                ChatUtils.INSTANCE.error("No potions left!");
            }
        }

        public static final /* synthetic */ void access$useSplashPotion$pot(int dmg) {
            DefaultImpls.useSplashPotion$pot(dmg);
        }

        public static final /* synthetic */ void access$usePotion$pot-0(int dmg) {
            DefaultImpls.usePotion$pot-0(dmg);
        }
    }
}

