/*
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package ninetb.tbot.utils;

import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u0004\u0018\u00010\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t\u00a8\u0006\f"}, d2={"Lninetb/tbot/utils/TimeUtils;", "", "()V", "setInterval", "Ljava/util/Timer;", "function", "Lkotlin/Function0;", "", "delay", "", "interval", "setTimeout", "9tbot"})
public final class TimeUtils {
    @NotNull
    public static final TimeUtils INSTANCE = new TimeUtils();

    private TimeUtils() {
    }

    @Nullable
    public final Timer setTimeout(@NotNull Function0<Unit> function, int delay) {
        Intrinsics.checkNotNullParameter(function, (String)"function");
        try {
            Timer timer = new Timer();
            timer.schedule(new TimerTask(function){
                final /* synthetic */ Function0<Unit> $function;
                {
                    this.$function = $function;
                }

                public void run() {
                    this.$function.invoke();
                }
            }, delay);
            return timer;
        }
        catch (Exception e) {
            System.out.println((Object)("Error scheduling timer with " + delay + "ms: " + e.getMessage()));
            return null;
        }
    }

    @Nullable
    public final Timer setInterval(@NotNull Function0<Unit> function, int delay, int interval) {
        Intrinsics.checkNotNullParameter(function, (String)"function");
        try {
            Timer timer = new Timer();
            timer.schedule(new TimerTask(function){
                final /* synthetic */ Function0<Unit> $function;
                {
                    this.$function = $function;
                }

                public void run() {
                    this.$function.invoke();
                }
            }, delay, (long)interval);
            return timer;
        }
        catch (Exception e) {
            System.out.println((Object)("Error scheduling timer with " + delay + "ms delay and " + interval + "m interval: " + e.getMessage()));
            return null;
        }
    }
}

