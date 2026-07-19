/*
 * 
 * Could not load the following classes:
 *  gg.essential.vigilance.Vigilant
 *  gg.essential.vigilance.data.Property
 *  gg.essential.vigilance.data.PropertyType
 *  gg.essential.vigilance.data.SortingBehavior
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package ninetb.tbot.core;

import ninetb.tbot.NineTBot;
import ninetb.tbot.bot.BotBase;
import ninetb.tbot.bot.bots.Boxing;
import ninetb.tbot.bot.bots.Classic;
import ninetb.tbot.bot.bots.Combo;
import ninetb.tbot.bot.bots.OP;
import ninetb.tbot.bot.bots.Sumo;
import ninetb.tbot.core.ConfigSorter;
import gg.essential.vigilance.Vigilant;
import gg.essential.vigilance.data.Property;
import gg.essential.vigilance.data.PropertyType;
import gg.essential.vigilance.data.SortingBehavior;
import java.io.File;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0007\n\u0002\b?\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000f0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0012\u001a\u00020\u00138\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\u00020\n8\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\fR\u0016\u0010\u0018\u001a\u00020\u00138\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\n8\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\fR\u0016\u0010\u001c\u001a\u00020\n8\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\fR\u0016\u0010\u001e\u001a\u00020\u00138\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0016\u0010 \u001a\u00020\u00138\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0016\u0010\"\u001a\u00020\u00138\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015R\u0016\u0010$\u001a\u00020\u00138\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0015R\u0016\u0010&\u001a\u00020'8\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0016\u0010*\u001a\u00020\n8\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010\fR\u0016\u0010,\u001a\u00020\n8\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010\fR\u0016\u0010.\u001a\u00020\u00138\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0015R\u0016\u00100\u001a\u00020\u00138\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0015R\u0016\u00102\u001a\u00020\n8\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u0010\fR\u0016\u00104\u001a\u00020\n8\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u0010\fR\u0016\u00106\u001a\u00020\u00048\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u0010\u0006R\u0016\u00108\u001a\u00020\n8\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\b9\u0010\fR\u0016\u0010:\u001a\u00020\u00138\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\b;\u0010\u0015R\u0016\u0010<\u001a\u00020'8\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\b=\u0010)R\u0016\u0010>\u001a\u00020\n8\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\b?\u0010\fR\u0016\u0010@\u001a\u00020\n8\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\bA\u0010\fR\u0016\u0010B\u001a\u00020\n8\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\bC\u0010\fR\u0016\u0010D\u001a\u00020\n8\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\bE\u0010\fR\u0016\u0010F\u001a\u00020\n8\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\bG\u0010\fR\u0016\u0010H\u001a\u00020\n8\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\bI\u0010\fR\u0016\u0010J\u001a\u00020\u00138\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\bK\u0010\u0015R\u0016\u0010L\u001a\u00020\u00138\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\bM\u0010\u0015R\u0016\u0010N\u001a\u00020\n8\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\bO\u0010\fR\u0016\u0010P\u001a\u00020\u00138\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\bQ\u0010\u0015R\u0016\u0010R\u001a\u00020\u00138\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\bS\u0010\u0015R\u0016\u0010T\u001a\u00020\u00138\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\bU\u0010\u0015R\u0016\u0010V\u001a\u00020\u00138\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\bW\u0010\u0015R\u0016\u0010X\u001a\u00020\u00138\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\bY\u0010\u0015R\u0016\u0010Z\u001a\u00020\u00138\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\b[\u0010\u0015R\u0016\u0010\\\u001a\u00020\u00048\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\b]\u0010\u0006R\u0016\u0010^\u001a\u00020\n8\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\b_\u0010\fR\u0016\u0010`\u001a\u00020\u00138\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\ba\u0010\u0015R\u0016\u0010b\u001a\u00020\n8\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\bc\u0010\fR\u0016\u0010d\u001a\u00020\u00048\u0006X\u0087D\u00a2\u0006\b\n\u0000\u001a\u0004\be\u0010\u0006\u00a8\u0006f"}, d2={"Lninetb/tbot/core/Config;", "Lgg/essential/vigilance/Vigilant;", "()V", "apiKey", "", "getApiKey", "()Ljava/lang/String;", "setApiKey", "(Ljava/lang/String;)V", "autoRqDelay", "", "getAutoRqDelay", "()I", "bots", "", "Lninetb/tbot/bot/BotBase;", "getBots", "()Ljava/util/Map;", "boxingFish", "", "getBoxingFish", "()Z", "currentBot", "getCurrentBot", "disableChatMessages", "getDisableChatMessages", "disconnectAfterGames", "getDisconnectAfterGames", "disconnectAfterMinutes", "getDisconnectAfterMinutes", "dodgeFreshAccounts", "getDodgeFreshAccounts", "dodgeGlitchedLobbies", "getDodgeGlitchedLobbies", "dodgeLostTo", "getDodgeLostTo", "dodgeNoStats", "getDodgeNoStats", "dodgeWLR", "", "getDodgeWLR", "()F", "dodgeWS", "getDodgeWS", "dodgeWins", "getDodgeWins", "enableDodging", "getEnableDodging", "fastRequeue", "getFastRequeue", "forceDodgeMethod", "getForceDodgeMethod", "ggDelay", "getGgDelay", "ggMessage", "getGgMessage", "glitchedLobbiesMethod", "getGlitchedLobbiesMethod", "lobbyMovement", "getLobbyMovement", "lookRand", "getLookRand", "lookSpeedHorizontal", "getLookSpeedHorizontal", "lookSpeedVertical", "getLookSpeedVertical", "maxCPS", "getMaxCPS", "maxDistanceAttack", "getMaxDistanceAttack", "maxDistanceLook", "getMaxDistanceLook", "minCPS", "getMinCPS", "modeSpecific", "getModeSpecific", "paperRequeue", "getPaperRequeue", "rqNoGame", "getRqNoGame", "sendAutoGG", "getSendAutoGG", "sendStartMessage", "getSendStartMessage", "sendWebhookDodge", "getSendWebhookDodge", "sendWebhookMessages", "getSendWebhookMessages", "sendWebhookStats", "getSendWebhookStats", "sessionStatsHUD", "getSessionStatsHUD", "startMessage", "getStartMessage", "startMessageDelay", "getStartMessageDelay", "strictDodging", "getStrictDodging", "throwAfterGames", "getThrowAfterGames", "webhookURL", "getWebhookURL", "9tbot"})
public final class Config
extends Vigilant {
    @Property(type=PropertyType.SELECTOR, name="Gamemode", category="General", description="Gamemode to bot.", options={"Sumo", "Boxing", "Classic", "OP", "Combo"})
    private final int currentBot;
    @Property(type=PropertyType.TEXT, name="API Key", category="General", description="API Key to use for Hypixel API. Not required, but if you have issues with stat checking, providing one may help.", placeholder="xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxx")
    @NotNull
    private String apiKey = "";
    @Property(type=PropertyType.SWITCH, name="Lobby Movement", category="General", description="Move around before and after the game.")
    private final boolean lobbyMovement;
    @Property(type=PropertyType.SWITCH, name="Disable Chat Messages", category="General", description="Disable any chat messages sent by the bot.")
    private final boolean disableChatMessages;
    @Property(type=PropertyType.NUMBER, name="Throw After", category="General", description="After the set number of games, lose games played. 0 = Disabled.", min=0, max=1000, increment=10)
    private final int throwAfterGames;
    @Property(type=PropertyType.SLIDER, name="Disconnect After (Games)", category="General", description="After the set number of games, disable the bot and disconnect. 0 = Disabled.", min=0, max=10000)
    private final int disconnectAfterGames;
    @Property(type=PropertyType.NUMBER, name="Disconnect After (Time)", category="General", description="After the set number of minutes, disable the bot and disconnect. 0 = Disabled", min=0, max=500, increment=30)
    private final int disconnectAfterMinutes;
    @Property(type=PropertyType.NUMBER, name="Minimum CPS", category="Combat", description="The minimum CPS that the bot will be clicking at.", min=6, max=15, increment=1)
    private final int minCPS;
    @Property(type=PropertyType.NUMBER, name="Maximum CPS", category="Combat", description="The maximum CPS that the bot will be clicking at.", min=9, max=18, increment=1)
    private final int maxCPS;
    @Property(type=PropertyType.NUMBER, name="Horizontal Look Speed", category="Combat", description="How fast the bot will look from side to side. Lower is more legitimate, but may be inaccurate when target teleports.", min=5, max=15, increment=1)
    private final int lookSpeedHorizontal;
    @Property(type=PropertyType.NUMBER, name="Vertical Look Speed", category="Combat", description="How fast the bot will look up and down. Lower is more legitimate, but may be inaccurate when target teleports.", min=1, max=15, increment=1)
    private final int lookSpeedVertical;
    @Property(type=PropertyType.DECIMAL_SLIDER, name="Look Randomization", category="Combat", description="How much jitter should the aim have.", minF=0.0f, maxF=2.0f)
    private final float lookRand;
    @Property(type=PropertyType.NUMBER, name="Max Look Distance", category="Combat", description="How close the opponent has to be before the bot starts tracking them.", min=120, max=180, increment=5)
    private final int maxDistanceLook;
    @Property(type=PropertyType.NUMBER, name="Max Attack Distance", category="Combat", description="How close the opponent has to be before the bot starts attacking them.", min=5, max=15, increment=1)
    private final int maxDistanceAttack;
    @Property(type=PropertyType.SWITCH, name="Enable AutoGG", category="AutoGG", description="Send a custom message on game end.")
    private final boolean sendAutoGG;
    @Property(type=PropertyType.TEXT, name="AutoGG Message", category="AutoGG", description="Message to send on game end.")
    @NotNull
    private final String ggMessage;
    @Property(type=PropertyType.NUMBER, name="AutoGG Delay", category="AutoGG", description="How long to wait after the game before sending the message.", min=50, max=1000, increment=50)
    private final int ggDelay;
    @Property(type=PropertyType.SWITCH, name="Game Start Message", category="AutoGG", description="Send a custom message on game start.")
    private final boolean sendStartMessage;
    @Property(type=PropertyType.TEXT, name="Start Message", category="AutoGG", description="Message to send on game start.")
    @NotNull
    private final String startMessage;
    @Property(type=PropertyType.NUMBER, name="Start Message Delay", category="AutoGG", description="How long to wait before the game before sending the message.", min=50, max=1000, increment=50)
    private final int startMessageDelay;
    @Property(type=PropertyType.NUMBER, name="Auto Requeue Delay", category="Auto Requeue", description="How long to wait after a game before queuing.", min=500, max=5000, increment=50)
    private final int autoRqDelay;
    @Property(type=PropertyType.NUMBER, name="Requeue After No Game", category="Auto Requeue", description="How long to wait before queuing if no game starts.", min=15, max=60, increment=5)
    private final int rqNoGame;
    @Property(type=PropertyType.SWITCH, name="Paper Requeue", category="Auto Requeue", description="Use the paper to requeue.")
    private final boolean paperRequeue;
    @Property(type=PropertyType.SWITCH, name="Fast Requeue", category="Auto Requeue", description="Requeue quickly.")
    private final boolean fastRequeue;
    @Property(type=PropertyType.SWITCH, name="Enable Queue Dodging", category="Queue Dodging", description="Whether or not the bot should dodge people based on stats.")
    private final boolean enableDodging;
    @Property(type=PropertyType.SLIDER, name="Dodge Wins", category="Queue Dodging", description="Wins threshold.", min=500, max=20000)
    private final int dodgeWins;
    @Property(type=PropertyType.NUMBER, name="Dodge WS", category="Queue Dodging", description="WS threshold.", min=5, max=100, increment=1)
    private final int dodgeWS;
    @Property(type=PropertyType.DECIMAL_SLIDER, name="Dodge W/L", category="Queue Dodging", description="W/L threshold.", minF=0.5f, maxF=15.0f)
    private final float dodgeWLR;
    @Property(type=PropertyType.SWITCH, name="Dodge Lost To", category="Queue Dodging", description="Dodge players you've lost to.")
    private final boolean dodgeLostTo;
    @Property(type=PropertyType.SWITCH, name="Dodge Nicks", category="Queue Dodging", description="Dodge Players who are nicked.")
    private final boolean dodgeNoStats;
    @Property(type=PropertyType.SWITCH, name="Minimum Wins", category="Queue Dodging", description="Dodge Fresh accounts.")
    private final boolean dodgeFreshAccounts;
    @Property(type=PropertyType.SWITCH, name="Mode Specific", category="Queue Dodging", description="Uses stats in the specific mode instead of overall stats, when dodging.")
    private final boolean modeSpecific;
    @Property(type=PropertyType.SWITCH, name="Force Dodge", category="Queue Dodging", description="If Hypixel prevents the bot from leaving (woah there, slow down!), it will use other means of dodging.")
    private final boolean strictDodging;
    @Property(type=PropertyType.SELECTOR, name="Force Dodge Method", category="Queue Dodging", description="Method to Force Dodge.", options={"Limbo", "Requeue", "Disconnect"})
    private final int forceDodgeMethod;
    @Property(type=PropertyType.SWITCH, name="Send Webhook Messages", category="Webhook", description="Whether or not the bot should send a discord webhook message after each game.")
    private final boolean sendWebhookMessages;
    @Property(type=PropertyType.TEXT, name="Discord Webhook URL", category="Webhook", description="The webhook URL to send messages to.")
    @NotNull
    private final String webhookURL;
    @Property(type=PropertyType.SWITCH, name="Send Queue Stats", category="Webhook", description="Should the bot send the stats of the player in the lobby to the webhook?")
    private final boolean sendWebhookStats;
    @Property(type=PropertyType.SWITCH, name="Send Dodge Alerts", category="Webhook", description="If enabled, the bot will send a webhook whenever it dodged a player/nick.")
    private final boolean sendWebhookDodge;
    @Property(type=PropertyType.SWITCH, name="Boxing Fish", category="Misc", description="Switch between the sword and the fish in boxing.")
    private final boolean boxingFish;
    @Property(type=PropertyType.SWITCH, name="Avoid Glitched Lobbies", category="Misc", description="Exit lobbies that will kick you on game start.")
    private final boolean dodgeGlitchedLobbies;
    @Property(type=PropertyType.SELECTOR, name="Exit Method", category="Misc", description="Method to exit glitched lobby.", options={"Lobby", "Limbo", "Requeue", "Disconnect"})
    private final int glitchedLobbiesMethod;
    @Property(type=PropertyType.SWITCH, name="Session Stats", category="HUD", description="Show a HUD with the current session stats")
    private final boolean sessionStatsHUD;
    @NotNull
    private final Map<Integer, BotBase> bots;

    public Config() {
        super(new File("./config/9tbot.toml"), null, null, (SortingBehavior)new ConfigSorter(), 6, null);
        this.lobbyMovement = true;
        this.minCPS = 10;
        this.maxCPS = 14;
        this.lookSpeedHorizontal = 10;
        this.lookSpeedVertical = 5;
        this.lookRand = 0.3f;
        this.maxDistanceLook = 300;
        this.maxDistanceAttack = 10;
        this.sendAutoGG = true;
        this.ggMessage = "gg";
        this.ggDelay = 100;
        this.startMessage = "GLHF!";
        this.startMessageDelay = 100;
        this.autoRqDelay = 2500;
        this.rqNoGame = 30;
        this.paperRequeue = true;
        this.fastRequeue = true;
        this.enableDodging = true;
        this.dodgeWins = 1000;
        this.dodgeWS = 15;
        this.dodgeWLR = 2.0f;
        this.dodgeLostTo = true;
        this.dodgeNoStats = true;
        this.dodgeFreshAccounts = true;
        this.modeSpecific = true;
        this.webhookURL = "";
        this.dodgeGlitchedLobbies = true;
        this.sessionStatsHUD = true;
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)0, (Object)new Sumo()), TuplesKt.to((Object)1, (Object)new Boxing()), TuplesKt.to((Object)2, (Object)new Classic()), TuplesKt.to((Object)3, (Object)new OP()), TuplesKt.to((Object)4, (Object)new Combo())};
        this.bots = MapsKt.mapOf((Pair[])pairArray);
        this.addDependency("webhookURL", "sendWebhookMessages");
        this.addDependency("ggMessage", "sendAutoGG");
        this.addDependency("ggDelay", "sendAutoGG");
        this.addDependency("startMessage", "sendStartMessage");
        this.addDependency("startMessageDelay", "sendStartMessage");
        this.addDependency("dodgeWins", "enableDodging");
        this.addDependency("dodgeWS", "enableDodging");
        this.addDependency("dodgeWLR", "enableDodging");
        this.addDependency("dodgeLostTo", "enableDodging");
        this.addDependency("dodgeNoStats", "enableDodging");
        this.addDependency("modeSpecific", "enableDodging");
        this.addDependency("forceDodgeMethod", "strictDodging");
        this.addDependency("glitchedLobbiesMethod", "dodgeGlitchedLobbies");
        this.registerListener("currentBot", arg_0 -> Config._init_$lambda-0(this, arg_0));
        this.initialize();
    }

    public final int getCurrentBot() {
        return this.currentBot;
    }

    @NotNull
    public final String getApiKey() {
        return this.apiKey;
    }

    public final void setApiKey(@NotNull String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"<set-?>");
        this.apiKey = string;
    }

    public final boolean getLobbyMovement() {
        return this.lobbyMovement;
    }

    public final boolean getDisableChatMessages() {
        return this.disableChatMessages;
    }

    public final int getThrowAfterGames() {
        return this.throwAfterGames;
    }

    public final int getDisconnectAfterGames() {
        return this.disconnectAfterGames;
    }

    public final int getDisconnectAfterMinutes() {
        return this.disconnectAfterMinutes;
    }

    public final int getMinCPS() {
        return this.minCPS;
    }

    public final int getMaxCPS() {
        return this.maxCPS;
    }

    public final int getLookSpeedHorizontal() {
        return this.lookSpeedHorizontal;
    }

    public final int getLookSpeedVertical() {
        return this.lookSpeedVertical;
    }

    public final float getLookRand() {
        return this.lookRand;
    }

    public final int getMaxDistanceLook() {
        return this.maxDistanceLook;
    }

    public final int getMaxDistanceAttack() {
        return this.maxDistanceAttack;
    }

    public final boolean getSendAutoGG() {
        return this.sendAutoGG;
    }

    @NotNull
    public final String getGgMessage() {
        return this.ggMessage;
    }

    public final int getGgDelay() {
        return this.ggDelay;
    }

    public final boolean getSendStartMessage() {
        return this.sendStartMessage;
    }

    @NotNull
    public final String getStartMessage() {
        return this.startMessage;
    }

    public final int getStartMessageDelay() {
        return this.startMessageDelay;
    }

    public final int getAutoRqDelay() {
        return this.autoRqDelay;
    }

    public final int getRqNoGame() {
        return this.rqNoGame;
    }

    public final boolean getPaperRequeue() {
        return this.paperRequeue;
    }

    public final boolean getFastRequeue() {
        return this.fastRequeue;
    }

    public final boolean getEnableDodging() {
        return this.enableDodging;
    }

    public final int getDodgeWins() {
        return this.dodgeWins;
    }

    public final int getDodgeWS() {
        return this.dodgeWS;
    }

    public final float getDodgeWLR() {
        return this.dodgeWLR;
    }

    public final boolean getDodgeLostTo() {
        return this.dodgeLostTo;
    }

    public final boolean getDodgeNoStats() {
        return this.dodgeNoStats;
    }

    public final boolean getDodgeFreshAccounts() {
        return this.dodgeFreshAccounts;
    }

    public final boolean getModeSpecific() {
        return this.modeSpecific;
    }

    public final boolean getStrictDodging() {
        return this.strictDodging;
    }

    public final int getForceDodgeMethod() {
        return this.forceDodgeMethod;
    }

    public final boolean getSendWebhookMessages() {
        return this.sendWebhookMessages;
    }

    @NotNull
    public final String getWebhookURL() {
        return this.webhookURL;
    }

    public final boolean getSendWebhookStats() {
        return this.sendWebhookStats;
    }

    public final boolean getSendWebhookDodge() {
        return this.sendWebhookDodge;
    }

    public final boolean getBoxingFish() {
        return this.boxingFish;
    }

    public final boolean getDodgeGlitchedLobbies() {
        return this.dodgeGlitchedLobbies;
    }

    public final int getGlitchedLobbiesMethod() {
        return this.glitchedLobbiesMethod;
    }

    public final boolean getSessionStatsHUD() {
        return this.sessionStatsHUD;
    }

    @NotNull
    public final Map<Integer, BotBase> getBots() {
        return this.bots;
    }

    private static final void _init_$lambda-0(Config this$0, int bot) {
        Intrinsics.checkNotNullParameter((Object)((Object)this$0), (String)"this$0");
        if (this$0.bots.keySet().contains(bot)) {
            BotBase botBase = this$0.bots.get(bot);
            Intrinsics.checkNotNull((Object)botBase);
            NineTBot.Companion.swapBot(botBase);
        }
    }
}

