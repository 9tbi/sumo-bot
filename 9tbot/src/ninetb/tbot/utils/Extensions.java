/*
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  net.minecraft.entity.Entity
 *  net.minecraft.util.Vec3
 *  org.jetbrains.annotations.NotNull
 */
package ninetb.tbot.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.entity.Entity;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0005J\u0012\u0010\u0006\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b\u00a8\u0006\t"}, d2={"Lninetb/tbot/utils/Extensions;", "", "()V", "getVelocity", "Lnet/minecraft/util/Vec3;", "Lnet/minecraft/entity/Entity;", "scale", "x", "", "9tbot"})
public final class Extensions {
    @NotNull
    public static final Extensions INSTANCE = new Extensions();

    private Extensions() {
    }

    @NotNull
    public final Vec3 scale(@NotNull Vec3 $this$scale, double x) {
        Intrinsics.checkNotNullParameter((Object)$this$scale, (String)"<this>");
        return new Vec3($this$scale.field_72450_a * x, $this$scale.field_72448_b * x, $this$scale.field_72449_c * x);
    }

    @NotNull
    public final Vec3 getVelocity(@NotNull Entity $this$getVelocity) {
        Intrinsics.checkNotNullParameter((Object)$this$getVelocity, (String)"<this>");
        return new Vec3($this$getVelocity.field_70165_t - $this$getVelocity.field_70169_q, $this$getVelocity.field_70163_u - $this$getVelocity.field_70167_r, $this$getVelocity.field_70161_v - $this$getVelocity.field_70166_s);
    }
}

