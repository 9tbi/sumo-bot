/*
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonNull
 *  com.google.gson.JsonObject
 *  io.netty.channel.Channel
 *  io.netty.channel.ChannelHandler
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.channel.ChannelPipeline
 *  io.netty.channel.SimpleChannelInboundHandler
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.concurrent.ThreadsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.Regex
 *  kotlin.text.StringsKt
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.entity.EntityPlayerSP
 *  net.minecraft.client.gui.FontRenderer
 *  net.minecraft.client.gui.GuiMainMenu
 *  net.minecraft.client.gui.GuiMultiplayer
 *  net.minecraft.client.gui.GuiScreen
 *  net.minecraft.client.multiplayer.GuiConnecting
 *  net.minecraft.client.multiplayer.ServerData
 *  net.minecraft.client.network.NetHandlerPlayClient
 *  net.minecraft.entity.Entity
 *  net.minecraft.entity.player.EntityPlayer
 *  net.minecraft.entity.player.EnumPlayerModelParts
 *  net.minecraft.init.Blocks
 *  net.minecraft.network.NetworkManager
 *  net.minecraft.network.Packet
 *  net.minecraft.network.play.server.S19PacketEntityStatus
 *  net.minecraft.network.play.server.S3EPacketTeams
 *  net.minecraft.network.play.server.S45PacketTitle
 *  net.minecraft.util.EnumChatFormatting
 *  net.minecraft.world.World
 *  net.minecraftforge.client.event.ClientChatReceivedEvent
 *  net.minecraftforge.client.event.RenderGameOverlayEvent$Text
 *  net.minecraftforge.event.entity.EntityJoinWorldEvent
 *  net.minecraftforge.event.entity.player.AttackEntityEvent
 *  net.minecraftforge.fml.client.FMLClientHandler
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$ClientTickEvent
 *  net.minecraftforge.fml.common.network.FMLNetworkEvent$ClientConnectedToServerEvent
 *  net.minecraftforge.fml.common.network.FMLNetworkEvent$ClientDisconnectionFromServerEvent
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package ninetb.tbot.bot;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import ninetb.tbot.NineTBot;
import ninetb.tbot.bot.BotBase;
import ninetb.tbot.bot.Session;
import ninetb.tbot.bot.StateManager;
import ninetb.tbot.bot.player.Combat;
import ninetb.tbot.bot.player.Inventory;
import ninetb.tbot.bot.player.LobbyMovement;
import ninetb.tbot.bot.player.Mouse;
import ninetb.tbot.bot.player.Movement;
import ninetb.tbot.core.Config;
import ninetb.tbot.core.KeyBindings;
import ninetb.tbot.utils.ChatUtils;
import ninetb.tbot.utils.EntityUtils;
import ninetb.tbot.utils.HttpUtils;
import ninetb.tbot.utils.RandomUtils;
import ninetb.tbot.utils.TimeUtils;
import ninetb.tbot.utils.WebHook;
import ninetb.tbot.utils.WorldUtils;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.SimpleChannelInboundHandler;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Timer;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.multiplayer.GuiConnecting;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EnumPlayerModelParts;
import net.minecraft.init.Blocks;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S19PacketEntityStatus;
import net.minecraft.network.play.server.S3EPacketTeams;
import net.minecraft.network.play.server.S45PacketTitle;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.world.World;
import net.minecraftforge.client.event.ClientChatReceivedEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000\u00aa\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u0001:\u0001mB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010=\u001a\u00020>H\u0002J\b\u0010?\u001a\u00020>H\u0014J\b\u0010@\u001a\u00020>H\u0014J\b\u0010A\u001a\u00020>H\u0002J\b\u0010B\u001a\u00020>H\u0002J\b\u0010C\u001a\u00020>H\u0002J\b\u0010D\u001a\u00020\u0003H\u0016J\u0010\u0010E\u001a\u00020>2\u0006\u0010F\u001a\u00020\u0003H\u0002J\u0018\u0010G\u001a\u00020>2\u0006\u0010H\u001a\u00020I2\u0006\u0010F\u001a\u00020\u0003H\u0002J\u0012\u0010J\u001a\u00020>2\b\b\u0002\u0010K\u001a\u00020\tH\u0002J\b\u0010L\u001a\u00020>H\u0002J\b\u0010M\u001a\u00020>H\u0014J\u0010\u0010N\u001a\u00020>2\u0006\u0010O\u001a\u00020PH\u0007J\b\u0010Q\u001a\u00020>H\u0014J\u0010\u0010R\u001a\u00020>2\u0006\u0010O\u001a\u00020SH\u0007J\u0010\u0010T\u001a\u00020>2\u0006\u0010O\u001a\u00020UH\u0007J\u0010\u0010V\u001a\u00020>2\u0006\u0010O\u001a\u00020WH\u0007J\u0010\u0010X\u001a\u00020>2\u0006\u0010O\u001a\u00020YH\u0007J\b\u0010Z\u001a\u00020>H\u0014J\b\u0010[\u001a\u00020>H\u0014J\b\u0010\\\u001a\u00020>H\u0014J\b\u0010]\u001a\u00020>H\u0014J\u0010\u0010^\u001a\u00020>2\u0006\u0010O\u001a\u00020_H\u0007J\u0012\u0010`\u001a\u00020>2\n\u0010a\u001a\u0006\u0012\u0002\b\u00030bJ\u0010\u0010c\u001a\u00020>2\u0006\u0010O\u001a\u00020dH\u0007J\b\u0010e\u001a\u00020>H\u0014J\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eJ\b\u0010f\u001a\u00020>H\u0002J\b\u0010g\u001a\u00020>H\u0002J\b\u0010h\u001a\u00020>H\u0002J\u0010\u0010i\u001a\u00020>2\u0006\u0010F\u001a\u00020\u0003H\u0002J\u001c\u0010j\u001a\u00020>2\u0012\u0010k\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030%H\u0004J\u0006\u0010l\u001a\u00020>J\u0006\u0010<\u001a\u00020\tR\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\u0005X\u0084\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0018\u001a\n \u001a*\u0004\u0018\u00010\u00190\u0019X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u001f\u001a\u00020\u0005X\u0084\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\u000fR\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030%X\u0082\u0004\u00a2\u0006\u0002\n\u0000R*\u0010&\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030'j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`(X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001e\u0010)\u001a\u0012\u0012\u0004\u0012\u00020\u00030*j\b\u0012\u0004\u0012\u00020\u0003`+X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001e\u0010,\u001a\u0012\u0012\u0004\u0012\u00020\u00030*j\b\u0012\u0004\u0012\u00020\u0003`+X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001e\u0010-\u001a\u0012\u0012\u0004\u0012\u00020\u00030*j\b\u0012\u0004\u0012\u00020\u0003`+X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u0010\rR\u000e\u00101\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u00010#X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u00103\u001a\u000204X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u001a\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030%X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u00109\u001a\u00020\u0005X\u0084\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\r\"\u0004\b;\u0010\u000fR\u000e\u0010<\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006n"}, d2={"Lninetb/tbot/bot/BotBase;", "", "queueCommand", "", "quickRefresh", "", "(Ljava/lang/String;I)V", "attackedID", "calledFoundOpponent", "", "calledGameEnd", "combo", "getCombo", "()I", "setCombo", "(I)V", "forceKicking", "foundPlayer", "gottaCheckSkins", "hasLayerEnabled", "lastGameTime", "", "lastOpponentName", "lastTimeToggled", "mc", "Lnet/minecraft/client/Minecraft;", "kotlin.jvm.PlatformType", "getMc", "()Lnet/minecraft/client/Minecraft;", "opponent", "Lnet/minecraft/entity/player/EntityPlayer;", "opponentCombo", "getOpponentCombo", "setOpponentCombo", "opponentTimer", "Ljava/util/Timer;", "overallKeys", "", "playerCache", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "playersLost", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "playersQuit", "playersSent", "getQueueCommand", "()Ljava/lang/String;", "getQuickRefresh", "recievedCheck", "reconnectTimer", "sm", "Lninetb/tbot/bot/StateManager;", "getSm", "()Lninetb/tbot/bot/StateManager;", "statKeys", "ticksSinceGameStart", "ticksSinceHit", "getTicksSinceHit", "setTicksSinceHit", "toggled", "bakery", "", "beforeLeave", "beforeStart", "disconnect", "gameEnd", "gameStart", "getName", "handlePlayer", "player", "handleStats", "stats", "Lcom/google/gson/JsonObject;", "joinGame", "second", "leaveGame", "onAttack", "onAttackEntityEvent", "ev", "Lnet/minecraftforge/event/entity/player/AttackEntityEvent;", "onAttacked", "onChat", "Lnet/minecraftforge/client/event/ClientChatReceivedEvent;", "onClientTick", "Lnet/minecraftforge/fml/common/gameevent/TickEvent$ClientTickEvent;", "onConnect", "Lnet/minecraftforge/fml/common/network/FMLNetworkEvent$ClientConnectedToServerEvent;", "onDisconnect", "Lnet/minecraftforge/fml/common/network/FMLNetworkEvent$ClientDisconnectionFromServerEvent;", "onFoundOpponent", "onGameEnd", "onGameStart", "onJoinGame", "onJoinWorld", "Lnet/minecraftforge/event/entity/EntityJoinWorldEvent;", "onPacket", "packet", "Lnet/minecraft/network/Packet;", "onRender", "Lnet/minecraftforge/client/event/RenderGameOverlayEvent$Text;", "onTick", "reconnect", "registerPacketListener", "resetVars", "sendDodgeWebhook", "setStatKeys", "keys", "toggle", "PacketReader", "9tbot"})
public class BotBase {
    @NotNull
    private final String queueCommand;
    private final int quickRefresh;
    @NotNull
    private final StateManager sm;
    private final Minecraft mc;
    private boolean toggled;
    private int attackedID;
    @NotNull
    private Map<String, String> statKeys;
    @NotNull
    private final Map<String, String> overallKeys;
    @NotNull
    private HashMap<String, String> playerCache;
    @NotNull
    private ArrayList<String> playersSent;
    @NotNull
    private ArrayList<String> playersQuit;
    @NotNull
    private ArrayList<String> playersLost;
    @Nullable
    private EntityPlayer opponent;
    @Nullable
    private Timer opponentTimer;
    private boolean calledFoundOpponent;
    private int combo;
    private int opponentCombo;
    private int ticksSinceHit;
    @Nullable
    private Timer reconnectTimer;
    private int ticksSinceGameStart;
    @NotNull
    private String lastOpponentName;
    private long lastGameTime;
    private boolean calledGameEnd;
    private boolean forceKicking;
    private boolean foundPlayer;
    private boolean recievedCheck;
    private long lastTimeToggled;
    private boolean hasLayerEnabled;
    private boolean gottaCheckSkins;

    public BotBase(@NotNull String queueCommand, int quickRefresh) {
        Intrinsics.checkNotNullParameter((Object)queueCommand, (String)"queueCommand");
        this.queueCommand = queueCommand;
        this.quickRefresh = quickRefresh;
        this.sm = StateManager.INSTANCE;
        this.mc = Minecraft.func_71410_x();
        this.attackedID = -1;
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"wins", (Object)""), TuplesKt.to((Object)"losses", (Object)""), TuplesKt.to((Object)"ws", (Object)"")};
        this.statKeys = MapsKt.mapOf((Pair[])pairArray);
        pairArray = new Pair[]{TuplesKt.to((Object)"wins", (Object)"player.stats.Duels.wins"), TuplesKt.to((Object)"losses", (Object)"player.stats.Duels.losses"), TuplesKt.to((Object)"ws", (Object)"player.stats.Duels.duels_duels_win_streak")};
        this.overallKeys = MapsKt.mapOf((Pair[])pairArray);
        this.playerCache = new HashMap();
        this.playersSent = new ArrayList();
        this.playersQuit = new ArrayList();
        this.playersLost = new ArrayList();
        this.lastOpponentName = "";
    }

    public /* synthetic */ BotBase(String string, int n, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 2) != 0) {
            n = 10000;
        }
        this(string, n);
    }

    @NotNull
    public final String getQueueCommand() {
        return this.queueCommand;
    }

    public final int getQuickRefresh() {
        return this.quickRefresh;
    }

    @NotNull
    protected final StateManager getSm() {
        return this.sm;
    }

    protected final Minecraft getMc() {
        return this.mc;
    }

    public final boolean toggled() {
        return this.toggled;
    }

    public final void toggle() {
        this.toggled = !this.toggled;
    }

    protected final int getCombo() {
        return this.combo;
    }

    protected final void setCombo(int n) {
        this.combo = n;
    }

    protected final int getOpponentCombo() {
        return this.opponentCombo;
    }

    protected final void setOpponentCombo(int n) {
        this.opponentCombo = n;
    }

    protected final int getTicksSinceHit() {
        return this.ticksSinceHit;
    }

    protected final void setTicksSinceHit(int n) {
        this.ticksSinceHit = n;
    }

    @Nullable
    public final EntityPlayer opponent() {
        return this.opponent;
    }

    @NotNull
    public String getName() {
        return "Base";
    }

    protected void onAttack() {
    }

    protected void onAttacked() {
    }

    protected void onGameStart() {
    }

    protected void onGameEnd() {
    }

    protected void onJoinGame() {
    }

    protected void beforeStart() {
    }

    protected void beforeLeave() {
    }

    protected void onFoundOpponent() {
    }

    protected void onTick() {
    }

    protected final void setStatKeys(@NotNull Map<String, String> keys) {
        Intrinsics.checkNotNullParameter(keys, (String)"keys");
        this.statKeys = keys;
    }

    public final void onPacket(@NotNull Packet<?> packet) {
        Intrinsics.checkNotNullParameter(packet, (String)"packet");
        if (this.toggled) {
            Packet<?> packet2 = packet;
            if (packet2 instanceof S19PacketEntityStatus) {
                Entity entity;
                if (((S19PacketEntityStatus)packet).func_149160_c() == 2 && (entity = ((S19PacketEntityStatus)packet).func_149161_a((World)this.mc.field_71441_e)) != null) {
                    if (entity.func_145782_y() == this.attackedID) {
                        this.attackedID = -1;
                        this.onAttack();
                        int n = this.combo;
                        this.combo = n + 1;
                        this.opponentCombo = 0;
                        this.ticksSinceHit = 0;
                    } else if (this.mc.field_71439_g != null && entity.func_145782_y() == this.mc.field_71439_g.func_145782_y()) {
                        this.onAttacked();
                        this.combo = 0;
                        int n = this.opponentCombo;
                        this.opponentCombo = n + 1;
                    }
                }
            } else if (packet2 instanceof S3EPacketTeams) {
                if (((S3EPacketTeams)packet).func_149307_h() == 3 && Intrinsics.areEqual((Object)((S3EPacketTeams)packet).func_149312_c(), (Object)"\u00a77\u00a7k")) {
                    Collection players = ((S3EPacketTeams)packet).func_149310_g();
                    for (String player : players) {
                        if (this.playersQuit.contains(player)) {
                            this.playersQuit.remove(player);
                        }
                        TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(this, player){
                            final /* synthetic */ BotBase this$0;
                            final /* synthetic */ String $player;
                            {
                                this.this$0 = $receiver;
                                this.$player = $player;
                                super(0);
                            }

                            public final void invoke() {
                                String string = this.$player;
                                Intrinsics.checkNotNullExpressionValue((Object)string, (String)"player");
                                BotBase.access$handlePlayer(this.this$0, string);
                            }
                        }), 1500);
                    }
                } else if (((S3EPacketTeams)packet).func_149307_h() == 4 && Intrinsics.areEqual((Object)((S3EPacketTeams)packet).func_149312_c(), (Object)"\u00a77\u00a7k")) {
                    Collection players = ((S3EPacketTeams)packet).func_149310_g();
                    for (String player : players) {
                        this.playersQuit.add(player);
                    }
                }
            } else if (packet2 instanceof S45PacketTitle && this.mc.field_71441_e != null) {
                TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(packet, this){
                    final /* synthetic */ Packet<?> $packet;
                    final /* synthetic */ BotBase this$0;
                    {
                        this.$packet = $packet;
                        this.this$0 = $receiver;
                        super(0);
                    }

                    /*
                     * Unable to fully structure code
                     * Could not resolve type clashes
                     */
                    public final void invoke() {
                        block15: {
                            block16: {
                                if (((S45PacketTitle)this.$packet).func_179805_b() == null) break block15;
                                var2_1 = ((S45PacketTitle)this.$packet).func_179805_b().func_150260_c();
                                Intrinsics.checkNotNullExpressionValue((Object)var2_1, (String)"packet.message.unformattedText");
                                var3_2 = var2_1.toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue((Object)var3_2, (String)"this as java.lang.String).toLowerCase(Locale.ROOT)");
                                unformatted = var3_2;
                                if (!StringsKt.contains$default((CharSequence)unformatted, (CharSequence)"won the duel!", (boolean)false, (int)2, null) || this.this$0.getMc().field_71439_g == null) break block16;
                                winner = "";
                                loser = "";
                                iWon = false;
                                BotBase.access$setLastGameTime$p(this.this$0, System.currentTimeMillis());
                                var6_5 = ((S45PacketTitle)this.$packet).func_179805_b().func_150260_c();
                                Intrinsics.checkNotNullExpressionValue((Object)var6_5, (String)"packet.message.unformattedText");
                                v0 = ChatUtils.INSTANCE.removeFormatting((String)var6_5);
                                var6_5 = new String[]{"won"};
                                p = StringsKt.trim((CharSequence)((String)StringsKt.split$default((CharSequence)v0, (String[])var6_5, (boolean)false, (int)0, (int)6, null).get(0))).toString();
                                v1 = unformatted;
                                var7_7 = StateManager.INSTANCE.getUsername().toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue((Object)var7_7, (String)"this as java.lang.String).toLowerCase(Locale.ROOT)");
                                if (StringsKt.contains$default((CharSequence)v1, (CharSequence)var7_7, (boolean)false, (int)2, null)) ** GOTO lbl-1000
                                v2 = unformatted;
                                var6_5 = this.this$0.getMc().field_71439_g.getDisplayNameString();
                                Intrinsics.checkNotNullExpressionValue((Object)var6_5, (String)"mc.thePlayer.displayNameString");
                                var7_7 = var6_5.toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue((Object)var7_7, (String)"this as java.lang.String).toLowerCase(Locale.ROOT)");
                                if (StringsKt.contains$default((CharSequence)v2, (CharSequence)var7_7, (boolean)false, (int)2, null)) ** GOTO lbl-1000
                                var7_7 = BotBase.access$getLastOpponentName$p(this.this$0).toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue((Object)var7_7, (String)"this as java.lang.String).toLowerCase(Locale.ROOT)");
                                v3 = var7_7;
                                var7_7 = p.toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue((Object)var7_7, (String)"this as java.lang.String).toLowerCase(Locale.ROOT)");
                                if (!Intrinsics.areEqual((Object)v3, (Object)var7_7)) lbl-1000:
                                // 3 sources

                                {
                                    var6_5 = Session.INSTANCE;
                                    var7_8 = var6_5.getWins();
                                    var6_5.setWins(var7_8 + 1);
                                    if (!Intrinsics.areEqual((Object)this.this$0.getMc().field_71439_g.getDisplayNameString(), (Object)StateManager.INSTANCE.getUsername())) {
                                        winner = StateManager.INSTANCE.getUsername() + " (" + this.this$0.getMc().field_71439_g.getDisplayNameString() + ')';
                                    } else {
                                        var6_5 = this.this$0.getMc().field_71439_g.getDisplayNameString();
                                        Intrinsics.checkNotNullExpressionValue((Object)var6_5, (String)"mc.thePlayer.displayNameString");
                                        winner = var6_5;
                                    }
                                    loser = BotBase.access$getLastOpponentName$p(this.this$0);
                                    iWon = true;
                                } else {
                                    var6_5 = Session.INSTANCE;
                                    var7_8 = var6_5.getLosses();
                                    var6_5.setLosses(var7_8 + 1);
                                    ChatUtils.INSTANCE.info("Adding " + p + " to the list of players to dodge...");
                                    BotBase.access$getPlayersLost$p(this.this$0).add(p);
                                    winner = p;
                                    if (!Intrinsics.areEqual((Object)this.this$0.getMc().field_71439_g.getDisplayNameString(), (Object)StateManager.INSTANCE.getUsername())) {
                                        loser = StateManager.INSTANCE.getUsername() + " (" + this.this$0.getMc().field_71439_g.getDisplayNameString() + ')';
                                    } else {
                                        var6_5 = this.this$0.getMc().field_71439_g.getDisplayNameString();
                                        Intrinsics.checkNotNullExpressionValue((Object)var6_5, (String)"mc.thePlayer.displayNameString");
                                        loser = var6_5;
                                    }
                                    iWon = false;
                                }
                                if (!iWon) {
                                    TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>((Object)this.this$0){

                                        public final void invoke() {
                                            onPacket.2.access$invoke$joinGame((BotBase)onPacket.1.access$getReceiver$p(this));
                                        }

                                        public static final /* synthetic */ Object access$getReceiver$p(onPacket.1 $this) {
                                            return $this.receiver;
                                        }
                                    }), RandomUtils.INSTANCE.randomIntInRange(1000, 2000));
                                }
                                v4 = NineTBot.Companion.getConfig();
                                if ((v4 == null ? 0 : (var7_8 = v4.getDisconnectAfterGames())) > 0) {
                                    v5 = Session.INSTANCE.getWins() + Session.INSTANCE.getLosses();
                                    v6 = NineTBot.Companion.getConfig();
                                    v7 = v6 == null ? null : Integer.valueOf(v6.getDisconnectAfterGames());
                                    Intrinsics.checkNotNull((Object)v7);
                                    if (v5 >= v7) {
                                        v8 = NineTBot.Companion.getConfig();
                                        ChatUtils.INSTANCE.info("Played " + (v8 == null ? null : Integer.valueOf(v8.getDisconnectAfterGames())) + " games, disconnecting...");
                                        TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(this.this$0){
                                            final /* synthetic */ BotBase this$0;
                                            {
                                                this.this$0 = $receiver;
                                                super(0);
                                            }

                                            public final void invoke() {
                                                ChatUtils.INSTANCE.sendAsPlayer("/l duels");
                                                this.this$0.toggle();
                                                TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(this.this$0){
                                                    final /* synthetic */ BotBase this$0;
                                                    {
                                                        this.this$0 = $receiver;
                                                        super(0);
                                                    }

                                                    public final void invoke() {
                                                        BotBase.access$disconnect(this.this$0);
                                                    }
                                                }), RandomUtils.INSTANCE.randomIntInRange(2300, 5000));
                                            }
                                        }), RandomUtils.INSTANCE.randomIntInRange(900, 1700));
                                    }
                                }
                                v9 = NineTBot.Companion.getConfig();
                                if ((v9 == null ? 0 : (var7_8 = v9.getDisconnectAfterMinutes())) > 0) {
                                    v10 = System.currentTimeMillis() - Session.INSTANCE.getStartTime();
                                    v11 = NineTBot.Companion.getConfig();
                                    v12 = v11 == null ? null : Integer.valueOf(v11.getDisconnectAfterMinutes());
                                    Intrinsics.checkNotNull((Object)v12);
                                    if (v10 >= (long)(v12 * 60 * 1000)) {
                                        v13 = NineTBot.Companion.getConfig();
                                        ChatUtils.INSTANCE.info("Played for " + (v13 == null ? null : Integer.valueOf(v13.getDisconnectAfterMinutes())) + " minutes, disconnecting...");
                                        TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(this.this$0){
                                            final /* synthetic */ BotBase this$0;
                                            {
                                                this.this$0 = $receiver;
                                                super(0);
                                            }

                                            public final void invoke() {
                                                ChatUtils.INSTANCE.sendAsPlayer("/l duels");
                                                this.this$0.toggle();
                                                TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(this.this$0){
                                                    final /* synthetic */ BotBase this$0;
                                                    {
                                                        this.this$0 = $receiver;
                                                        super(0);
                                                    }

                                                    public final void invoke() {
                                                        BotBase.access$disconnect(this.this$0);
                                                    }
                                                }), RandomUtils.INSTANCE.randomIntInRange(2300, 5000));
                                            }
                                        }), RandomUtils.INSTANCE.randomIntInRange(900, 1700));
                                    }
                                }
                                v14 = NineTBot.Companion.getConfig();
                                if (v14 == null ? false : v14.getSendWebhookMessages() == true) {
                                    v15 = NineTBot.Companion.getConfig();
                                    if (!Intrinsics.areEqual((Object)(v15 == null ? null : v15.getWebhookURL()), (Object)"")) {
                                        opponentName = iWon != false ? loser : winner;
                                        faceUrl = BotBase.access$getPlayerCache$p(this.this$0).containsKey(opponentName) != false ? Intrinsics.stringPlus((String)"https://crafatar.com/avatars/", BotBase.access$getPlayerCache$p(this.this$0).get(opponentName)) : "";
                                        duration = onPacket.2.invoke$calcUptime(StateManager.INSTANCE.getLastGameDuration());
                                        var10_11 = new Map[3];
                                        var11_12 = new Pair[]{TuplesKt.to((Object)"name", (Object)"Winner"), TuplesKt.to((Object)"value", (Object)('`' + (String)winner + '`')), TuplesKt.to((Object)"inline", (Object)"true")};
                                        var10_11[0] = MapsKt.mapOf((Pair[])var11_12);
                                        var11_12 = new Pair[]{TuplesKt.to((Object)"name", (Object)"Loser"), TuplesKt.to((Object)"value", (Object)('`' + (String)loser + '`')), TuplesKt.to((Object)"inline", (Object)"true")};
                                        var10_11[1] = MapsKt.mapOf((Pair[])var11_12);
                                        var11_12 = new Pair[]{TuplesKt.to((Object)"name", (Object)"Uptime"), TuplesKt.to((Object)"value", (Object)('`' + onPacket.2.invoke$calcUptime(System.currentTimeMillis() - Session.INSTANCE.getStartTime()) + '`')), TuplesKt.to((Object)"inline", (Object)"false")};
                                        var10_11[2] = MapsKt.mapOf((Pair[])var11_12);
                                        fields = WebHook.INSTANCE.buildFields(CollectionsKt.arrayListOf((Object[])var10_11));
                                        author = WebHook.INSTANCE.buildAuthor(Intrinsics.stringPlus((String)"9tbot - ", (Object)this.this$0.getName()), "");
                                        footer = WebHook.INSTANCE.buildFooter(ChatUtils.INSTANCE.removeFormatting(Session.INSTANCE.getSession()), "");
                                        thumbnail = WebHook.INSTANCE.buildThumbnail(faceUrl);
                                        v16 = NineTBot.Companion.getConfig();
                                        v17 /* !! */  = v16 == null ? null : v16.getWebhookURL();
                                        Intrinsics.checkNotNull((Object)v17 /* !! */ );
                                        WebHook.INSTANCE.sendEmbed(v17 /* !! */ , WebHook.INSTANCE.buildEmbed((iWon != false ? ":crown:" : ":skull:") + ' ' + (iWon != false ? "Win" : "Loss") + '!', "Game Duration: `" + duration + '`', fields, footer, author, thumbnail, iWon != false ? 6745482 : 0xED6D66));
                                    } else {
                                        ChatUtils.INSTANCE.error("Webhook URL hasn't been set!");
                                    }
                                }
                                break block15;
                            }
                            if (StringsKt.contains$default((CharSequence)unformatted, (CharSequence)"draw!", (boolean)false, (int)2, null) && this.this$0.getMc().field_71439_g != null) {
                                v18 = BotBase.access$getOpponent$p(this.this$0);
                                Intrinsics.checkNotNull((Object)v18);
                                p = v18.getDisplayNameString();
                                ChatUtils.INSTANCE.info("Adding " + p + " to the list of players to dodge...");
                                BotBase.access$getPlayersLost$p(this.this$0).add(p);
                                TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>((Object)this.this$0){

                                    public final void invoke() {
                                        onPacket.2.access$invoke$joinGame-0((BotBase)onPacket.4.access$getReceiver$p(this));
                                    }

                                    public static final /* synthetic */ Object access$getReceiver$p(onPacket.4 $this) {
                                        return $this.receiver;
                                    }
                                }), RandomUtils.INSTANCE.randomIntInRange(1000, 2000));
                            }
                        }
                    }

                    private static final /* synthetic */ void invoke$joinGame(BotBase $this$invoke_u24joinGame) {
                        BotBase.joinGame$default($this$invoke_u24joinGame, false, 1, null);
                    }

                    private static final String invoke$calcUptime(long format) {
                        long uptime = format;
                        long runoff = uptime / (long)1000;
                        String output = "";
                        boolean hasWeeks = false;
                        boolean hasDays = false;
                        boolean hasHours = false;
                        boolean hasMinutes = false;
                        if (runoff >= 604800L) {
                            long weeks = (runoff - runoff % (long)604800) / (long)604800;
                            output = output + weeks + ':';
                            runoff -= weeks * (long)604800;
                            hasWeeks = true;
                        }
                        if (runoff >= 86400L || hasWeeks) {
                            long days = (runoff - runoff % (long)86400) / (long)86400;
                            output = hasWeeks ? output + StringsKt.padStart((String)String.valueOf(days), (int)2, (char)'0') + ':' : output + days + ':';
                            runoff -= days * (long)86400;
                            hasDays = true;
                        }
                        if (runoff >= 3600L || hasDays) {
                            long hours = (runoff - runoff % (long)3600) / (long)3600;
                            output = hasDays ? output + StringsKt.padStart((String)String.valueOf(hours), (int)2, (char)'0') + ':' : output + hours + ':';
                            runoff -= hours * (long)3600;
                            hasHours = true;
                        }
                        if (runoff >= 60L || hasHours) {
                            long minutes = (runoff - runoff % (long)60) / (long)60;
                            output = hasHours ? output + StringsKt.padStart((String)String.valueOf(minutes), (int)2, (char)'0') + ':' : output + minutes + ':';
                            runoff -= minutes * (long)60;
                            hasMinutes = true;
                        }
                        output = hasMinutes ? Intrinsics.stringPlus((String)output, (Object)StringsKt.padStart((String)String.valueOf(runoff), (int)2, (char)'0')) : output + "0:" + StringsKt.padStart((String)String.valueOf(runoff), (int)2, (char)'0');
                        return output;
                    }

                    private static final /* synthetic */ void invoke$joinGame-0(BotBase $this$invoke_u24joinGame_u2d0) {
                        BotBase.joinGame$default($this$invoke_u24joinGame_u2d0, false, 1, null);
                    }

                    public static final /* synthetic */ void access$invoke$joinGame(BotBase $receiver) {
                        onPacket.2.invoke$joinGame($receiver);
                    }

                    public static final /* synthetic */ void access$invoke$joinGame-0(BotBase $receiver) {
                        onPacket.2.invoke$joinGame-0($receiver);
                    }
                }), 1000);
            }
        }
    }

    @SubscribeEvent
    public final void onAttackEntityEvent(@NotNull AttackEntityEvent ev) {
        Intrinsics.checkNotNullParameter((Object)ev, (String)"ev");
        if (this.toggled() && Intrinsics.areEqual((Object)ev.entity, (Object)this.mc.field_71439_g)) {
            this.attackedID = ev.target.func_145782_y();
        }
    }

    @SubscribeEvent
    public final void onClientTick(@NotNull TickEvent.ClientTickEvent ev) {
        Intrinsics.checkNotNullParameter((Object)ev, (String)"ev");
        this.registerPacketListener();
        if (this.toggled) {
            int n;
            this.onTick();
            if (StateManager.INSTANCE.getState() != StateManager.States.PLAYING) {
                int n2;
                n = this.ticksSinceGameStart;
                this.ticksSinceGameStart = n + 1;
                Config config = NineTBot.Companion.getConfig();
                if (this.ticksSinceGameStart / 20 > (config == null ? 30 : (n2 = config.getRqNoGame()))) {
                    this.ticksSinceGameStart = 0;
                    BotBase.joinGame$default(this, false, 1, null);
                }
            } else {
                this.ticksSinceGameStart = 0;
            }
            if (this.mc.field_71439_g != null && this.opponent != null) {
                n = this.ticksSinceHit;
                this.ticksSinceHit = n + 1;
                float distance = EntityUtils.INSTANCE.getDistanceNoY((EntityPlayer)this.mc.field_71439_g, (Entity)this.opponent);
                if (distance > 5.0f && this.combo != 0) {
                    String plural = this.combo != 1 ? "s" : "";
                    ChatUtils.INSTANCE.info("Combo Ended (" + this.combo + " Hit" + plural + ')');
                    this.combo = 0;
                    this.opponentCombo = 0;
                }
            }
        }
        if (KeyBindings.INSTANCE.getToggleBotKeyBinding().func_151468_f()) {
            this.toggle();
            ChatUtils.INSTANCE.info("9tbot is now " + (this.toggled() ? EnumChatFormatting.GREEN + "Enabled" : EnumChatFormatting.RED + "Disabled") + '!');
            if (this.toggled()) {
                ChatUtils.INSTANCE.info("Current Bot: " + EnumChatFormatting.AQUA + this.getName());
                BotBase.joinGame$default(this, false, 1, null);
                if (Session.INSTANCE.getStartTime() == 0L) {
                    Session.INSTANCE.setStartTime(System.currentTimeMillis());
                }
                if (this.lastTimeToggled != 0L && Session.INSTANCE.getStartTime() != System.currentTimeMillis()) {
                    Session session = Session.INSTANCE;
                    session.setStartTime(session.getStartTime() + (System.currentTimeMillis() - this.lastTimeToggled));
                    this.lastGameTime += System.currentTimeMillis() - this.lastTimeToggled;
                }
            } else {
                this.lastTimeToggled = System.currentTimeMillis();
            }
        }
    }

    @SubscribeEvent
    public final void onRender(@NotNull RenderGameOverlayEvent.Text ev) {
        Intrinsics.checkNotNullParameter((Object)ev, (String)"ev");
        FontRenderer fr = this.mc.field_71466_p;
        int height = fr.field_78288_b;
        long cfr_ignored_0 = System.currentTimeMillis() - Session.INSTANCE.getStartTime();
        if (this.toggled()) {
            fr.func_175063_a(EnumChatFormatting.AQUA + "Krypt" + EnumChatFormatting.RED + "Bot " + EnumChatFormatting.GRAY + this.getName(), 5.0f, 5.0f, 0xFFFFFF);
        }
        if (this.toggled()) {
            Config config = NineTBot.Companion.getConfig();
            if (config == null ? false : config.getSessionStatsHUD()) {
                DecimalFormat df = new DecimalFormat("#.##");
                df.setRoundingMode(RoundingMode.DOWN);
                String ratio = df.format(Float.valueOf((float)Session.INSTANCE.getWins() / (Session.INSTANCE.getLosses() == 0 ? 1.0f : (float)Session.INSTANCE.getLosses())));
                float hoursTotal = (float)(this.lastGameTime - Session.INSTANCE.getStartTime()) / (float)3600000;
                DecimalFormat df2 = new DecimalFormat("#.#");
                df2.setRoundingMode(RoundingMode.DOWN);
                String winsPerHour = df2.format(Float.valueOf(Math.abs((float)Session.INSTANCE.getWins() / hoursTotal)));
                fr.func_175063_a("Wins: " + EnumChatFormatting.DARK_GREEN + Session.INSTANCE.getWins() + " (" + winsPerHour + "/h)", 5.0f, 5.0f + (float)((height + 2) * 1), 0xFFFFFF);
                fr.func_175063_a("Losses: " + EnumChatFormatting.DARK_RED + Session.INSTANCE.getLosses(), 5.0f, 5.0f + (float)((height + 2) * 2), 0xFFFFFF);
                fr.func_175063_a("WLR: " + EnumChatFormatting.DARK_BLUE + ratio, 5.0f, 5.0f + (float)((height + 2) * 3), 0xFFFFFF);
                fr.func_175063_a("Uptime: " + EnumChatFormatting.DARK_GRAY + BotBase.onRender$calcUptime(), 5.0f, 5.0f + (float)((height + 2) * 4), 0xFFFFFF);
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    @SubscribeEvent
    public final void onChat(@NotNull ClientChatReceivedEvent ev) {
        block20: {
            block22: {
                block21: {
                    Intrinsics.checkNotNullParameter((Object)ev, (String)"ev");
                    unformatted = ev.message.func_150260_c();
                    if (!this.toggled() || this.mc.field_71439_g == null) break block20;
                    Intrinsics.checkNotNullExpressionValue((Object)unformatted, (String)"unformatted");
                    if (!StringsKt.startsWith$default((String)unformatted, (String)"The game starts in 2 seconds!", (boolean)false, (int)2, null)) break block21;
                    if (this.foundPlayer) ** GOTO lbl-1000
                    v0 = NineTBot.Companion.getConfig();
                    if ((v0 == null ? false : v0.getDodgeNoStats() == true) && StateManager.INSTANCE.getState() != StateManager.States.PLAYING) {
                        ChatUtils.INSTANCE.info("Opponent is Nicked! Dodging...");
                        this.leaveGame();
                        this.sendDodgeWebhook("");
                        TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>((Object)this){

                            public final void invoke() {
                                BotBase.access$onChat$joinGame((BotBase)onChat.1.access$getReceiver$p(this));
                            }

                            public static final /* synthetic */ Object access$getReceiver$p(onChat.1 $this) {
                                return $this.receiver;
                            }
                        }), RandomUtils.INSTANCE.randomIntInRange(4000, 6000));
                    } else if (!this.foundPlayer) {
                        ChatUtils.INSTANCE.info("Opponent is Nicked!");
                    }
                    break block22;
                }
                if (StringsKt.startsWith$default((String)unformatted, (String)"The game starts in 1 second!", (boolean)false, (int)2, null)) {
                    this.beforeStart();
                }
            }
            if (StringsKt.startsWith$default((String)unformatted, (String)"Are you sure? Type /lobby again", (boolean)false, (int)2, null)) {
                this.leaveGame();
            }
            if (new Regex("^\\s*Opponent:\\s*(.+)\\s*$").matches(var3_3 = (CharSequence)unformatted)) {
                this.gameStart();
            }
            if (new Regex("^ +(?:UHC|SkyWars|Bridge|Sumo|Classic|OP|MegaWalls|Bow|NoDebuff|Blitz|Combo|Bow Spleef) (?:Duel|Doubles|3v3|4v4|Teams|Deathmatch|2v2v2v2|3v3v3v3)? ?- \\d+:\\d+$").matches(var3_3 = (CharSequence)unformatted) && !this.calledGameEnd) {
                this.calledGameEnd = true;
                this.gameEnd();
            }
            var4_4 = unformatted.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)var4_4, (String)"this as java.lang.String).toLowerCase(Locale.ROOT)");
            if (StringsKt.contains$default((CharSequence)var4_4, (CharSequence)"something went wrong trying", (boolean)false, (int)2, null)) ** GOTO lbl-1000
            var4_4 = unformatted.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)var4_4, (String)"this as java.lang.String).toLowerCase(Locale.ROOT)");
            if (StringsKt.contains$default((CharSequence)var4_4, (CharSequence)"please don't spam the command", (boolean)false, (int)2, null)) lbl-1000:
            // 2 sources

            {
                TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>((Object)this){

                    public final void invoke() {
                        BotBase.access$onChat$joinGame-0((BotBase)onChat.2.access$getReceiver$p(this));
                    }

                    public static final /* synthetic */ Object access$getReceiver$p(onChat.2 $this) {
                        return $this.receiver;
                    }
                }), RandomUtils.INSTANCE.randomIntInRange(6000, 8000));
            } else if (StringsKt.contains$default((CharSequence)unformatted, (CharSequence)"A disconnect occurred in your connection, so you were put", (boolean)false, (int)2, null)) {
                Movement.INSTANCE.clearAll();
                Mouse.INSTANCE.stopLeftAC();
                TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>((Object)this){

                    public final void invoke() {
                        BotBase.access$onChat$joinGame-1((BotBase)onChat.3.access$getReceiver$p(this));
                    }

                    public static final /* synthetic */ Object access$getReceiver$p(onChat.3 $this) {
                        return $this.receiver;
                    }
                }), RandomUtils.INSTANCE.randomIntInRange(6000, 8000));
            }
            if ((StringsKt.startsWith$default((String)unformatted, (String)"Unknown command. Type \"/help\" for help.", (boolean)false, (int)2, null) || StringsKt.startsWith$default((String)unformatted, (String)"A kick occurred in your connection, so you", (boolean)false, (int)2, null) || StringsKt.startsWith$default((String)unformatted, (String)"disconnect.spam", (boolean)false, (int)2, null)) && this.forceKicking) {
                ev.setCanceled(true);
                if (StringsKt.startsWith$default((String)unformatted, (String)"disconnect.spam", (boolean)false, (int)2, null)) {
                    ChatUtils.INSTANCE.info("Force Dodged! (Limbo)");
                    this.forceKicking = false;
                }
            }
            if (StringsKt.contains$default((CharSequence)unformatted, (CharSequence)"Woah there, slow down!", (boolean)false, (int)2, null)) {
                v1 = NineTBot.Companion.getConfig();
                if ((v1 == null ? false : v1.getStrictDodging() == true) && StateManager.INSTANCE.getState() != StateManager.States.PLAYING) {
                    ChatUtils.INSTANCE.info("Force Dodging...");
                    v2 = NineTBot.Companion.getConfig();
                    v3 = option = v2 == null ? null : Integer.valueOf(v2.getForceDodgeMethod());
                    var4_5 = 0;
                    if (v3 != null && v3 == 0) {
                        this.forceKicking = true;
                        delay = 0;
                        var5_6 = 0;
                        while (var5_6 < 21) {
                            i = var5_6++;
                            if (!this.forceKicking) continue;
                            TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(this){
                                final /* synthetic */ BotBase this$0;
                                {
                                    this.this$0 = $receiver;
                                    super(0);
                                }

                                public final void invoke() {
                                    if (BotBase.access$getForceKicking$p(this.this$0)) {
                                        ChatUtils.INSTANCE.sendAsPlayer("/");
                                    }
                                }
                            }), delay += RandomUtils.INSTANCE.randomIntInRange(50, 100));
                        }
                    } else {
                        v4 = option;
                        var4_5 = 1;
                        if (v4 != null && v4 == var4_5) {
                            ChatUtils.INSTANCE.sendAsPlayer(this.queueCommand);
                            ChatUtils.INSTANCE.info("Force Dodged! (Requeue)");
                        } else {
                            v5 = option;
                            var4_5 = 2;
                            if (v5 != null && v5 == var4_5) {
                                ChatUtils.INSTANCE.info("Force Dodged! (Disconnect)");
                                TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>((Object)this){

                                    public final void invoke() {
                                        BotBase.access$disconnect((BotBase)this.receiver);
                                    }
                                }), RandomUtils.INSTANCE.randomIntInRange(50, 100));
                                TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>((Object)this){

                                    public final void invoke() {
                                        BotBase.access$reconnect((BotBase)this.receiver);
                                    }
                                }), RandomUtils.INSTANCE.randomIntInRange(2000, 4000));
                                return;
                            }
                        }
                    }
                }
            }
        }
    }

    @SubscribeEvent
    public final void onJoinWorld(@NotNull EntityJoinWorldEvent ev) {
        Intrinsics.checkNotNullParameter((Object)ev, (String)"ev");
        if (NineTBot.Companion.getMc().field_71439_g != null && Intrinsics.areEqual((Object)ev.entity, (Object)NineTBot.Companion.getMc().field_71439_g) && this.toggled()) {
            this.resetVars();
            LobbyMovement.INSTANCE.stop();
            Movement.INSTANCE.clearAll();
            Combat.INSTANCE.stopRandomStrafe();
            Mouse.INSTANCE.stopLeftAC();
            this.calledGameEnd = false;
        }
        if (this.gottaCheckSkins) {
            this.gottaCheckSkins = false;
            TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(this){
                final /* synthetic */ BotBase this$0;
                {
                    this.this$0 = $receiver;
                    super(0);
                }

                public final void invoke() {
                    Config config = NineTBot.Companion.getConfig();
                    if (config == null ? false : config.getDodgeGlitchedLobbies()) {
                        Object[] objectArray = new EnumPlayerModelParts[]{EnumPlayerModelParts.HAT, EnumPlayerModelParts.JACKET, EnumPlayerModelParts.LEFT_PANTS_LEG, EnumPlayerModelParts.LEFT_SLEEVE, EnumPlayerModelParts.RIGHT_PANTS_LEG, EnumPlayerModelParts.RIGHT_SLEEVE};
                        for (EnumPlayerModelParts i2 : CollectionsKt.arrayListOf((Object[])objectArray)) {
                            if (!this.this$0.getMc().field_71439_g.func_175148_a(i2)) continue;
                            BotBase.access$setHasLayerEnabled$p(this.this$0, true);
                            break;
                        }
                        if (!BotBase.access$getHasLayerEnabled$p(this.this$0)) {
                            ChatUtils.INSTANCE.error("You do not have any skin layers enabled. Please enable at least one layer and reconnect to dodge glitched lobbies.");
                        }
                    }
                }
            }), 2000);
        }
    }

    @SubscribeEvent
    public final void onConnect(@NotNull FMLNetworkEvent.ClientConnectedToServerEvent ev) {
        Intrinsics.checkNotNullParameter((Object)ev, (String)"ev");
        this.gottaCheckSkins = true;
        if (this.toggled()) {
            System.out.println((Object)"Reconnect successful!");
            JsonObject author = WebHook.INSTANCE.buildAuthor(Intrinsics.stringPlus((String)"9tbot - ", (Object)this.getName()), "");
            JsonObject thumbnail = WebHook.INSTANCE.buildThumbnail("");
            Config config = NineTBot.Companion.getConfig();
            String string = config == null ? null : config.getWebhookURL();
            Intrinsics.checkNotNull((Object)string);
            WebHook.INSTANCE.sendEmbed(string, WebHook.INSTANCE.buildEmbed("Reconnected!", "The bot successfully reconnected!", new JsonArray(), new JsonObject(), author, thumbnail, 6745482));
            Timer timer = this.reconnectTimer;
            if (timer != null) {
                timer.cancel();
            }
            TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>((Object)this){

                public final void invoke() {
                    BotBase.access$onConnect$joinGame-2((BotBase)onConnect.1.access$getReceiver$p(this));
                }

                public static final /* synthetic */ Object access$getReceiver$p(onConnect.1 $this) {
                    return $this.receiver;
                }
            }), RandomUtils.INSTANCE.randomIntInRange(6000, 8000));
        }
    }

    @SubscribeEvent
    public final void onDisconnect(@NotNull FMLNetworkEvent.ClientDisconnectionFromServerEvent ev) {
        Intrinsics.checkNotNullParameter((Object)ev, (String)"ev");
        this.gottaCheckSkins = false;
        if (this.toggled()) {
            System.out.println((Object)"Disconnected from server, reconnecting...");
            JsonObject author = WebHook.INSTANCE.buildAuthor(Intrinsics.stringPlus((String)"9tbot - ", (Object)this.getName()), "");
            JsonObject thumbnail = WebHook.INSTANCE.buildThumbnail("");
            Config config = NineTBot.Companion.getConfig();
            String string = config == null ? null : config.getWebhookURL();
            Intrinsics.checkNotNull((Object)string);
            WebHook.INSTANCE.sendEmbed(string, WebHook.INSTANCE.buildEmbed("Disconnected!", "The bot was disconnected! Attempting to reconnect...", new JsonArray(), new JsonObject(), author, thumbnail, 0xED6D66));
            TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(this){
                final /* synthetic */ BotBase this$0;
                {
                    this.this$0 = $receiver;
                    super(0);
                }

                public final void invoke() {
                    BotBase.access$setReconnectTimer$p(this.this$0, TimeUtils.INSTANCE.setInterval((Function0<Unit>)((Function0)new Function0<Unit>((Object)this.this$0){

                        public final void invoke() {
                            BotBase.access$reconnect((BotBase)this.receiver);
                        }
                    }), 0, 30000));
                }
            }), RandomUtils.INSTANCE.randomIntInRange(5000, 7000));
        }
    }

    private final void resetVars() {
        this.playersSent.clear();
        this.playersQuit.clear();
        this.calledFoundOpponent = false;
        Timer timer = this.opponentTimer;
        if (timer != null) {
            timer.cancel();
        }
        this.opponent = null;
        this.combo = 0;
        this.opponentCombo = 0;
        this.ticksSinceHit = 0;
        this.ticksSinceGameStart = 0;
    }

    private final void gameStart() {
        if (this.toggled()) {
            Config config = NineTBot.Companion.getConfig();
            if (config == null ? false : config.getSendStartMessage()) {
                int n;
                Config config2 = NineTBot.Companion.getConfig();
                TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)gameStart.1.INSTANCE), config2 == null ? 100 : (n = config2.getStartMessageDelay()));
            }
            Timer quickRefreshTimer2 = TimeUtils.INSTANCE.setInterval((Function0<Unit>)((Function0)new Function0<Unit>((Object)this){

                public final void invoke() {
                    BotBase.access$bakery((BotBase)this.receiver);
                }
            }), 200, 50);
            TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(quickRefreshTimer2, this){
                final /* synthetic */ Timer $quickRefreshTimer;
                final /* synthetic */ BotBase this$0;
                {
                    this.$quickRefreshTimer = $quickRefreshTimer;
                    this.this$0 = $receiver;
                    super(0);
                }

                public final void invoke() {
                    Timer timer = this.$quickRefreshTimer;
                    if (timer != null) {
                        timer.cancel();
                    }
                    BotBase.access$setOpponentTimer$p(this.this$0, TimeUtils.INSTANCE.setInterval((Function0<Unit>)((Function0)new Function0<Unit>((Object)this.this$0){

                        public final void invoke() {
                            BotBase.access$bakery((BotBase)this.receiver);
                        }
                    }), 0, 500));
                }
            }), this.quickRefresh);
            this.onGameStart();
        }
    }

    private final void gameEnd() {
        if (this.toggled()) {
            int n;
            this.onGameEnd();
            this.resetVars();
            Config config = NineTBot.Companion.getConfig();
            if (config == null ? false : config.getSendAutoGG()) {
                int n2;
                Config config2 = NineTBot.Companion.getConfig();
                TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)gameEnd.1.INSTANCE), config2 == null ? 100 : (n2 = config2.getGgDelay()));
            }
            Config config3 = NineTBot.Companion.getConfig();
            int delay = config3 == null ? 2000 : (n = config3.getAutoRqDelay());
            Config config4 = NineTBot.Companion.getConfig();
            if (config4 == null ? false : config4.getFastRequeue()) {
                TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>((Object)this){

                    public final void invoke() {
                        BotBase.access$gameEnd$joinGame-3((BotBase)gameEnd.2.access$getReceiver$p(this));
                    }

                    public static final /* synthetic */ Object access$getReceiver$p(gameEnd.2 $this) {
                        return $this.receiver;
                    }
                }), RandomUtils.INSTANCE.randomIntInRange(300, 500));
            } else {
                TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>((Object)this){

                    public final void invoke() {
                        BotBase.access$gameEnd$joinGame-4((BotBase)gameEnd.3.access$getReceiver$p(this));
                    }

                    public static final /* synthetic */ Object access$getReceiver$p(gameEnd.3 $this) {
                        return $this.receiver;
                    }
                }), delay);
            }
        }
    }

    private final void bakery() {
        EntityPlayer entity;
        if (StateManager.INSTANCE.getState() == StateManager.States.PLAYING && (entity = EntityUtils.INSTANCE.getOpponentEntity(StateManager.INSTANCE.getUsername())) != null) {
            EntityPlayer entityPlayer = this.opponent = entity;
            Intrinsics.checkNotNull((Object)entityPlayer);
            String string = entityPlayer.getDisplayNameString();
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"opponent!!.displayNameString");
            this.lastOpponentName = string;
            if (!this.calledFoundOpponent) {
                this.calledFoundOpponent = true;
                this.onFoundOpponent();
            }
        }
    }

    private final void handlePlayer(String player) {
        ThreadsKt.thread$default((boolean)false, (boolean)false, null, null, (int)0, (Function0)((Function0)new Function0<Unit>(player, this){
            final /* synthetic */ String $player;
            final /* synthetic */ BotBase this$0;
            {
                this.$player = $player;
                this.this$0 = $receiver;
                super(0);
            }

            /*
             * Enabled aggressive block sorting
             */
            public final void invoke() {
                JsonObject stats;
                if (StateManager.INSTANCE.getState() != StateManager.States.GAME) return;
                if (this.$player.length() <= 2) return;
                String uuid = null;
                uuid = BotBase.access$getPlayerCache$p(this.this$0).containsKey(this.$player) ? (String)BotBase.access$getPlayerCache$p(this.this$0).get(this.$player) : HttpUtils.INSTANCE.usernameToUUID(this.$player);
                Object object = this.$player;
                System.out.println(object);
                if (uuid == null) {
                    object = "fake player";
                    System.out.println(object);
                    return;
                }
                object = BotBase.access$getPlayerCache$p(this.this$0);
                String string = this.$player;
                object.put(string, uuid);
                Config config = NineTBot.Companion.getConfig();
                if ((config == null ? false : config.getDodgeLostTo()) && BotBase.access$getPlayersLost$p(this.this$0).contains(this.$player)) {
                    this.this$0.beforeLeave();
                    BotBase.access$leaveGame(this.this$0);
                    TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>((Object)this.this$0){

                        public final void invoke() {
                            handlePlayer.1.access$invoke$joinGame((BotBase)handlePlayer.1.access$getReceiver$p(this));
                        }

                        public static final /* synthetic */ Object access$getReceiver$p(handlePlayer.1 $this) {
                            return $this.receiver;
                        }
                    }), RandomUtils.INSTANCE.randomIntInRange(4000, 6000));
                    return;
                }
                if (BotBase.access$getPlayersSent$p(this.this$0).contains(this.$player)) return;
                if (this.this$0.getMc().field_71439_g != null) {
                    if (Intrinsics.areEqual((Object)this.$player, (Object)StateManager.INSTANCE.getUsername()) || Intrinsics.areEqual((Object)this.$player, (Object)this.this$0.getMc().field_71439_g.getDisplayNameString())) {
                        boolean allGood = false;
                        Config config2 = NineTBot.Companion.getConfig();
                        if ((config2 == null ? false : config2.getDodgeGlitchedLobbies()) && BotBase.access$getHasLayerEnabled$p(this.this$0)) {
                            Object[] objectArray = new EnumPlayerModelParts[]{EnumPlayerModelParts.HAT, EnumPlayerModelParts.JACKET, EnumPlayerModelParts.LEFT_PANTS_LEG, EnumPlayerModelParts.LEFT_SLEEVE, EnumPlayerModelParts.RIGHT_PANTS_LEG, EnumPlayerModelParts.RIGHT_SLEEVE};
                            for (EnumPlayerModelParts i2 : CollectionsKt.arrayListOf((Object[])objectArray)) {
                                if (!this.this$0.getMc().field_71439_g.func_175148_a(i2)) continue;
                                allGood = true;
                                String string2 = "no skin glitch";
                                System.out.println((Object)string2);
                                break;
                            }
                        }
                        if (!allGood && StateManager.INSTANCE.getState() != StateManager.States.PLAYING) {
                            Config config3 = NineTBot.Companion.getConfig();
                            if ((config3 == null ? false : config3.getDodgeGlitchedLobbies()) && BotBase.access$getHasLayerEnabled$p(this.this$0)) {
                                Integer option;
                                ChatUtils.INSTANCE.info("Glitched or Laggy Lobby! Dodging...");
                                Config config4 = NineTBot.Companion.getConfig();
                                if (config4 == null) {
                                    return;
                                }
                                Integer n = config4.getGlitchedLobbiesMethod();
                                Integer n2 = option = n;
                                int i2 = 0;
                                if (n2 != null && n2 == 0) {
                                    ChatUtils.INSTANCE.sendAsPlayer("/hub");
                                    return;
                                }
                                Integer n3 = option;
                                i2 = 1;
                                if (n3 != null && n3 == i2) {
                                    BotBase.access$setForceKicking$p(this.this$0, true);
                                    int delay = 0;
                                    int n4 = 0;
                                    while (n4 < 21) {
                                        int i3 = n4++;
                                        if (!BotBase.access$getForceKicking$p(this.this$0)) continue;
                                        TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(this.this$0){
                                            final /* synthetic */ BotBase this$0;
                                            {
                                                this.this$0 = $receiver;
                                                super(0);
                                            }

                                            public final void invoke() {
                                                if (BotBase.access$getForceKicking$p(this.this$0)) {
                                                    ChatUtils.INSTANCE.sendAsPlayer("/");
                                                }
                                            }
                                        }), delay += RandomUtils.INSTANCE.randomIntInRange(50, 100));
                                    }
                                    return;
                                }
                                Integer n5 = option;
                                int n6 = 2;
                                if (n5 != null && n5 == n6) {
                                    ChatUtils.INSTANCE.sendAsPlayer(this.this$0.getQueueCommand());
                                    BotBase.access$setFoundPlayer$p(this.this$0, false);
                                    ChatUtils.INSTANCE.info("Force Dodged! (Requeue)");
                                    return;
                                }
                                Integer n7 = option;
                                n6 = 3;
                                if (n7 == null) {
                                    return;
                                }
                                if (n7 != n6) return;
                                ChatUtils.INSTANCE.info("Force Dodged! (Disconnect)");
                                TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>((Object)this.this$0){

                                    public final void invoke() {
                                        BotBase.access$disconnect((BotBase)this.receiver);
                                    }
                                }), RandomUtils.INSTANCE.randomIntInRange(50, 100));
                                TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>((Object)this.this$0){

                                    public final void invoke() {
                                        BotBase.access$reconnect((BotBase)this.receiver);
                                    }
                                }), RandomUtils.INSTANCE.randomIntInRange(2000, 4000));
                                return;
                            }
                        }
                        this.this$0.onJoinGame();
                        return;
                    }
                    JsonObject jsonObject = HttpUtils.INSTANCE.getPlayerStats(uuid);
                    if (jsonObject == null) {
                        return;
                    }
                    stats = jsonObject;
                    BotBase.access$handleStats(this.this$0, stats, this.$player);
                    return;
                }
                JsonObject jsonObject = HttpUtils.INSTANCE.getPlayerStats(uuid);
                if (jsonObject == null) {
                    return;
                }
                stats = jsonObject;
                BotBase.access$handleStats(this.this$0, stats, this.$player);
            }

            private static final /* synthetic */ void invoke$joinGame(BotBase $this$invoke_u24joinGame) {
                BotBase.joinGame$default($this$invoke_u24joinGame, false, 1, null);
            }

            public static final /* synthetic */ void access$invoke$joinGame(BotBase $receiver) {
                handlePlayer.1.invoke$joinGame($receiver);
            }
        }), (int)31, null);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final void handleStats(JsonObject stats, String player) {
        block12: {
            block11: {
                block13: {
                    block16: {
                        block15: {
                            block14: {
                                if (!this.toggled() || !stats.get("success").getAsBoolean()) break block11;
                                if (!this.statKeys.containsKey("wins") || !this.statKeys.containsKey("losses") || !this.statKeys.containsKey("ws")) break block12;
                                if (Intrinsics.areEqual((Object)stats.get("player"), (Object)JsonNull.INSTANCE)) {
                                    return;
                                }
                                if (this.playersQuit.contains(player)) {
                                    return;
                                }
                                if (this.playersSent.contains(player)) {
                                    return;
                                }
                                this.playersSent.add(player);
                                v0 = NineTBot.Companion.getConfig();
                                select = (v0 == null ? false : v0.getModeSpecific() == true) != false ? this.statKeys : this.overallKeys;
                                v1 = select.get("wins");
                                Intrinsics.checkNotNull((Object)v1);
                                v2 = BotBase.handleStats$getStat(stats, v1);
                                wins = v2 == null ? 0 : (var6_4 = v2.getAsInt());
                                v3 = select.get("losses");
                                Intrinsics.checkNotNull((Object)v3);
                                v4 = BotBase.handleStats$getStat(stats, v3);
                                losses = v4 == null ? 0 : (var7_6 = v4.getAsInt());
                                v5 = select.get("ws");
                                Intrinsics.checkNotNull((Object)v5);
                                v6 = BotBase.handleStats$getStat(stats, v5);
                                ws = v6 == null ? 0 : (var8_9 = v6.getAsInt());
                                df = new DecimalFormat("#.##");
                                df.setRoundingMode(RoundingMode.DOWN);
                                wlr = (double)wins / (losses == 0 ? 1.0 : (double)losses);
                                ChatUtils.INSTANCE.info(player + ' ' + EnumChatFormatting.GRAY + "> " + EnumChatFormatting.WHITE + "Wins: " + EnumChatFormatting.GREEN + wins + ' ' + EnumChatFormatting.WHITE + "WLR: " + EnumChatFormatting.LIGHT_PURPLE + df.format(wlr) + ' ' + EnumChatFormatting.WHITE + "WS: " + EnumChatFormatting.GOLD + ws);
                                v7 = NineTBot.Companion.getConfig();
                                if (v7 == null ? false : v7.getSendWebhookStats() == true) {
                                    var11_11 = new Map[3];
                                    var12_13 = new Pair[]{TuplesKt.to((Object)"name", (Object)"Wins"), TuplesKt.to((Object)"value", (Object)String.valueOf(wins)), TuplesKt.to((Object)"inline", (Object)"true")};
                                    var11_11[0] = MapsKt.mapOf((Pair[])var12_13);
                                    var12_13 = new Pair[]{TuplesKt.to((Object)"name", (Object)"W/L"), TuplesKt.to((Object)"value", (Object)df.format(wlr)), TuplesKt.to((Object)"inline", (Object)"true")};
                                    var11_11[1] = MapsKt.mapOf((Pair[])var12_13);
                                    var12_13 = new Pair[]{TuplesKt.to((Object)"name", (Object)"WS"), TuplesKt.to((Object)"value", (Object)String.valueOf(ws)), TuplesKt.to((Object)"inline", (Object)"true")};
                                    var11_11[2] = MapsKt.mapOf((Pair[])var12_13);
                                    fields = WebHook.INSTANCE.buildFields(CollectionsKt.arrayListOf((Object[])var11_11));
                                    footer = WebHook.INSTANCE.buildFooter(ChatUtils.INSTANCE.removeFormatting(Session.INSTANCE.getSession()), "");
                                    author = WebHook.INSTANCE.buildAuthor(Intrinsics.stringPlus((String)"9tbot - ", (Object)this.getName()), "");
                                    thumbnail = WebHook.INSTANCE.buildThumbnail("");
                                    v8 = NineTBot.Companion.getConfig();
                                    v9 /* !! */  = v8 == null ? null : v8.getWebhookURL();
                                    Intrinsics.checkNotNull((Object)v9 /* !! */ );
                                    WebHook.INSTANCE.sendEmbed(v9 /* !! */ , WebHook.INSTANCE.buildEmbed("Stats of " + player + ':', "", fields, footer, author, thumbnail, 5775346));
                                }
                                this.foundPlayer = true;
                                dodge = false;
                                fresh = false;
                                v10 = NineTBot.Companion.getConfig();
                                if (!(v10 == null ? false : v10.getEnableDodging() == true)) break block13;
                                v11 = config = NineTBot.Companion.getConfig();
                                v12 = v11 == null ? null : Integer.valueOf(v11.getDodgeWins());
                                Intrinsics.checkNotNull((Object)v12);
                                if (wins <= v12) break block14;
                                dodge = true;
                                break block13;
                            }
                            if (!(wlr > (double)config.getDodgeWLR())) break block15;
                            dodge = true;
                            break block13;
                        }
                        if (ws <= config.getDodgeWS()) break block16;
                        dodge = true;
                        break block13;
                    }
                    if (wins != 0) ** GOTO lbl-1000
                    v13 = NineTBot.Companion.getConfig();
                    if (v13 == null ? false : v13.getDodgeFreshAccounts() == true) {
                        fresh = true;
                        dodge = true;
                    } else lbl-1000:
                    // 2 sources

                    {
                        v14 = NineTBot.Companion.getConfig();
                        if ((v14 == null ? false : v14.getDodgeLostTo() == true) && this.playersLost.contains(player)) {
                            dodge = true;
                        }
                    }
                }
                if (dodge && StateManager.INSTANCE.getState() != StateManager.States.PLAYING) {
                    if (fresh) {
                        ChatUtils.INSTANCE.info("Dodging " + player + "... (No Stats)");
                    } else {
                        ChatUtils.INSTANCE.info("Dodging " + player + "...");
                    }
                    this.beforeLeave();
                    this.leaveGame();
                    this.sendDodgeWebhook(player);
                    TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>((Object)this){

                        public final void invoke() {
                            BotBase.access$handleStats$joinGame-5((BotBase)handleStats.1.access$getReceiver$p(this));
                        }

                        public static final /* synthetic */ Object access$getReceiver$p(handleStats.1 $this) {
                            return $this.receiver;
                        }
                    }), RandomUtils.INSTANCE.randomIntInRange(4000, 6000));
                }
                break block12;
            }
            if (this.toggled()) {
                ChatUtils.INSTANCE.error("Error getting stats! Check the log for more information.");
                System.out.println((Object)"Error getting stats! success == false");
                System.out.println((Object)NineTBot.Companion.getGson().toJson((JsonElement)stats));
            }
        }
    }

    private final void sendDodgeWebhook(String player) {
        Config config = NineTBot.Companion.getConfig();
        if (config == null ? false : config.getSendWebhookDodge()) {
            JsonObject footer = WebHook.INSTANCE.buildFooter(ChatUtils.INSTANCE.removeFormatting(Session.INSTANCE.getSession()), "");
            JsonObject author = WebHook.INSTANCE.buildAuthor(Intrinsics.stringPlus((String)"9tbot - ", (Object)this.getName()), "");
            JsonObject thumbnail = WebHook.INSTANCE.buildThumbnail("");
            Config config2 = NineTBot.Companion.getConfig();
            String string = config2 == null ? null : config2.getWebhookURL();
            Intrinsics.checkNotNull((Object)string);
            WebHook.INSTANCE.sendEmbed(string, WebHook.INSTANCE.buildEmbed("Dodged someone!", !Intrinsics.areEqual((Object)player, (Object)"") ? "Dodged `" + player + '`' : "Dodged a nick!", new JsonArray(), footer, author, thumbnail, 5775346));
        }
    }

    private final void leaveGame() {
        if (this.toggled() && StateManager.INSTANCE.getState() != StateManager.States.PLAYING) {
            TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)leaveGame.1.INSTANCE), RandomUtils.INSTANCE.randomIntInRange(100, 300));
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void joinGame(boolean second) {
        boolean paper;
        if (!this.toggled()) return;
        if (StateManager.INSTANCE.getState() == StateManager.States.PLAYING) return;
        if (StateManager.INSTANCE.getGameFull()) return;
        LobbyMovement.INSTANCE.stop();
        this.foundPlayer = false;
        if (StateManager.INSTANCE.getState() != StateManager.States.GAME) {
            TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(this){
                final /* synthetic */ BotBase this$0;
                {
                    this.this$0 = $receiver;
                    super(0);
                }

                public final void invoke() {
                    ChatUtils.INSTANCE.sendAsPlayer(this.this$0.getQueueCommand());
                }
            }), RandomUtils.INSTANCE.randomIntInRange(100, 300));
            return;
        }
        Config config = NineTBot.Companion.getConfig();
        boolean bl = paper = (config == null ? false : config.getPaperRequeue()) && Inventory.INSTANCE.setInvItem("paper");
        if (paper) {
            Mouse.INSTANCE.stopLeftAC();
            EntityPlayerSP entityPlayerSP = this.mc.field_71439_g;
            Intrinsics.checkNotNullExpressionValue((Object)entityPlayerSP, (String)"mc.thePlayer");
            if (Intrinsics.areEqual((Object)WorldUtils.INSTANCE.blockInFront((EntityPlayer)entityPlayerSP, 3.0f, 1.5f), (Object)Blocks.field_150350_a)) {
                entityPlayerSP = this.mc.field_71439_g;
                Intrinsics.checkNotNullExpressionValue((Object)entityPlayerSP, (String)"mc.thePlayer");
                if (Intrinsics.areEqual((Object)WorldUtils.INSTANCE.blockInFront((EntityPlayer)entityPlayerSP, 2.0f, 1.5f), (Object)Blocks.field_150350_a)) {
                    entityPlayerSP = this.mc.field_71439_g;
                    Intrinsics.checkNotNullExpressionValue((Object)entityPlayerSP, (String)"mc.thePlayer");
                    if (Intrinsics.areEqual((Object)WorldUtils.INSTANCE.blockInFront((EntityPlayer)entityPlayerSP, 1.0f, 1.5f), (Object)Blocks.field_150350_a)) {
                        TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)joinGame.3.INSTANCE), RandomUtils.INSTANCE.randomIntInRange(100, 300));
                        return;
                    }
                }
            }
            if (second) {
                TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(this){
                    final /* synthetic */ BotBase this$0;
                    {
                        this.this$0 = $receiver;
                        super(0);
                    }

                    public final void invoke() {
                        ChatUtils.INSTANCE.sendAsPlayer(this.this$0.getQueueCommand());
                    }
                }), RandomUtils.INSTANCE.randomIntInRange(100, 300));
                return;
            }
            TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(this){
                final /* synthetic */ BotBase this$0;
                {
                    this.this$0 = $receiver;
                    super(0);
                }

                public final void invoke() {
                    BotBase.access$joinGame(this.this$0, true);
                }
            }), RandomUtils.INSTANCE.randomIntInRange(1000, 1400));
            return;
        }
        if (second) {
            TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(this){
                final /* synthetic */ BotBase this$0;
                {
                    this.this$0 = $receiver;
                    super(0);
                }

                public final void invoke() {
                    ChatUtils.INSTANCE.sendAsPlayer(this.this$0.getQueueCommand());
                }
            }), RandomUtils.INSTANCE.randomIntInRange(100, 300));
            return;
        }
        TimeUtils.INSTANCE.setTimeout((Function0<Unit>)((Function0)new Function0<Unit>(this){
            final /* synthetic */ BotBase this$0;
            {
                this.this$0 = $receiver;
                super(0);
            }

            public final void invoke() {
                BotBase.access$joinGame(this.this$0, true);
            }
        }), RandomUtils.INSTANCE.randomIntInRange(1000, 1400));
    }

    static /* synthetic */ void joinGame$default(BotBase botBase, boolean bl, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinGame");
        }
        if ((n & 1) != 0) {
            bl = false;
        }
        botBase.joinGame(bl);
    }

    private final void disconnect() {
        if (this.mc.field_71441_e != null) {
            this.mc.func_152344_a(() -> BotBase.disconnect$lambda-6(this));
        }
    }

    private final void reconnect() {
        if (this.mc.field_71441_e == null) {
            if (this.mc.field_71462_r instanceof GuiMultiplayer) {
                this.mc.func_152344_a(() -> BotBase.reconnect$lambda-7(this));
            } else if (this.mc.field_71441_e == null && !(this.mc.field_71462_r instanceof GuiConnecting)) {
                this.mc.func_152344_a(() -> BotBase.reconnect$lambda-8(this));
            }
        }
    }

    private final void registerPacketListener() {
        ChannelPipeline pipeline;
        Object object;
        EntityPlayerSP entityPlayerSP = this.mc.field_71439_g;
        if (entityPlayerSP == null) {
            object = null;
        } else {
            NetHandlerPlayClient netHandlerPlayClient = entityPlayerSP.field_71174_a;
            if (netHandlerPlayClient == null) {
                object = null;
            } else {
                NetworkManager networkManager = netHandlerPlayClient.func_147298_b();
                if (networkManager == null) {
                    object = null;
                } else {
                    Channel channel = networkManager.channel();
                    object = pipeline = channel == null ? null : channel.pipeline();
                }
            }
        }
        if (pipeline != null && pipeline.get(Intrinsics.stringPlus((String)this.getName(), (Object)"_packet_handler")) == null && pipeline.get("packet_handler") != null) {
            pipeline.addBefore("packet_handler", Intrinsics.stringPlus((String)this.getName(), (Object)"_packet_handler"), (ChannelHandler)new PacketReader(this));
            System.out.println((Object)("Registered " + this.getName() + "_packet_handler"));
        }
    }

    private static final String onRender$calcUptime() {
        if (Session.INSTANCE.getStartTime() == 0L) {
            Session.INSTANCE.setStartTime(System.currentTimeMillis());
        }
        long uptime = System.currentTimeMillis() - Session.INSTANCE.getStartTime();
        long runoff = uptime / (long)1000;
        String output = "";
        boolean hasWeeks = false;
        boolean hasDays = false;
        boolean hasHours = false;
        boolean hasMinutes = false;
        if (runoff >= 604800L) {
            long weeks = (runoff - runoff % (long)604800) / (long)604800;
            output = output + weeks + ':';
            runoff -= weeks * (long)604800;
            hasWeeks = true;
        }
        if (runoff >= 86400L || hasWeeks) {
            long days = (runoff - runoff % (long)86400) / (long)86400;
            output = hasWeeks ? output + StringsKt.padStart((String)String.valueOf(days), (int)2, (char)'0') + ':' : output + days + ':';
            runoff -= days * (long)86400;
            hasDays = true;
        }
        if (runoff >= 3600L || hasDays) {
            long hours = (runoff - runoff % (long)3600) / (long)3600;
            output = hasDays ? output + StringsKt.padStart((String)String.valueOf(hours), (int)2, (char)'0') + ':' : output + hours + ':';
            runoff -= hours * (long)3600;
            hasHours = true;
        }
        if (runoff >= 60L || hasHours) {
            long minutes = (runoff - runoff % (long)60) / (long)60;
            output = hasHours ? output + StringsKt.padStart((String)String.valueOf(minutes), (int)2, (char)'0') + ':' : output + minutes + ':';
            runoff -= minutes * (long)60;
            hasMinutes = true;
        }
        output = hasMinutes ? Intrinsics.stringPlus((String)output, (Object)StringsKt.padStart((String)String.valueOf(runoff), (int)2, (char)'0')) : output + "0:" + StringsKt.padStart((String)String.valueOf(runoff), (int)2, (char)'0');
        return output;
    }

    private static final JsonElement handleStats$getStat(JsonObject $stats, String key) {
        JsonObject tmpObj = $stats;
        String[] stringArray = new String[]{"."};
        for (String p : StringsKt.split$default((CharSequence)key, (String[])stringArray, (boolean)false, (int)0, (int)6, null)) {
            if (tmpObj.has(p) && tmpObj.get(p).isJsonObject()) {
                JsonObject jsonObject = tmpObj.get(p).getAsJsonObject();
                Intrinsics.checkNotNullExpressionValue((Object)jsonObject, (String)"tmpObj.get(p).asJsonObject");
                tmpObj = jsonObject;
                continue;
            }
            if (tmpObj.has(p)) {
                return tmpObj.get(p);
            }
            return null;
        }
        return null;
    }

    private static final void disconnect$lambda-6(BotBase this$0) {
        this$0.mc.field_71441_e.func_72882_A();
        this$0.mc.func_71403_a(null);
        this$0.mc.func_147108_a((GuiScreen)new GuiMultiplayer((GuiScreen)new GuiMainMenu()));
    }

    private static final void reconnect$lambda-7(BotBase this$0) {
        System.out.println((Object)"Reconnecting...");
        FMLClientHandler.instance().setupServerList();
        FMLClientHandler.instance().connectToServer(this$0.mc.field_71462_r, new ServerData("hypixel", "hypixel.net", false));
    }

    private static final void reconnect$lambda-8(BotBase this$0) {
        System.out.println((Object)"Attempting to show new multiplayer screen...");
        this$0.mc.func_147108_a((GuiScreen)new GuiMultiplayer((GuiScreen)new GuiMainMenu()));
        this$0.reconnect();
    }

    public static final /* synthetic */ void access$handlePlayer(BotBase $this, String player) {
        $this.handlePlayer(player);
    }

    public static final /* synthetic */ void access$setLastGameTime$p(BotBase $this, long l) {
        $this.lastGameTime = l;
    }

    public static final /* synthetic */ String access$getLastOpponentName$p(BotBase $this) {
        return $this.lastOpponentName;
    }

    public static final /* synthetic */ ArrayList access$getPlayersLost$p(BotBase $this) {
        return $this.playersLost;
    }

    public static final /* synthetic */ void access$disconnect(BotBase $this) {
        $this.disconnect();
    }

    public static final /* synthetic */ HashMap access$getPlayerCache$p(BotBase $this) {
        return $this.playerCache;
    }

    public static final /* synthetic */ EntityPlayer access$getOpponent$p(BotBase $this) {
        return $this.opponent;
    }

    public static final /* synthetic */ void access$onChat$joinGame(BotBase $receiver) {
        BotBase.joinGame$default($receiver, false, 1, null);
    }

    public static final /* synthetic */ void access$onChat$joinGame-0(BotBase $receiver) {
        BotBase.joinGame$default($receiver, false, 1, null);
    }

    public static final /* synthetic */ void access$onChat$joinGame-1(BotBase $receiver) {
        BotBase.joinGame$default($receiver, false, 1, null);
    }

    public static final /* synthetic */ boolean access$getForceKicking$p(BotBase $this) {
        return $this.forceKicking;
    }

    public static final /* synthetic */ void access$reconnect(BotBase $this) {
        $this.reconnect();
    }

    public static final /* synthetic */ void access$setHasLayerEnabled$p(BotBase $this, boolean bl) {
        $this.hasLayerEnabled = bl;
    }

    public static final /* synthetic */ boolean access$getHasLayerEnabled$p(BotBase $this) {
        return $this.hasLayerEnabled;
    }

    public static final /* synthetic */ void access$onConnect$joinGame-2(BotBase $receiver) {
        BotBase.joinGame$default($receiver, false, 1, null);
    }

    public static final /* synthetic */ void access$setReconnectTimer$p(BotBase $this, Timer timer) {
        $this.reconnectTimer = timer;
    }

    public static final /* synthetic */ void access$bakery(BotBase $this) {
        $this.bakery();
    }

    public static final /* synthetic */ void access$setOpponentTimer$p(BotBase $this, Timer timer) {
        $this.opponentTimer = timer;
    }

    public static final /* synthetic */ void access$gameEnd$joinGame-3(BotBase $receiver) {
        BotBase.joinGame$default($receiver, false, 1, null);
    }

    public static final /* synthetic */ void access$gameEnd$joinGame-4(BotBase $receiver) {
        BotBase.joinGame$default($receiver, false, 1, null);
    }

    public static final /* synthetic */ void access$leaveGame(BotBase $this) {
        $this.leaveGame();
    }

    public static final /* synthetic */ ArrayList access$getPlayersSent$p(BotBase $this) {
        return $this.playersSent;
    }

    public static final /* synthetic */ void access$setForceKicking$p(BotBase $this, boolean bl) {
        $this.forceKicking = bl;
    }

    public static final /* synthetic */ void access$setFoundPlayer$p(BotBase $this, boolean bl) {
        $this.foundPlayer = bl;
    }

    public static final /* synthetic */ void access$handleStats(BotBase $this, JsonObject stats, String player) {
        $this.handleStats(stats, player);
    }

    public static final /* synthetic */ void access$handleStats$joinGame-5(BotBase $receiver) {
        BotBase.joinGame$default($receiver, false, 1, null);
    }

    public static final /* synthetic */ void access$joinGame(BotBase $this, boolean second) {
        $this.joinGame(second);
    }

    @Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005J \u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\f\u0010\n\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lninetb/tbot/bot/BotBase$PacketReader;", "Lio/netty/channel/SimpleChannelInboundHandler;", "Lnet/minecraft/network/Packet;", "container", "Lninetb/tbot/bot/BotBase;", "(Lninetb/tbot/bot/BotBase;)V", "channelRead0", "", "ctx", "Lio/netty/channel/ChannelHandlerContext;", "msg", "9tbot"})
    public static final class PacketReader
    extends SimpleChannelInboundHandler<Packet<?>> {
        @NotNull
        private final BotBase container;

        public PacketReader(@NotNull BotBase container) {
            Intrinsics.checkNotNullParameter((Object)container, (String)"container");
            super(false);
            this.container = container;
        }

        protected void channelRead0(@Nullable ChannelHandlerContext ctx, @Nullable Packet<?> msg) {
            if (msg != null) {
                this.container.onPacket(msg);
            }
            ChannelHandlerContext channelHandlerContext = ctx;
            if (channelHandlerContext != null) {
                channelHandlerContext.fireChannelRead(msg);
            }
        }
    }
}

