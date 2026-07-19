/*
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.io.CloseableKt
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package ninetb.tbot.utils;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006J>\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0011J6\u0010\u0012\u001a\u00020\f2.\u0010\u000b\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00140\u0013j\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0014`\u0015J\u0016\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0006J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0004\u00a8\u0006\u001d"}, d2={"Lninetb/tbot/utils/WebHook;", "", "()V", "buildAuthor", "Lcom/google/gson/JsonObject;", "name", "", "icon", "buildEmbed", "title", "description", "fields", "Lcom/google/gson/JsonArray;", "footer", "author", "thumbnail", "color", "", "buildFields", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "buildFooter", "text", "buildThumbnail", "url", "sendEmbed", "", "embed", "9tbot"})
public final class WebHook {
    @NotNull
    public static final WebHook INSTANCE = new WebHook();

    private WebHook() {
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void sendEmbed(@NotNull String url, @NotNull JsonObject embed) {
        Intrinsics.checkNotNullParameter((Object)url, (String)"url");
        Intrinsics.checkNotNullParameter((Object)embed, (String)"embed");
        JsonObject body = new JsonObject();
        body.addProperty("content", "");
        body.addProperty("username", "9tbot");
        JsonArray arr = new JsonArray();
        arr.add((JsonElement)embed);
        body.add("embeds", (JsonElement)arr);
        System.out.println((Object)"Sending webhook with body...");
        System.out.println((Object)body.toString());
        URL url2 = new URL(url);
        URLConnection uRLConnection = url2.openConnection();
        if (uRLConnection == null) {
            throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.HttpsURLConnection");
        }
        HttpsURLConnection conn = (HttpsURLConnection)uRLConnection;
        try {
            conn.addRequestProperty("Content-Type", "application/json");
            conn.addRequestProperty("User-Agent", "9tbotWebhook");
            conn.setDoOutput(true);
            conn.setRequestMethod("POST");
            Closeable closeable = new DataOutputStream(conn.getOutputStream());
            Throwable throwable = null;
            try {
                DataOutputStream it = (DataOutputStream)closeable;
                boolean bl = false;
                it.writeBytes(body.toString());
                it = Unit.INSTANCE;
            }
            catch (Throwable it) {
                throwable = it;
                throw it;
            }
            finally {
                CloseableKt.closeFinally((Closeable)closeable, (Throwable)throwable);
            }
            closeable = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            throwable = null;
            try {
                BufferedReader bf = (BufferedReader)closeable;
                boolean bl = false;
                String line = null;
                while (true) {
                    String string;
                    String it = string = bf.readLine();
                    boolean bl2 = false;
                    line = it;
                    if (string == null) break;
                    System.out.println((Object)line);
                }
                Unit unit = Unit.INSTANCE;
            }
            catch (Throwable throwable2) {
                throwable = throwable2;
                throw throwable2;
            }
            finally {
                CloseableKt.closeFinally((Closeable)closeable, (Throwable)throwable);
            }
        }
        catch (Exception e) {
            System.out.println((Object)"bruh");
            System.out.println((Object)conn.getResponseMessage());
            System.out.println(conn.getErrorStream());
            e.printStackTrace();
        }
    }

    @NotNull
    public final JsonObject buildEmbed(@NotNull String title, @NotNull String description, @NotNull JsonArray fields, @NotNull JsonObject footer, @NotNull JsonObject author, @NotNull JsonObject thumbnail, int color) {
        Intrinsics.checkNotNullParameter((Object)title, (String)"title");
        Intrinsics.checkNotNullParameter((Object)description, (String)"description");
        Intrinsics.checkNotNullParameter((Object)fields, (String)"fields");
        Intrinsics.checkNotNullParameter((Object)footer, (String)"footer");
        Intrinsics.checkNotNullParameter((Object)author, (String)"author");
        Intrinsics.checkNotNullParameter((Object)thumbnail, (String)"thumbnail");
        JsonObject obj = new JsonObject();
        obj.addProperty("title", title);
        if (!Intrinsics.areEqual((Object)description, (Object)"")) {
            obj.addProperty("description", description);
        }
        obj.addProperty("color", (Number)color);
        obj.add("footer", (JsonElement)footer);
        obj.add("author", (JsonElement)author);
        obj.add("thumbnail", (JsonElement)thumbnail);
        obj.add("fields", (JsonElement)fields);
        return obj;
    }

    @NotNull
    public final JsonArray buildFields(@NotNull ArrayList<Map<String, String>> fields) {
        Intrinsics.checkNotNullParameter(fields, (String)"fields");
        JsonArray arr = new JsonArray();
        for (Map<String, String> field : fields) {
            JsonObject obj = new JsonObject();
            obj.addProperty("name", field.get("name"));
            obj.addProperty("value", field.get("value"));
            obj.addProperty("inline", Boolean.valueOf(Intrinsics.areEqual((Object)field.get("inline"), (Object)"true")));
            arr.add((JsonElement)obj);
        }
        return arr;
    }

    @NotNull
    public final JsonObject buildAuthor(@NotNull String name, @NotNull String icon) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)icon, (String)"icon");
        JsonObject obj = new JsonObject();
        obj.addProperty("name", name);
        obj.addProperty("icon_url", icon);
        return obj;
    }

    @NotNull
    public final JsonObject buildThumbnail(@NotNull String url) {
        Intrinsics.checkNotNullParameter((Object)url, (String)"url");
        JsonObject obj = new JsonObject();
        obj.addProperty("url", url);
        return obj;
    }

    @NotNull
    public final JsonObject buildFooter(@NotNull String text, @NotNull String icon) {
        Intrinsics.checkNotNullParameter((Object)text, (String)"text");
        Intrinsics.checkNotNullParameter((Object)icon, (String)"icon");
        JsonObject obj = new JsonObject();
        obj.addProperty("text", text);
        obj.addProperty("icon_url", icon);
        return obj;
    }
}

