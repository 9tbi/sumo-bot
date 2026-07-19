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

import ninetb.tbot.bot.StateManager;
import ninetb.tbot.bot.player.Inventory;
import ninetb.tbot.bot.player.Mouse;
import ninetb.tbot.utils.RandomUtils;
import ninetb.tbot.utils.TimeUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0016J\u001e\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0016\u00a8\u0006\t"}, d2={"Lninetb/tbot/bot/features/Bow;", "", "cancelBow", "", "cb", "Lkotlin/Function0;", "useBow", "distance", "", "9tbot"})
public interface Bow {
    public void useBow(float var1, @NotNull Function0<Unit> var2);

    public void cancelBow(@NotNull Function0<Unit> var1);

    @Metadata(mv={1, 6, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        public static void useBow(@NotNull Bow this_, float distance, @NotNull Function0<Unit> cb) {
            Intrinsics.checkNotNullParameter((Object)this_, (String)"this");
            Intrinsics.checkNotNullParameter(cb, (String)"cb");
            Mouse.INSTANCE.stopLeftAC();
            Mouse.INSTANCE.setUsingProjectile(true);
            TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(distance, cb){
                final /* synthetic */ float $distance;
                final /* synthetic */ Function0<Unit> $cb;
                {
                    this.$distance = $distance;
                    this.$cb = $cb;
                    super(0);
                }

                public final void invoke() {
                    Inventory.INSTANCE.setInvItem("bow");
                    TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(this.$distance, this.$cb){
                        final /* synthetic */ float $distance;
                        final /* synthetic */ Function0<Unit> $cb;
                        {
                            this.$distance = $distance;
                            this.$cb = $cb;
                            super(0);
                        }

                        public final void invoke() {
                            float f = this.$distance;
                            int r = (0.0f <= f ? f <= 7.0f : false) ? RandomUtils.INSTANCE.randomIntInRange(700, 900) : ((7.0f <= f ? f <= 15.0f : false) ? RandomUtils.INSTANCE.randomIntInRange(1000, 1200) : RandomUtils.INSTANCE.randomIntInRange(1300, 1500));
                            Mouse.INSTANCE.rClick(r);
                            TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(this.$cb){
                                final /* synthetic */ Function0<Unit> $cb;
                                {
                                    this.$cb = $cb;
                                    super(0);
                                }

                                public final void invoke() {
                                    Mouse.INSTANCE.setUsingProjectile(false);
                                    Inventory.INSTANCE.setInvItem("sword");
                                    TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(this.$cb){
                                        final /* synthetic */ Function0<Unit> $cb;
                                        {
                                            this.$cb = $cb;
                                            super(0);
                                        }

                                        public final void invoke() {
                                            if (StateManager.INSTANCE.getState() == StateManager.States.PLAYING) {
                                                Mouse.INSTANCE.startLeftAC();
                                                this.$cb.invoke();
                                            }
                                        }
                                    }), RandomUtils.INSTANCE.randomIntInRange(100, 200));
                                }
                            }), r + RandomUtils.INSTANCE.randomIntInRange(100, 150));
                        }
                    }), RandomUtils.INSTANCE.randomIntInRange(100, 200));
                }
            }), RandomUtils.INSTANCE.randomIntInRange(50, 100));
        }

        public static void cancelBow(@NotNull Bow this_, @NotNull Function0<Unit> cb) {
            Intrinsics.checkNotNullParameter((Object)this_, (String)"this");
            Intrinsics.checkNotNullParameter(cb, (String)"cb");
            Mouse.INSTANCE.rClickUp();
            TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(cb){
                final /* synthetic */ Function0<Unit> $cb;
                {
                    this.$cb = $cb;
                    super(0);
                }

                public final void invoke() {
                    Mouse.INSTANCE.setUsingProjectile(false);
                    Inventory.INSTANCE.setInvItem("sword");
                    TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(this.$cb){
                        final /* synthetic */ Function0<Unit> $cb;
                        {
                            this.$cb = $cb;
                            super(0);
                        }

                        public final void invoke() {
                            if (StateManager.INSTANCE.getState() == StateManager.States.PLAYING) {
                                Mouse.INSTANCE.startLeftAC();
                                this.$cb.invoke();
                            }
                        }
                    }), RandomUtils.INSTANCE.randomIntInRange(100, 200));
                }
            }), RandomUtils.INSTANCE.randomIntInRange(100, 150));
        }
    }
}

