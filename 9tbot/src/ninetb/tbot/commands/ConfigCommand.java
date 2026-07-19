/*
 * 
 * Could not load the following classes:
 *  gg.essential.api.EssentialAPI
 *  gg.essential.api.commands.Command
 *  gg.essential.api.commands.DefaultHandler
 *  kotlin.Metadata
 *  net.minecraft.client.gui.GuiScreen
 */
package ninetb.tbot.commands;

import ninetb.tbot.NineTBot;
import ninetb.tbot.core.Config;
import gg.essential.api.EssentialAPI;
import gg.essential.api.commands.Command;
import gg.essential.api.commands.DefaultHandler;
import kotlin.Metadata;
import net.minecraft.client.gui.GuiScreen;

@Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007\u00a8\u0006\u0005"}, d2={"Lninetb/tbot/commands/ConfigCommand;", "Lgg/essential/api/commands/Command;", "()V", "handle", "", "9tbot"})
public final class ConfigCommand
extends Command {
    public ConfigCommand() {
        super("9tbot", false, false, 6, null);
    }

    @DefaultHandler
    public final void handle() {
        Config config = NineTBot.Companion.getConfig();
        EssentialAPI.Companion.getGuiUtil().openScreen((GuiScreen)(config == null ? null : config.gui()));
    }
}

