/*
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  net.minecraft.client.Minecraft
 *  org.jetbrains.annotations.NotNull
 */
package ninetb.tbot.bot.features;

import ninetb.tbot.bot.features.Rod;
import ninetb.tbot.bot.player.Inventory;
import ninetb.tbot.bot.player.Mouse;
import ninetb.tbot.utils.RandomUtils;
import ninetb.tbot.utils.TimeUtils;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0004\u001a\u00020\u0005H\u0016R\u000b\u0010\u0002\u001a\u00020\u00038BX\u0082\u0004\u00a8\u0006\u0006"}, d2={"Lninetb/tbot/bot/features/Rod;", "", "mc_", "Lnet/minecraft/client/Minecraft;", "useRod", "", "9tbot"})
public interface Rod {
    public void useRod();

    @Metadata(mv={1, 6, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        private static Minecraft getMc_(Rod this_) {
            Minecraft minecraft = Minecraft.func_71410_x();
            Intrinsics.checkNotNullExpressionValue((Object)minecraft, (String)"getMinecraft()");
            return minecraft;
        }

        public static void useRod(@NotNull Rod this_) {
            Intrinsics.checkNotNullParameter((Object)this_, (String)"this");
            Mouse.INSTANCE.stopLeftAC();
            Mouse.INSTANCE.setUsingProjectile(true);
            TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(this_){
                final /* synthetic */ Rod this$0;
                {
                    this.this$0 = $receiver;
                    super(0);
                }

                public final void invoke() {
                    Inventory.INSTANCE.setInvItem("rod");
                    TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(this.this$0){
                        final /* synthetic */ Rod this$0;
                        {
                            this.this$0 = $receiver;
                            super(0);
                        }

                        public final void invoke() {
                            int r = RandomUtils.INSTANCE.randomIntInRange(50, 100);
                            Mouse.INSTANCE.rClick(r);
                            TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)useRod.1.INSTANCE), r);
                            TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(this.this$0){
                                final /* synthetic */ Rod this$0;
                                {
                                    this.this$0 = $receiver;
                                    super(0);
                                }

                                public final void invoke() {
                                    if (DefaultImpls.access$getMc_((Rod)this.this$0).field_71439_g.func_70694_bm() != null) {
                                        String string = DefaultImpls.access$getMc_((Rod)this.this$0).field_71439_g.func_70694_bm().func_77977_a();
                                        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"mc_.thePlayer.heldItem.unlocalizedName");
                                        String string2 = string.toLowerCase(Locale.ROOT);
                                        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"this as java.lang.String).toLowerCase(Locale.ROOT)");
                                        if (!StringsKt.contains$default((CharSequence)string2, (CharSequence)"bow", (boolean)false, (int)2, null)) {
                                            Inventory.INSTANCE.setInvItem("sword");
                                        }
                                    }
                                    TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)useRod.1.INSTANCE), RandomUtils.INSTANCE.randomIntInRange(100, 150));
                                }
                            }), r + RandomUtils.INSTANCE.randomIntInRange(250, 400));
                        }
                    }), RandomUtils.INSTANCE.randomIntInRange(50, 90));
                }
            }), RandomUtils.INSTANCE.randomIntInRange(10, 30));
        }

        public static final /* synthetic */ Minecraft access$getMc_(Rod this_) {
            return DefaultImpls.getMc_(this_);
        }
    }
}

