/*
 * 
 * Could not load the following classes:
 *  gg.essential.api.EssentialAPI
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.random.Random
 *  kotlin.ranges.IntRange
 *  kotlin.ranges.RangesKt
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.settings.KeyBinding
 *  net.minecraftforge.fml.client.registry.ClientRegistry
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$ClientTickEvent
 *  org.jetbrains.annotations.NotNull
 */
package ninetb.tbot.core;

import ninetb.tbot.NineTBot;
import ninetb.tbot.core.Config;
import ninetb.tbot.utils.ChatUtils;
import gg.essential.api.EssentialAPI;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0006\u0010\u000f\u001a\u00020\fR\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006\u00a8\u0006\u0010"}, d2={"Lninetb/tbot/core/KeyBindings;", "", "()V", "configGuiKeyBinding", "Lnet/minecraft/client/settings/KeyBinding;", "getConfigGuiKeyBinding", "()Lnet/minecraft/client/settings/KeyBinding;", "crashBotKeyBinding", "getCrashBotKeyBinding", "toggleBotKeyBinding", "getToggleBotKeyBinding", "onTick", "", "ev", "Lnet/minecraftforge/fml/common/gameevent/TickEvent$ClientTickEvent;", "register", "9tbot"})
public final class KeyBindings {
    @NotNull
    public static final KeyBindings INSTANCE = new KeyBindings();
    @NotNull
    private static final KeyBinding toggleBotKeyBinding = new KeyBinding("9tbot.toggleBot", 39, "category.9tbot");
    @NotNull
    private static final KeyBinding configGuiKeyBinding = new KeyBinding("9tbot.configGui", 54, "category.9tbot");
    @NotNull
    private static final KeyBinding crashBotKeyBinding = new KeyBinding("9tbot.crashBot", 40, "category.9tbot");

    private KeyBindings() {
    }

    @NotNull
    public final KeyBinding getToggleBotKeyBinding() {
        return toggleBotKeyBinding;
    }

    @NotNull
    public final KeyBinding getConfigGuiKeyBinding() {
        return configGuiKeyBinding;
    }

    @NotNull
    public final KeyBinding getCrashBotKeyBinding() {
        return crashBotKeyBinding;
    }

    public final void register() {
        ClientRegistry.registerKeyBinding((KeyBinding)toggleBotKeyBinding);
        ClientRegistry.registerKeyBinding((KeyBinding)configGuiKeyBinding);
        ClientRegistry.registerKeyBinding((KeyBinding)crashBotKeyBinding);
    }

    @SubscribeEvent
    public final void onTick(@NotNull TickEvent.ClientTickEvent ev) {
        Intrinsics.checkNotNullParameter((Object)ev, (String)"ev");
        if (configGuiKeyBinding.func_151468_f()) {
            Config config = NineTBot.Companion.getConfig();
            EssentialAPI.Companion.getGuiUtil().openScreen((GuiScreen)(config == null ? null : config.gui()));
        } else if (crashBotKeyBinding.func_151468_f()) {
            ArrayList<Character> arrayList;
            ChatUtils.INSTANCE.info("Attempting to Crash Bot!");
            int n = 6;
            String string = "/ac I have good Melee Accuracy! ";
            ChatUtils chatUtils = ChatUtils.INSTANCE;
            ArrayList<Character> arrayList2 = new ArrayList<Character>(n);
            int n2 = 0;
            while (n2 < n) {
                int n3;
                int n4;
                int n5 = n4 = (n3 = n2++);
                arrayList = arrayList2;
                boolean bl = false;
                arrayList.add(Character.valueOf((char)RangesKt.random((IntRange)new IntRange(65, 126), (Random)((Random)Random.Default))));
            }
            arrayList = arrayList2;
            chatUtils.sendAsPlayer(Intrinsics.stringPlus((String)string, (Object)CollectionsKt.joinToString$default((Iterable)arrayList, (CharSequence)"", null, null, (int)0, null, null, (int)62, null)));
        }
    }
}

