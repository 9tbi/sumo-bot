/*
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  net.minecraft.util.EnumChatFormatting
 *  org.jetbrains.annotations.NotNull
 */
package ninetb.tbot.bot;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import kotlin.Metadata;
import net.minecraft.util.EnumChatFormatting;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u0012\u001a\u00020\u0013R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\b\u00a8\u0006\u0014"}, d2={"Lninetb/tbot/bot/Session;", "", "()V", "losses", "", "getLosses", "()I", "setLosses", "(I)V", "startTime", "", "getStartTime", "()J", "setStartTime", "(J)V", "wins", "getWins", "setWins", "getSession", "", "9tbot"})
public final class Session {
    @NotNull
    public static final Session INSTANCE = new Session();
    private static int wins;
    private static int losses;
    private static long startTime;

    private Session() {
    }

    public final int getWins() {
        return wins;
    }

    public final void setWins(int n) {
        wins = n;
    }

    public final int getLosses() {
        return losses;
    }

    public final void setLosses(int n) {
        losses = n;
    }

    public final long getStartTime() {
        return startTime;
    }

    public final void setStartTime(long l) {
        startTime = l;
    }

    @NotNull
    public final String getSession() {
        DecimalFormat df = new DecimalFormat("#.##");
        df.setRoundingMode(RoundingMode.DOWN);
        String ratio = df.format(Float.valueOf((float)wins / (losses == 0 ? 1.0f : (float)losses)));
        return "Wins: " + EnumChatFormatting.GREEN + wins + EnumChatFormatting.RESET + ' ' + EnumChatFormatting.GRAY + '-' + EnumChatFormatting.RESET + " Losses: " + EnumChatFormatting.RED + losses + EnumChatFormatting.RESET + ' ' + EnumChatFormatting.GRAY + '-' + EnumChatFormatting.RESET + " WLR: " + EnumChatFormatting.LIGHT_PURPLE + ratio + EnumChatFormatting.RESET;
    }
}

