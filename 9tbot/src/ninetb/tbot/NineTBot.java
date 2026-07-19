/*
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  net.minecraft.client.Minecraft
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.fml.common.Mod
 *  net.minecraftforge.fml.common.Mod$EventHandler
 *  net.minecraftforge.fml.common.event.FMLInitializationEvent
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package ninetb.tbot;

import com.google.gson.Gson;
import ninetb.tbot.bot.BotBase;
import ninetb.tbot.bot.StateManager;
import ninetb.tbot.bot.bots.Sumo;
import ninetb.tbot.bot.player.LobbyMovement;
import ninetb.tbot.bot.player.Mouse;
import ninetb.tbot.commands.ConfigCommand;
import ninetb.tbot.commands.CrashCommand;
import ninetb.tbot.commands.ResetSession;
import ninetb.tbot.core.Config;
import ninetb.tbot.core.KeyBindings;
import ninetb.tbot.events.packet.PacketListener;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.Minecraft;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Mod(modid="9tbot", name="9tbot", version="0.1.0", acceptedMinecraftVersions="[1.8.9]")
@Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007\u00a8\u0006\b"}, d2={"Lninetb/tbot/9tbot;", "", "()V", "init", "", "event", "Lnet/minecraftforge/fml/common/event/FMLInitializationEvent;", "Companion", "9tbot"})
public final class NineTBot {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    public static final String MOD_ID = "9tbot";
    @NotNull
    public static final String MOD_name = "9tbot";
    @NotNull
    public static final String VERSION = "0.1.0";
    @NotNull
    public static final String configLocation = "./config/9tbot.toml";
    @NotNull
    private static final Minecraft mc;
    @NotNull
    private static final Gson gson;
    @Nullable
    private static Config config;
    @Nullable
    private static BotBase bot;

    @Mod.EventHandler
    public final void init(@NotNull FMLInitializationEvent event) {
        BotBase botBase;
        BotBase botBase2;
        Intrinsics.checkNotNullParameter((Object)event, (String)"event");
        Config config = NineTBot.config = new Config();
        if (config != null) {
            config.preload();
        }
        new ConfigCommand().register();
        new CrashCommand().register();
        new ResetSession().register();
        KeyBindings.INSTANCE.register();
        MinecraftForge.EVENT_BUS.register((Object)new PacketListener());
        MinecraftForge.EVENT_BUS.register((Object)StateManager.INSTANCE);
        MinecraftForge.EVENT_BUS.register((Object)Mouse.INSTANCE);
        MinecraftForge.EVENT_BUS.register((Object)LobbyMovement.INSTANCE);
        MinecraftForge.EVENT_BUS.register((Object)KeyBindings.INSTANCE);
        Config config2 = NineTBot.config;
        if (config2 == null) {
            botBase2 = null;
        } else {
            Map<Integer, BotBase> map = config2.getBots();
            if (map == null) {
                botBase2 = null;
            } else {
                int n;
                Config config3 = NineTBot.config;
                botBase2 = botBase = map.get(config3 == null ? 0 : (n = config3.getCurrentBot()));
            }
        }
        if (botBase2 == null) {
            botBase = new Sumo();
        }
        Companion.swapBot(botBase);
    }

    static {
        Minecraft minecraft = Minecraft.func_71410_x();
        Intrinsics.checkNotNullExpressionValue((Object)minecraft, (String)"getMinecraft()");
        mc = minecraft;
        gson = new Gson();
    }

    @Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0014\u001a\u00020\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u0019\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b\u00a8\u0006\u001f"}, d2={"Lninetb/tbot/9tbot$Companion;", "", "()V", "MOD_ID", "", "MOD_NAME", "VERSION", "bot", "Lninetb/tbot/bot/BotBase;", "getBot", "()Lninetb/tbot/bot/BotBase;", "setBot", "(Lninetb/tbot/bot/BotBase;)V", "config", "Lninetb/tbot/core/Config;", "getConfig", "()Lninetb/tbot/core/Config;", "setConfig", "(Lninetb/tbot/core/Config;)V", "configLocation", "gson", "Lcom/google/gson/Gson;", "getGson", "()Lcom/google/gson/Gson;", "mc", "Lnet/minecraft/client/Minecraft;", "getMc", "()Lnet/minecraft/client/Minecraft;", "swapBot", "", "b", "9tbot"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final Minecraft getMc() {
            return mc;
        }

        @NotNull
        public final Gson getGson() {
            return gson;
        }

        @Nullable
        public final Config getConfig() {
            return config;
        }

        public final void setConfig(@Nullable Config config) {
            NineTBot.config = config;
        }

        @Nullable
        public final BotBase getBot() {
            return bot;
        }

        public final void setBot(@Nullable BotBase botBase) {
            bot = botBase;
        }

        public final void swapBot(@NotNull BotBase b) {
            Intrinsics.checkNotNullParameter((Object)b, (String)"b");
            if (this.getBot() != null) {
                MinecraftForge.EVENT_BUS.unregister((Object)this.getBot());
            }
            this.setBot(b);
            MinecraftForge.EVENT_BUS.register((Object)this.getBot());
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

