/*
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  net.minecraft.util.ChatComponentText
 *  net.minecraft.util.EnumChatFormatting
 *  net.minecraft.util.IChatComponent
 *  org.jetbrains.annotations.NotNull
 */
package ninetb.tbot.utils;

import ninetb.tbot.NineTBot;
import ninetb.tbot.core.Config;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\u00a8\u0006\f"}, d2={"Lninetb/tbot/utils/ChatUtils;", "", "()V", "error", "", "message", "", "info", "removeFormatting", "text", "sendAsPlayer", "sendChatMessage", "9tbot"})
public final class ChatUtils {
    @NotNull
    public static final ChatUtils INSTANCE = new ChatUtils();

    private ChatUtils() {
    }

    @NotNull
    public final String removeFormatting(@NotNull String text) {
        Intrinsics.checkNotNullParameter((Object)text, (String)"text");
        String t = "";
        boolean skip = false;
        int n = 0;
        int n2 = text.length();
        while (n < n2) {
            int i2 = n++;
            if (!skip) {
                if (text.charAt(i2) == '\u00a7') {
                    skip = true;
                    continue;
                }
                t = Intrinsics.stringPlus((String)t, (Object)Character.valueOf(text.charAt(i2)));
                continue;
            }
            skip = false;
        }
        return t;
    }

    public final void sendAsPlayer(@NotNull String message) {
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        if (NineTBot.Companion.getMc().field_71439_g != null) {
            NineTBot.Companion.getMc().field_71439_g.func_71165_d(message);
        }
    }

    public final void info(@NotNull String message) {
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        this.sendChatMessage(EnumChatFormatting.RED + '[' + EnumChatFormatting.AQUA + EnumChatFormatting.BOLD + "Krypt" + EnumChatFormatting.RESET + EnumChatFormatting.DARK_AQUA + "Bot" + EnumChatFormatting.RED + "] " + EnumChatFormatting.WHITE + message);
    }

    public final void error(@NotNull String message) {
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        this.sendChatMessage(EnumChatFormatting.RED + '[' + EnumChatFormatting.AQUA + EnumChatFormatting.BOLD + "Krypt" + EnumChatFormatting.RESET + EnumChatFormatting.DARK_AQUA + "Bot" + EnumChatFormatting.RED + "] " + EnumChatFormatting.RED + message);
    }

    private final void sendChatMessage(String message) {
        if (NineTBot.Companion.getMc().field_71439_g != null) {
            Config config = NineTBot.Companion.getConfig();
            if (!(config == null ? false : config.getDisableChatMessages())) {
                NineTBot.Companion.getMc().field_71439_g.func_145747_a((IChatComponent)new ChatComponentText(message));
            }
        }
    }
}

