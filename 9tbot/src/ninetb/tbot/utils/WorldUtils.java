/*
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  net.minecraft.block.Block
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.init.Blocks
 *  net.minecraft.util.BlockPos
 *  net.minecraft.util.Vec3
 *  org.jetbrains.annotations.NotNull
 */
package ninetb.tbot.utils;

import ninetb.tbot.NineTBot;
import ninetb.tbot.utils.EntityUtils;
import ninetb.tbot.utils.Extensions;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J&\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\nJ\u0016\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nJ(\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J \u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u0017\u001a\u00020\nJ \u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u0017\u001a\u00020\nJ\u000e\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0016\u0010 \u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\f\u00a8\u0006\""}, d2={"Lninetb/tbot/utils/WorldUtils;", "", "()V", "airCheck", "", "player", "Lnet/minecraft/entity/player/EntityPlayer;", "pos", "Lnet/minecraft/util/BlockPos;", "distance", "", "lookVec", "Lnet/minecraft/util/Vec3;", "airCheckAngle", "angleMin", "angleMax", "airInBack", "airInFront", "airOnLeft", "airOnRight", "barrierCheck", "blockInFront", "Lnet/minecraft/block/Block;", "yMod", "blockInPath", "ticks", "", "distanceToLeftBarrier", "distanceToLeftEdge", "distanceToRightBarrier", "distanceToRightEdge", "entityOffEdge", "leftOrRightToPoint", "point", "9tbot"})
public final class WorldUtils {
    @NotNull
    public static final WorldUtils INSTANCE = new WorldUtils();

    private WorldUtils() {
    }

    @NotNull
    public final Block blockInFront(@NotNull EntityPlayer player, float distance, float yMod) {
        Intrinsics.checkNotNullParameter((Object)player, (String)"player");
        Vec3 vec = new Vec3(player.func_70040_Z().field_72450_a * (double)distance, 0.0, player.func_70040_Z().field_72449_c * (double)distance);
        Block block = NineTBot.Companion.getMc().field_71441_e.func_180495_p(player.func_180425_c().func_177963_a(vec.field_72450_a, -0.2 + (double)yMod, vec.field_72449_c)).func_177230_c();
        Intrinsics.checkNotNullExpressionValue((Object)block, (String)"NineTBot.mc.theWorld.get\u2026 yMod, vec.zCoord)).block");
        return block;
    }

    public static /* synthetic */ Block blockInFront$default(WorldUtils worldUtils, EntityPlayer entityPlayer, float f, float f2, int n, Object object) {
        if ((n & 4) != 0) {
            f2 = 0.0f;
        }
        return worldUtils.blockInFront(entityPlayer, f, f2);
    }

    @NotNull
    public final Block blockInPath(@NotNull EntityPlayer player, int ticks, float yMod) {
        Intrinsics.checkNotNullParameter((Object)player, (String)"player");
        Vec3 velo = Extensions.INSTANCE.getVelocity((Entity)player);
        Vec3 vec = new Vec3(velo.field_72450_a * (double)ticks, 0.0, velo.field_72449_c * (double)ticks);
        Block block = NineTBot.Companion.getMc().field_71441_e.func_180495_p(player.func_180425_c().func_177963_a(vec.field_72450_a, -0.2 + (double)yMod, vec.field_72449_c)).func_177230_c();
        Intrinsics.checkNotNullExpressionValue((Object)block, (String)"NineTBot.mc.theWorld.get\u2026 yMod, vec.zCoord)).block");
        return block;
    }

    public static /* synthetic */ Block blockInPath$default(WorldUtils worldUtils, EntityPlayer entityPlayer, int n, float f, int n2, Object object) {
        if ((n2 & 4) != 0) {
            f = 0.0f;
        }
        return worldUtils.blockInPath(entityPlayer, n, f);
    }

    public final boolean airInFront(@NotNull EntityPlayer player, float distance) {
        Intrinsics.checkNotNullParameter((Object)player, (String)"player");
        BlockPos blockPos = player.func_180425_c();
        Intrinsics.checkNotNullExpressionValue((Object)blockPos, (String)"player.position");
        return this.airCheck(player, blockPos, distance, EntityUtils.INSTANCE.get2dLookVec((Entity)player));
    }

    public final boolean airInBack(@NotNull EntityPlayer player, float distance) {
        Intrinsics.checkNotNullParameter((Object)player, (String)"player");
        BlockPos blockPos = player.func_180425_c();
        Intrinsics.checkNotNullExpressionValue((Object)blockPos, (String)"player.position");
        BlockPos blockPos2 = blockPos;
        blockPos = EntityUtils.INSTANCE.get2dLookVec((Entity)player).func_178785_b(180.0f);
        Intrinsics.checkNotNullExpressionValue((Object)blockPos, (String)"EntityUtils.get2dLookVec(player).rotateYaw(180f)");
        return this.airCheck(player, blockPos2, distance, (Vec3)blockPos);
    }

    public final boolean airOnLeft(@NotNull EntityPlayer player, float distance) {
        Intrinsics.checkNotNullParameter((Object)player, (String)"player");
        BlockPos blockPos = player.func_180425_c();
        Intrinsics.checkNotNullExpressionValue((Object)blockPos, (String)"player.position");
        BlockPos blockPos2 = blockPos;
        blockPos = EntityUtils.INSTANCE.get2dLookVec((Entity)player).func_178785_b(90.0f);
        Intrinsics.checkNotNullExpressionValue((Object)blockPos, (String)"EntityUtils.get2dLookVec(player).rotateYaw(90f)");
        return this.airCheck(player, blockPos2, distance, (Vec3)blockPos);
    }

    public final boolean airOnRight(@NotNull EntityPlayer player, float distance) {
        Intrinsics.checkNotNullParameter((Object)player, (String)"player");
        BlockPos blockPos = player.func_180425_c();
        Intrinsics.checkNotNullExpressionValue((Object)blockPos, (String)"player.position");
        BlockPos blockPos2 = blockPos;
        blockPos = EntityUtils.INSTANCE.get2dLookVec((Entity)player).func_178785_b(-90.0f);
        Intrinsics.checkNotNullExpressionValue((Object)blockPos, (String)"EntityUtils.get2dLookVec(player).rotateYaw(-90f)");
        return this.airCheck(player, blockPos2, distance, (Vec3)blockPos);
    }

    public final int distanceToLeftEdge(@NotNull EntityPlayer player) {
        Intrinsics.checkNotNullParameter((Object)player, (String)"player");
        int n = 1;
        while (n < 21) {
            int i2;
            if (!this.airOnLeft(player, i2 = n++)) continue;
            return i2;
        }
        return 21;
    }

    public final int distanceToRightEdge(@NotNull EntityPlayer player) {
        Intrinsics.checkNotNullParameter((Object)player, (String)"player");
        int n = 1;
        while (n < 21) {
            int i2;
            if (!this.airOnRight(player, i2 = n++)) continue;
            return i2;
        }
        return 21;
    }

    public final int distanceToRightBarrier(@NotNull EntityPlayer player) {
        Intrinsics.checkNotNullParameter((Object)player, (String)"player");
        int n = 1;
        while (n < 61) {
            int i2 = n++;
            BlockPos blockPos = player.func_180425_c().func_177963_a(0.0, (double)player.eyeHeight, 0.0);
            Intrinsics.checkNotNullExpressionValue((Object)blockPos, (String)"player.position.add(0.0,\u2026yeHeight.toDouble(), 0.0)");
            BlockPos blockPos2 = blockPos;
            float f = i2;
            blockPos = EntityUtils.INSTANCE.get2dLookVec((Entity)player).func_178785_b(-90.0f);
            Intrinsics.checkNotNullExpressionValue((Object)blockPos, (String)"EntityUtils.get2dLookVec(player).rotateYaw(-90f)");
            if (!this.barrierCheck(player, blockPos2, f, (Vec3)blockPos)) continue;
            return i2;
        }
        return -1;
    }

    public final int distanceToLeftBarrier(@NotNull EntityPlayer player) {
        Intrinsics.checkNotNullParameter((Object)player, (String)"player");
        int n = 1;
        while (n < 61) {
            int i2 = n++;
            BlockPos blockPos = player.func_180425_c().func_177963_a(0.0, (double)player.eyeHeight, 0.0);
            Intrinsics.checkNotNullExpressionValue((Object)blockPos, (String)"player.position.add(0.0,\u2026yeHeight.toDouble(), 0.0)");
            BlockPos blockPos2 = blockPos;
            float f = i2;
            blockPos = EntityUtils.INSTANCE.get2dLookVec((Entity)player).func_178785_b(90.0f);
            Intrinsics.checkNotNullExpressionValue((Object)blockPos, (String)"EntityUtils.get2dLookVec(player).rotateYaw(90f)");
            if (!this.barrierCheck(player, blockPos2, f, (Vec3)blockPos)) continue;
            return i2;
        }
        return -1;
    }

    public final boolean entityOffEdge(@NotNull EntityPlayer player) {
        Intrinsics.checkNotNullParameter((Object)player, (String)"player");
        if (!player.field_70122_E) {
            Vec3 pos = player.func_174791_d().func_178788_d(new Vec3(0.0, 4.0, 0.0));
            Vec3[] vec3Array = new Vec3[]{pos.func_178787_e(new Vec3(0.2, 0.0, 0.0)), pos.func_178787_e(new Vec3(0.0, 0.0, 0.2)), pos.func_178787_e(new Vec3(-0.2, 0.0, 0.0)), pos.func_178787_e(new Vec3(0.2, 0.0, -0.2))};
            ArrayList positions = CollectionsKt.arrayListOf((Object[])vec3Array);
            for (Vec3 position : positions) {
                if (Intrinsics.areEqual((Object)NineTBot.Companion.getMc().field_71441_e.func_180495_p(new BlockPos(position)).func_177230_c(), (Object)Blocks.field_150350_a)) continue;
                return false;
            }
            return true;
        }
        return false;
    }

    public final boolean leftOrRightToPoint(@NotNull EntityPlayer player, @NotNull Vec3 point) {
        Intrinsics.checkNotNullParameter((Object)player, (String)"player");
        Intrinsics.checkNotNullParameter((Object)point, (String)"point");
        Vec3 pos = player.func_174791_d();
        Vec3 lookVec = EntityUtils.INSTANCE.get2dLookVec((Entity)player);
        Vec3 vec3 = lookVec.func_178785_b(90.0f);
        Intrinsics.checkNotNullExpressionValue((Object)vec3, (String)"lookVec.rotateYaw(90f)");
        Vec3 leftVec = Extensions.INSTANCE.scale(vec3, 2.0);
        Vec3 vec32 = lookVec.func_178785_b(-90.0f);
        Intrinsics.checkNotNullExpressionValue((Object)vec32, (String)"lookVec.rotateYaw(-90f)");
        Vec3 rightVec = Extensions.INSTANCE.scale(vec32, 2.0);
        Vec3 leftPos = pos.func_178787_e(leftVec);
        Vec3 rightPos = pos.func_178787_e(rightVec);
        double leftDist = leftPos.func_72438_d(point);
        double rightDist = rightPos.func_72438_d(point);
        return leftDist < rightDist;
    }

    public final boolean airCheckAngle(@NotNull EntityPlayer player, float distance, float angleMin, float angleMax) {
        Intrinsics.checkNotNullParameter((Object)player, (String)"player");
        if (angleMax < angleMin) {
            int n = (int)angleMax;
            int n2 = (int)angleMin;
            if (n <= n2) {
                int i2;
                do {
                    i2 = n2--;
                    BlockPos blockPos = player.func_180425_c();
                    Intrinsics.checkNotNullExpressionValue((Object)blockPos, (String)"player.position");
                    BlockPos blockPos2 = blockPos;
                    blockPos = EntityUtils.INSTANCE.get2dLookVec((Entity)player).func_178785_b((float)i2);
                    Intrinsics.checkNotNullExpressionValue((Object)blockPos, (String)"EntityUtils.get2dLookVec\u2026r).rotateYaw(i.toFloat())");
                    if (!this.airCheck(player, blockPos2, distance, (Vec3)blockPos)) continue;
                    return true;
                } while (i2 != n);
            }
        } else {
            int n = (int)angleMin;
            int n3 = (int)angleMax;
            if (n <= n3) {
                int i3;
                do {
                    i3 = n++;
                    BlockPos blockPos = player.func_180425_c();
                    Intrinsics.checkNotNullExpressionValue((Object)blockPos, (String)"player.position");
                    BlockPos blockPos3 = blockPos;
                    blockPos = EntityUtils.INSTANCE.get2dLookVec((Entity)player).func_178785_b((float)i3);
                    Intrinsics.checkNotNullExpressionValue((Object)blockPos, (String)"EntityUtils.get2dLookVec\u2026r).rotateYaw(i.toFloat())");
                    if (!this.airCheck(player, blockPos3, distance, (Vec3)blockPos)) continue;
                    return true;
                } while (i3 != n3);
            }
        }
        return false;
    }

    private final boolean airCheck(EntityPlayer player, BlockPos pos, float distance, Vec3 lookVec) {
        int n = 1;
        int n2 = (int)distance;
        if (n <= n2) {
            int i2;
            do {
                i2 = n++;
                if (!Intrinsics.areEqual((Object)NineTBot.Companion.getMc().field_71441_e.func_180495_p(new BlockPos((double)pos.func_177958_n() + lookVec.field_72450_a * (double)i2, (double)pos.func_177956_o() - (player.field_70122_E ? 0.2 : 1.4), (double)pos.func_177952_p() + lookVec.field_72449_c * (double)i2)).func_177230_c(), (Object)Blocks.field_150350_a)) continue;
                return true;
            } while (i2 != n2);
        }
        return false;
    }

    private final boolean barrierCheck(EntityPlayer player, BlockPos pos, float distance, Vec3 lookVec) {
        int n = 1;
        int n2 = (int)distance;
        if (n <= n2) {
            int i2;
            do {
                i2 = n++;
                if (!Intrinsics.areEqual((Object)NineTBot.Companion.getMc().field_71441_e.func_180495_p(new BlockPos((double)pos.func_177958_n() + lookVec.field_72450_a * (double)i2, (double)pos.func_177956_o() - (player.field_70122_E ? 0.2 : 1.4), (double)pos.func_177952_p() + lookVec.field_72449_c * (double)i2)).func_177230_c(), (Object)Blocks.field_180401_cv)) continue;
                return true;
            } while (i2 != n2);
        }
        return false;
    }
}

