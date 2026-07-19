/*
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  kotlin.Metadata
 *  kotlin.io.TextStreamsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.Charsets
 *  kotlin.text.MatchResult
 *  kotlin.text.Regex
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package ninetb.tbot.utils;

import com.google.gson.JsonObject;
import ninetb.tbot.NineTBot;
import ninetb.tbot.core.Config;
import ninetb.tbot.utils.ChatUtils;
import java.io.IOException;
import java.net.URL;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0006\u00a8\u0006\t"}, d2={"Lninetb/tbot/utils/HttpUtils;", "", "()V", "getPlayerStats", "Lcom/google/gson/JsonObject;", "uuid", "", "usernameToUUID", "username", "9tbot"})
public final class HttpUtils {
    @NotNull
    public static final HttpUtils INSTANCE = new HttpUtils();

    private HttpUtils() {
    }

    @Nullable
    public final JsonObject getPlayerStats(@NotNull String uuid) {
        JsonObject jsonObject;
        Intrinsics.checkNotNullParameter((Object)uuid, (String)"uuid");
        Config config = NineTBot.Companion.getConfig();
        String key = config == null ? null : config.getApiKey();
        String link = "";
        link = key != null && !Intrinsics.areEqual((Object)key, (Object)"") ? "https://api.hypixel.net/player?key=" + key + "&uuid=" + uuid : Intrinsics.stringPlus((String)"https://karma-25.uc.r.appspot.com/player/", (Object)uuid);
        try {
            URL url;
            URL uRL = url = new URL(link);
            Charset charset = Charsets.UTF_8;
            byte[] byArray = TextStreamsKt.readBytes((URL)uRL);
            String json = new String(byArray, charset);
            jsonObject = (JsonObject)NineTBot.Companion.getGson().fromJson(json, JsonObject.class);
        }
        catch (IOException e) {
            String msg = e.getMessage();
            Regex rx = new Regex("HTTP response code: (\\d+)");
            String string = msg;
            Intrinsics.checkNotNull((Object)string);
            MatchResult match = Regex.find$default((Regex)rx, (CharSequence)string, (int)0, (int)2, null);
            if (match != null) {
                int code = Integer.parseInt((String)match.getGroupValues().get(1));
                ChatUtils.INSTANCE.info("Error getting stats for " + uuid + ": " + code);
            }
            jsonObject = null;
        }
        return jsonObject;
    }

    @Nullable
    public final String usernameToUUID(@NotNull String username) {
        URL url;
        Intrinsics.checkNotNullParameter((Object)username, (String)"username");
        URL uRL = url = new URL(Intrinsics.stringPlus((String)"https://api.mojang.com/users/profiles/minecraft/", (Object)username));
        Charset charset = Charsets.UTF_8;
        byte[] byArray = TextStreamsKt.readBytes((URL)uRL);
        String json = new String(byArray, charset);
        if (Intrinsics.areEqual((Object)json, (Object)"")) {
            return null;
        }
        JsonObject obj = (JsonObject)NineTBot.Companion.getGson().fromJson(json, JsonObject.class);
        return obj.get("id").getAsString();
    }
}

