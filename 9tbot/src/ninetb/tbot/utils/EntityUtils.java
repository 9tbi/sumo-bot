/*
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.comparisons.ComparisonsKt
 *  kotlin.jvm.internal.Intrinsics
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.potion.Potion
 *  net.minecraft.util.AxisAlignedBB
 *  net.minecraft.util.MathHelper
 *  net.minecraft.util.Vec3
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package ninetb.tbot.utils;

import ninetb.tbot.NineTBot;
import ninetb.tbot.bot.player.Mouse;
import ninetb.tbot.utils.Extensions;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.Potion;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fJ\u0016\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fJ\u0016\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\fJ8\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0013j\b\u0012\u0004\u0012\u00020\u0011`\u00142\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0011H\u0002J\u001a\u0010\u0019\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\r\u001a\u0004\u0018\u00010\fJ\u0012\u0010\u001a\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u001b\u001a\u00020\u001cJ.\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001f\u001a\u00020\n2\b\b\u0002\u0010 \u001a\u00020\nJ\u0012\u0010!\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0002\u00a8\u0006\""}, d2={"Lninetb/tbot/utils/EntityUtils;", "", "()V", "crossHairDistance", "", "yaw", "pitch", "player", "Lnet/minecraft/entity/player/EntityPlayer;", "entityFacingAway", "", "entity", "Lnet/minecraft/entity/Entity;", "target", "entityMovingLeft", "entityMovingRight", "get2dLookVec", "Lnet/minecraft/util/Vec3;", "getClosestCorner", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "corner1", "corner2", "corner3", "corner4", "getDistanceNoY", "getOpponentEntity", "nick", "", "getRotations", "", "raw", "center", "shouldTarget", "9tbot"})
public final class EntityUtils {
    @NotNull
    public static final EntityUtils INSTANCE = new EntityUtils();

    private EntityUtils() {
    }

    @Nullable
    public final EntityPlayer getOpponentEntity(@NotNull String nick) {
        Intrinsics.checkNotNullParameter((Object)nick, (String)"nick");
        if (NineTBot.Companion.getMc().field_71441_e != null) {
            for (EntityPlayer entity : NineTBot.Companion.getMc().field_71441_e.field_73010_i) {
                String string = entity.getDisplayNameString();
                Intrinsics.checkNotNullExpressionValue((Object)string, (String)"entity.displayNameString");
                String string2 = string.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"this as java.lang.String).toLowerCase(Locale.ROOT)");
                String string3 = string2;
                string = NineTBot.Companion.getMc().field_71439_g.getDisplayNameString();
                Intrinsics.checkNotNullExpressionValue((Object)string, (String)"NineTBot.mc.thePlayer.displayNameString");
                string2 = string.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"this as java.lang.String).toLowerCase(Locale.ROOT)");
                if (Intrinsics.areEqual((Object)string3, (Object)string2)) continue;
                string = entity.getDisplayNameString();
                Intrinsics.checkNotNullExpressionValue((Object)string, (String)"entity.displayNameString");
                string2 = string.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"this as java.lang.String).toLowerCase(Locale.ROOT)");
                String string4 = string2;
                string2 = nick.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"this as java.lang.String).toLowerCase(Locale.ROOT)");
                if (Intrinsics.areEqual((Object)string4, (Object)string2) || !this.shouldTarget(entity)) continue;
                return entity;
            }
        }
        return null;
    }

    public static /* synthetic */ EntityPlayer getOpponentEntity$default(EntityUtils entityUtils, String string, int n, Object object) {
        if ((n & 1) != 0) {
            String string2 = NineTBot.Companion.getMc().field_71439_g.getDisplayNameString();
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"NineTBot.mc.thePlayer.displayNameString");
            string = string2;
        }
        return entityUtils.getOpponentEntity(string);
    }

    private final boolean shouldTarget(EntityPlayer entity) {
        return entity == null ? false : (NineTBot.Companion.getMc().field_71439_g.func_70089_S() && entity.func_70089_S() ? (!entity.func_82150_aj() ? NineTBot.Companion.getMc().field_71439_g.func_70032_d((Entity)entity) <= 64.0f : false) : false);
    }

    /*
     * Enabled aggressive block sorting
     */
    @Nullable
    public final float[] getRotations(@Nullable EntityPlayer player, @Nullable Entity target, boolean raw, boolean center) {
        float[] fArray;
        block23: {
            float pitch;
            float yaw;
            block22: {
                Vec3 pos;
                block17: {
                    Vec3 vec3;
                    Float height;
                    Vec3 flatVelo;
                    block21: {
                        Number number;
                        float corner42;
                        block20: {
                            block19: {
                                block18: {
                                    if (target == null || player == null) {
                                        fArray = null;
                                        return fArray;
                                    }
                                    pos = null;
                                    if (!center) break block18;
                                    pos = new Vec3(target.field_70165_t, target.field_70163_u + (double)target.func_70047_e(), target.field_70161_v);
                                    break block17;
                                }
                                if (Mouse.INSTANCE.isUsingProjectile()) break block19;
                                AxisAlignedBB box = target.func_174813_aQ();
                                double yPos = player.field_70163_u + (double)player.eyeHeight;
                                if (!player.field_70122_E) {
                                    yPos = target.field_70163_u + (double)target.func_70047_e();
                                } else if (Math.abs(target.field_70163_u - player.field_70163_u) > (double)player.eyeHeight) {
                                    yPos = target.field_70163_u + (double)(target.func_70047_e() / 2.0f);
                                } else if (player.field_70163_u - target.field_70163_u > 0.3) {
                                    yPos = target.field_70163_u + (double)target.func_70047_e();
                                }
                                Vec3 corner1 = new Vec3(box.field_72340_a, yPos, box.field_72339_c);
                                Vec3 corner2 = new Vec3(box.field_72336_d, yPos, box.field_72339_c);
                                Vec3 corner3 = new Vec3(box.field_72340_a, yPos, box.field_72334_f);
                                Vec3 corner42 = new Vec3(box.field_72336_d, yPos, box.field_72334_f);
                                ArrayList<Vec3> closest = this.getClosestCorner(corner1, corner2, corner3, corner42);
                                Vec3 vec32 = closest.get(0);
                                Intrinsics.checkNotNullExpressionValue((Object)vec32, (String)"closest[0]");
                                Vec3 a = vec32;
                                Vec3 vec33 = closest.get(1);
                                Intrinsics.checkNotNullExpressionValue((Object)vec33, (String)"closest[1]");
                                Vec3 b = vec33;
                                Vec3 vec34 = new Vec3(player.field_70165_t, player.field_70163_u + (double)player.eyeHeight, player.field_70161_v);
                                if (a.field_72449_c == b.field_72449_c) {
                                    if (a.field_72450_a > b.field_72450_a) {
                                        Vec3 temp = a;
                                        a = b;
                                        b = temp;
                                    }
                                    pos = vec34.field_72450_a < a.field_72450_a ? a : (vec34.field_72450_a > b.field_72450_a ? b : new Vec3(vec34.field_72450_a, a.field_72448_b, a.field_72449_c));
                                    break block17;
                                } else {
                                    if (a.field_72449_c > b.field_72449_c) {
                                        Vec3 temp = a;
                                        a = b;
                                        b = temp;
                                    }
                                    pos = vec34.field_72449_c < a.field_72449_c ? a : (vec34.field_72449_c > b.field_72449_c ? b : new Vec3(a.field_72450_a, a.field_72448_b, vec34.field_72449_c));
                                }
                                break block17;
                            }
                            float dist = this.getDistanceNoY(player, target);
                            float corner1 = dist;
                            double tickPredict = ((0.0f <= corner1 ? corner1 <= 8.0f : false) ? (double)dist : 15.0) * (player.func_70644_a(Potion.field_76424_c) ? 1.3 : 1.0);
                            Vec3 velocity = Extensions.INSTANCE.scale(Extensions.INSTANCE.getVelocity(target), tickPredict);
                            flatVelo = new Vec3(velocity.field_72450_a, 0.0, velocity.field_72449_c);
                            corner42 = dist;
                            boolean bl = 0.0f <= corner42 ? corner42 <= 8.0f : false;
                            if (!bl) break block20;
                            number = Float.valueOf(target.func_70047_e() / (float)2);
                            break block21;
                        }
                        number = (8.0f <= corner42 ? corner42 <= 15.0f : false) ? Float.valueOf(target.func_70047_e()) : (height = (15.0f <= corner42 ? corner42 <= 25.0f : false) ? Double.valueOf((double)target.func_70047_e() * 1.45) : Double.valueOf((double)target.func_70047_e() * 1.7));
                    }
                    if ((vec3 = target.func_174791_d().func_178787_e(flatVelo).func_178787_e(new Vec3(0.0, ((Number)height).doubleValue(), 0.0))) == null) {
                        vec3 = new Vec3(target.field_70165_t, target.field_70163_u + (double)target.func_70047_e(), target.field_70161_v);
                    }
                    pos = vec3;
                }
                double diffX = pos.field_72450_a - player.field_70165_t;
                double diffY = pos.field_72448_b - (player.field_70163_u + (double)player.func_70047_e());
                double diffZ = pos.field_72449_c - player.field_70161_v;
                double dist = MathHelper.func_76133_a((double)(diffX * diffX + diffZ * diffZ));
                yaw = (float)(Math.atan2(diffZ, diffX) * 180.0 / Math.PI) - 90.0f;
                pitch = (float)(-(Math.atan2(diffY, dist) * 180.0 / Math.PI));
                if (this.crossHairDistance(yaw, pitch, player) > 6.0f) break block22;
                boolean bl = 2.5 <= dist ? dist <= 4.0 : false;
                if (!bl && !Mouse.INSTANCE.isUsingProjectile() && !Mouse.INSTANCE.isUsingPotion()) break block23;
            }
            if (raw) {
                float[] fArray2 = new float[]{MathHelper.func_76142_g((float)(yaw - player.field_70177_z)), MathHelper.func_76142_g((float)(pitch - player.field_70125_A))};
                fArray = fArray2;
                return fArray;
            }
            float[] fArray3 = new float[]{player.field_70177_z + MathHelper.func_76142_g((float)(yaw - player.field_70177_z)), player.field_70125_A + MathHelper.func_76142_g((float)(pitch - player.field_70125_A))};
            fArray = fArray3;
            return fArray;
        }
        if (raw) {
            float[] fArray4 = new float[]{0.0f, 0.0f};
            fArray = fArray4;
            return fArray;
        }
        float[] fArray5 = new float[]{player.field_70177_z, player.field_70125_A};
        fArray = fArray5;
        return fArray;
    }

    public static /* synthetic */ float[] getRotations$default(EntityUtils entityUtils, EntityPlayer entityPlayer, Entity entity, boolean bl, boolean bl2, int n, Object object) {
        if ((n & 8) != 0) {
            bl2 = false;
        }
        return entityUtils.getRotations(entityPlayer, entity, bl, bl2);
    }

    public final float crossHairDistance(float yaw, float pitch, @NotNull EntityPlayer player) {
        Intrinsics.checkNotNullParameter((Object)player, (String)"player");
        float nYaw = Math.abs(player.field_70177_z - yaw);
        float nPitch = Math.abs(player.field_70125_A - pitch);
        return MathHelper.func_76129_c((float)(nYaw * nYaw + nPitch * nPitch));
    }

    public final float getDistanceNoY(@Nullable EntityPlayer player, @Nullable Entity target) {
        float f;
        if (target == null || player == null) {
            f = 0.0f;
        } else {
            double diffX = player.field_70165_t - target.field_70165_t;
            double diffZ = player.field_70161_v - target.field_70161_v;
            f = MathHelper.func_76133_a((double)(diffX * diffX + diffZ * diffZ));
        }
        return f;
    }

    @NotNull
    public final Vec3 get2dLookVec(@NotNull Entity entity) {
        Intrinsics.checkNotNullParameter((Object)entity, (String)"entity");
        double yaw = (double)(entity.field_70177_z + (float)90) * Math.PI / (double)180;
        return new Vec3(Math.cos(yaw), 0.0, Math.sin(yaw));
    }

    public final boolean entityMovingLeft(@NotNull Entity entity, @NotNull Entity target) {
        Intrinsics.checkNotNullParameter((Object)entity, (String)"entity");
        Intrinsics.checkNotNullParameter((Object)target, (String)"target");
        Vec3 lookVec = this.get2dLookVec(entity).func_178785_b(90.0f);
        Vec3 entityVec = Extensions.INSTANCE.getVelocity(target);
        double angle = Math.acos((lookVec.field_72450_a * entityVec.field_72450_a + lookVec.field_72449_c * entityVec.field_72449_c) / (lookVec.func_72433_c() * entityVec.func_72433_c())) * (double)180 / Math.PI;
        return angle > 90.0;
    }

    public final boolean entityMovingRight(@NotNull Entity entity, @NotNull Entity target) {
        Intrinsics.checkNotNullParameter((Object)entity, (String)"entity");
        Intrinsics.checkNotNullParameter((Object)target, (String)"target");
        Vec3 lookVec = this.get2dLookVec(entity).func_178785_b(90.0f);
        Vec3 entityVec = Extensions.INSTANCE.getVelocity(target);
        double angle = Math.acos((lookVec.field_72450_a * entityVec.field_72450_a + lookVec.field_72449_c * entityVec.field_72449_c) / (lookVec.func_72433_c() * entityVec.func_72433_c())) * (double)180 / Math.PI;
        return angle < 90.0;
    }

    public final boolean entityFacingAway(@NotNull Entity entity, @NotNull Entity target) {
        Intrinsics.checkNotNullParameter((Object)entity, (String)"entity");
        Intrinsics.checkNotNullParameter((Object)target, (String)"target");
        Vec3 vec1 = this.get2dLookVec(entity);
        Vec3 vec2 = this.get2dLookVec(target);
        double angle = Math.acos((vec1.field_72450_a * vec2.field_72450_a + vec1.field_72449_c * vec2.field_72449_c) / (vec1.func_72433_c() * vec2.func_72433_c())) * (double)180 / Math.PI;
        return !(135.0 <= angle ? angle <= 315.0 : false);
    }

    private final ArrayList<Vec3> getClosestCorner(Vec3 corner1, Vec3 corner2, Vec3 corner3, Vec3 corner4) {
        Vec3 pos = new Vec3(NineTBot.Companion.getMc().field_71439_g.field_70165_t, NineTBot.Companion.getMc().field_71439_g.field_70163_u + (double)NineTBot.Companion.getMc().field_71439_g.eyeHeight, NineTBot.Companion.getMc().field_71439_g.field_70161_v);
        Object[] objectArray = new Vec3[]{corner1, corner2, corner3, corner4};
        ArrayList smallest = CollectionsKt.arrayListOf((Object[])objectArray);
        List $this$sortBy$iv = smallest;
        boolean $i$f$sortBy = false;
        if ($this$sortBy$iv.size() > 1) {
            CollectionsKt.sortWith((List)$this$sortBy$iv, (Comparator)new Comparator(pos){
                final /* synthetic */ Vec3 $pos$inlined;
                {
                    this.$pos$inlined = vec3;
                }

                public final int compare(T a, T b) {
                    Vec3 it = (Vec3)a;
                    boolean bl = false;
                    Comparable comparable = Double.valueOf(Math.abs(this.$pos$inlined.func_72438_d(it)));
                    it = (Vec3)b;
                    Comparable comparable2 = comparable;
                    bl = false;
                    return ComparisonsKt.compareValues((Comparable)comparable2, (Comparable)Double.valueOf(Math.abs(this.$pos$inlined.func_72438_d(it))));
                }
            });
        }
        objectArray = new Vec3[2];
        Object e = smallest.get(0);
        Intrinsics.checkNotNullExpressionValue(e, (String)"smallest[0]");
        objectArray[0] = (Vec3)e;
        e = smallest.get(1);
        Intrinsics.checkNotNullExpressionValue(e, (String)"smallest[1]");
        objectArray[1] = (Vec3)e;
        return CollectionsKt.arrayListOf((Object[])objectArray);
    }
}

