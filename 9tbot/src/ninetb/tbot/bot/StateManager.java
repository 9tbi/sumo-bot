/*
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.Regex
 *  kotlin.text.StringsKt
 *  net.minecraft.client.entity.EntityPlayerSP
 *  net.minecraft.client.network.NetHandlerPlayClient
 *  net.minecraft.client.network.NetworkPlayerInfo
 *  net.minecraftforge.client.event.ClientChatReceivedEvent
 *  net.minecraftforge.event.entity.EntityJoinWorldEvent
 *  net.minecraftforge.fml.common.eventhandler.EventPriority
 *  net.minecraftforge.fml.common.eventhandler.SubscribeEvent
 *  net.minecraftforge.fml.common.gameevent.TickEvent$RenderTickEvent
 *  org.jetbrains.annotations.NotNull
 */
package ninetb.tbot.bot;

import com.mojang.authlib.GameProfile;
import ninetb.tbot.NineTBot;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraftforge.client.event.ClientChatReceivedEvent;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001&B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0007J\u0010\u0010\"\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020#H\u0007J\u0010\u0010$\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020%H\u0007R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d\u00a8\u0006'"}, d2={"Lninetb/tbot/bot/StateManager;", "", "()V", "gameFull", "", "getGameFull", "()Z", "setGameFull", "(Z)V", "gameStartedAt", "", "getGameStartedAt", "()J", "setGameStartedAt", "(J)V", "lastGameDuration", "getLastGameDuration", "setLastGameDuration", "state", "Lninetb/tbot/bot/StateManager$States;", "getState", "()Lninetb/tbot/bot/StateManager$States;", "setState", "(Lninetb/tbot/bot/StateManager$States;)V", "username", "", "getUsername", "()Ljava/lang/String;", "setUsername", "(Ljava/lang/String;)V", "onChat", "", "ev", "Lnet/minecraftforge/client/event/ClientChatReceivedEvent;", "onJoinWorld", "Lnet/minecraftforge/event/entity/EntityJoinWorldEvent;", "profileCheck", "Lnet/minecraftforge/fml/common/gameevent/TickEvent$RenderTickEvent;", "States", "9tbot"})
public final class StateManager {
    @NotNull
    public static final StateManager INSTANCE = new StateManager();
    @NotNull
    private static States state = States.LOBBY;
    private static boolean gameFull;
    private static long gameStartedAt;
    private static long lastGameDuration;
    @NotNull
    private static String username;

    private StateManager() {
    }

    @NotNull
    public final States getState() {
        return state;
    }

    public final void setState(@NotNull States states) {
        Intrinsics.checkNotNullParameter((Object)((Object)states), (String)"<set-?>");
        state = states;
    }

    public final boolean getGameFull() {
        return gameFull;
    }

    public final void setGameFull(boolean bl) {
        gameFull = bl;
    }

    public final long getGameStartedAt() {
        return gameStartedAt;
    }

    public final void setGameStartedAt(long l) {
        gameStartedAt = l;
    }

    public final long getLastGameDuration() {
        return lastGameDuration;
    }

    public final void setLastGameDuration(long l) {
        lastGameDuration = l;
    }

    @NotNull
    public final String getUsername() {
        return username;
    }

    public final void setUsername(@NotNull String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"<set-?>");
        username = string;
    }

    @SubscribeEvent(priority=EventPriority.HIGHEST)
    public final void onChat(@NotNull ClientChatReceivedEvent ev) {
        block6: {
            block10: {
                CharSequence charSequence;
                String unformatted;
                block9: {
                    block8: {
                        block7: {
                            block5: {
                                Intrinsics.checkNotNullParameter((Object)ev, (String)"ev");
                                unformatted = ev.message.func_150260_c();
                                Intrinsics.checkNotNullExpressionValue((Object)unformatted, (String)"unformatted");
                                charSequence = unformatted;
                                if (!new Regex(".* has joined \\(./2\\)!").matches(charSequence)) break block5;
                                state = States.GAME;
                                charSequence = unformatted;
                                if (new Regex(".* has joined \\(2/2\\)!").matches(charSequence)) {
                                    gameFull = true;
                                }
                                break block6;
                            }
                            charSequence = unformatted;
                            if (!new Regex("^\\s*Opponent:\\s*(.+)\\s*$").matches(charSequence)) break block7;
                            state = States.PLAYING;
                            gameStartedAt = System.currentTimeMillis();
                            break block6;
                        }
                        charSequence = unformatted;
                        if (!new Regex("^ +(?:UHC|SkyWars|Bridge|Sumo|Classic|OP|MegaWalls|Bow|NoDebuff|Blitz|Combo|Bow Spleef) (?:Duel|Doubles|3v3|4v4|Teams|Deathmatch|2v2v2v2|3v3v3v3)? ?- \\d+:\\d+$").matches(charSequence)) break block8;
                        state = States.GAME;
                        gameFull = false;
                        lastGameDuration = System.currentTimeMillis() - gameStartedAt;
                        break block6;
                    }
                    charSequence = unformatted;
                    if (!new Regex("^\\w+\\s+has\\s+quit!$").matches(charSequence)) break block9;
                    gameFull = false;
                    break block6;
                }
                if (!StringsKt.contains$default((CharSequence)unformatted, (CharSequence)": I have good Melee Accuracy!", (boolean)false, (int)2, null)) break block6;
                if (StringsKt.contains$default((CharSequence)unformatted, (CharSequence)username, (boolean)false, (int)2, null)) break block10;
                CharSequence charSequence2 = unformatted;
                charSequence = NineTBot.Companion.getMc().field_71439_g.getDisplayNameString();
                Intrinsics.checkNotNullExpressionValue((Object)charSequence, (String)"NineTBot.mc.thePlayer.displayNameString");
                if (!StringsKt.contains$default((CharSequence)charSequence2, (CharSequence)charSequence, (boolean)false, (int)2, null)) break block6;
            }
            ev.setCanceled(true);
        }
    }

    @SubscribeEvent
    public final void profileCheck(@NotNull TickEvent.RenderTickEvent ev) {
        Intrinsics.checkNotNullParameter((Object)ev, (String)"ev");
        if (NineTBot.Companion.getMc().field_71439_g != null) {
            EntityPlayerSP player = NineTBot.Companion.getMc().field_71439_g;
            NetHandlerPlayClient sendQueue = player.field_71174_a;
            if (sendQueue != null) {
                for (NetworkPlayerInfo i2 : sendQueue.func_175106_d()) {
                    GameProfile gameProfile = i2.func_178845_a();
                    if (gameProfile.getId() == null || !Intrinsics.areEqual((Object)gameProfile.getId(), (Object)NineTBot.Companion.getMc().func_110432_I().func_148256_e().getId()) || gameProfile.getName() == null) continue;
                    String string = gameProfile.getName();
                    Intrinsics.checkNotNullExpressionValue((Object)string, (String)"gameProfile.getName()");
                    username = string;
                }
            }
        }
    }

    @SubscribeEvent
    public final void onJoinWorld(@NotNull EntityJoinWorldEvent ev) {
        Intrinsics.checkNotNullParameter((Object)ev, (String)"ev");
        if (NineTBot.Companion.getMc().field_71439_g != null && Intrinsics.areEqual((Object)ev.entity, (Object)NineTBot.Companion.getMc().field_71439_g)) {
            String string = NineTBot.Companion.getMc().field_71439_g.getDisplayNameString();
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"NineTBot.mc.thePlayer.displayNameString");
            username = string;
            state = States.LOBBY;
            gameFull = false;
            gameStartedAt = -1L;
        }
    }

    static {
        gameStartedAt = -1L;
        username = "";
    }

    @Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2={"Lninetb/tbot/bot/StateManager$States;", "", "(Ljava/lang/String;I)V", "LOBBY", "GAME", "PLAYING", "9tbot"})
    public static final class States
    extends Enum<States> {
        public static final /* enum */ States LOBBY = new States();
        public static final /* enum */ States GAME = new States();
        public static final /* enum */ States PLAYING = new States();
        private static final /* synthetic */ States[] $VALUES;

        public static States[] values() {
            return (States[])$VALUES.clone();
        }

        public static States valueOf(String value) {
            return Enum.valueOf(States.class, value);
        }

        static {
            $VALUES = statesArray = new States[]{States.LOBBY, States.GAME, States.PLAYING};
        }
    }
}

