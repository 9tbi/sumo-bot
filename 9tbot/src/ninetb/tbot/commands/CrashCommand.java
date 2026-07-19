/*
 * 
 * Could not load the following classes:
 *  gg.essential.api.commands.Command
 *  gg.essential.api.commands.DefaultHandler
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.random.Random
 *  kotlin.ranges.IntRange
 *  kotlin.ranges.RangesKt
 */
package ninetb.tbot.commands;

import ninetb.tbot.utils.ChatUtils;
import gg.essential.api.commands.Command;
import gg.essential.api.commands.DefaultHandler;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

@Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007\u00a8\u0006\u0005"}, d2={"Lninetb/tbot/commands/CrashCommand;", "Lgg/essential/api/commands/Command;", "()V", "handle", "", "9tbot"})
public final class CrashCommand
extends Command {
    public CrashCommand() {
        super("crashbot", false, false, 6, null);
    }

    @DefaultHandler
    public final void handle() {
        ArrayList<Character> arrayList;
        ChatUtils.INSTANCE.info("Attempting to Crash Bot!");
        int n = 6;
        String string = "/ac I have good Melee Accuracy! ";
        ChatUtils chatUtils = ChatUtils.INSTANCE;
        ArrayList<Character> arrayList2 = new ArrayList<Character>(n);
        int n2 = 0;
        while (n2 < n) {
            int n3;
            int n4;
            int n5 = n4 = (n3 = n2++);
            arrayList = arrayList2;
            boolean bl = false;
            arrayList.add(Character.valueOf((char)RangesKt.random((IntRange)new IntRange(65, 126), (Random)((Random)Random.Default))));
        }
        arrayList = arrayList2;
        chatUtils.sendAsPlayer(Intrinsics.stringPlus((String)string, (Object)CollectionsKt.joinToString$default((Iterable)arrayList, (CharSequence)"", null, null, (int)0, null, null, (int)62, null)));
    }
}

