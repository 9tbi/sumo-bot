/*
 * 
 * Could not load the following classes:
 *  gg.essential.api.commands.Command
 *  gg.essential.api.commands.DefaultHandler
 *  kotlin.Metadata
 */
package ninetb.tbot.commands;

import ninetb.tbot.bot.Session;
import ninetb.tbot.utils.ChatUtils;
import gg.essential.api.commands.Command;
import gg.essential.api.commands.DefaultHandler;
import kotlin.Metadata;

@Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007\u00a8\u0006\u0005"}, d2={"Lninetb/tbot/commands/ResetSession;", "Lgg/essential/api/commands/Command;", "()V", "handle", "", "9tbot"})
public final class ResetSession
extends Command {
    public ResetSession() {
        super("resetsession", false, false, 6, null);
    }

    @DefaultHandler
    public final void handle() {
        Session.INSTANCE.setWins(0);
        Session.INSTANCE.setLosses(0);
        Session.INSTANCE.setStartTime(0L);
        ChatUtils.INSTANCE.info("Reset Session Stats!");
    }
}

