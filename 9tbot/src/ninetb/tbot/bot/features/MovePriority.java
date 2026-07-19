/*
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package ninetb.tbot.bot.features;

import ninetb.tbot.bot.player.Combat;
import ninetb.tbot.bot.player.Movement;
import ninetb.tbot.utils.RandomUtils;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nH\u0016\u00a8\u0006\u000b"}, d2={"Lninetb/tbot/bot/features/MovePriority;", "", "handle", "", "clear", "", "randomStrafe", "movePriority", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "9tbot"})
public interface MovePriority {
    public void handle(boolean var1, boolean var2, @NotNull ArrayList<Integer> var3);

    @Metadata(mv={1, 6, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        public static void handle(@NotNull MovePriority this_, boolean clear, boolean randomStrafe, @NotNull ArrayList<Integer> movePriority) {
            Intrinsics.checkNotNullParameter((Object)this_, (String)"this");
            Intrinsics.checkNotNullParameter(movePriority, (String)"movePriority");
            if (clear) {
                Combat.INSTANCE.stopRandomStrafe();
                Movement.INSTANCE.clearLeftRight();
            } else if (randomStrafe) {
                Combat.INSTANCE.startRandomStrafe(1000, 2000);
            } else {
                Combat.INSTANCE.stopRandomStrafe();
                Integer n = movePriority.get(0);
                Intrinsics.checkNotNullExpressionValue((Object)n, (String)"movePriority[0]");
                int n2 = ((Number)n).intValue();
                n = movePriority.get(1);
                Intrinsics.checkNotNullExpressionValue((Object)n, (String)"movePriority[1]");
                if (n2 > ((Number)n).intValue()) {
                    Movement.INSTANCE.stopRight();
                    Movement.INSTANCE.startLeft();
                } else {
                    n = movePriority.get(1);
                    Intrinsics.checkNotNullExpressionValue((Object)n, (String)"movePriority[1]");
                    int n3 = ((Number)n).intValue();
                    n = movePriority.get(0);
                    Intrinsics.checkNotNullExpressionValue((Object)n, (String)"movePriority[0]");
                    if (n3 > ((Number)n).intValue()) {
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
    }
}

