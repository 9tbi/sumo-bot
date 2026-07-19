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

import ninetb.tbot.bot.features.Gap;
import ninetb.tbot.bot.player.Inventory;
import ninetb.tbot.bot.player.Mouse;
import ninetb.tbot.bot.player.Movement;
import ninetb.tbot.utils.ChatUtils;
import ninetb.tbot.utils.RandomUtils;
import ninetb.tbot.utils.TimeUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016R\u0018\u0010\u0002\u001a\u00020\u0003X\u00a6\u000e\u00a2\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007\u00a8\u0006\u000f"}, d2={"Lninetb/tbot/bot/features/Gap;", "", "lastGap", "", "getLastGap", "()J", "setLastGap", "(J)V", "useGap", "", "distance", "", "run", "", "facingAway", "9tbot"})
public interface Gap {
    public long getLastGap();

    public void setLastGap(long var1);

    public void useGap(float var1, boolean var2, boolean var3);

    @Metadata(mv={1, 6, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        public static void useGap(@NotNull Gap this_, float distance, boolean run, boolean facingAway) {
            int time;
            Intrinsics.checkNotNullParameter((Object)this_, (String)"this");
            this_.setLastGap(System.currentTimeMillis());
            float f = distance;
            int n = (0.0f <= f ? f <= 7.0f : false) ? RandomUtils.INSTANCE.randomIntInRange(2200, 2600) : (time = (7.0f <= f ? f <= 15.0f : false) ? RandomUtils.INSTANCE.randomIntInRange(1700, 2200) : RandomUtils.INSTANCE.randomIntInRange(1400, 1700));
            if (run && !facingAway) {
                Mouse.INSTANCE.setUsingProjectile(false);
                Mouse.INSTANCE.setRunningAway(true);
                Movement.INSTANCE.startJumping();
                TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)useGap.1.INSTANCE), time);
            } else {
                DefaultImpls.useGap$gap();
            }
        }

        private static void useGap$gap() {
            Mouse.INSTANCE.stopLeftAC();
            if (Inventory.INSTANCE.setInvItem("gold")) {
                ChatUtils.INSTANCE.info("Using Golden Apple");
                int r = RandomUtils.INSTANCE.randomIntInRange(2100, 2200);
                Mouse.INSTANCE.rClick(r);
                TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)useGap.gap.1.INSTANCE), r + RandomUtils.INSTANCE.randomIntInRange(200, 300));
            }
        }

        public static final /* synthetic */ void access$useGap$gap() {
            DefaultImpls.useGap$gap();
        }
    }
}

