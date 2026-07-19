/*
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  net.minecraft.item.ItemStack
 *  org.jetbrains.annotations.NotNull
 */
package ninetb.tbot.bot.player;

import ninetb.tbot.NineTBot;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\n\u00a8\u0006\u000e"}, d2={"Lninetb/tbot/bot/player/Inventory;", "", "()V", "hasItem", "", "item", "", "setInvItem", "setInvItemByDamage", "itemDamage", "", "setInvSlot", "", "slot", "9tbot"})
public final class Inventory {
    @NotNull
    public static final Inventory INSTANCE = new Inventory();

    private Inventory() {
    }

    public final boolean setInvItem(@NotNull String item) {
        Intrinsics.checkNotNullParameter((Object)item, (String)"item");
        String string = item.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"this as java.lang.String).toLowerCase(Locale.ROOT)");
        String _item = string;
        if (NineTBot.Companion.getMc().field_71439_g != null && NineTBot.Companion.getMc().field_71439_g.field_71071_by != null) {
            int n = 0;
            while (n < 9) {
                int i2;
                ItemStack stack;
                if ((stack = NineTBot.Companion.getMc().field_71439_g.field_71071_by.func_70301_a(i2 = n++)) == null) continue;
                String string2 = stack.func_77977_a();
                Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"stack.unlocalizedName");
                String string3 = string2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"this as java.lang.String).toLowerCase(Locale.ROOT)");
                if (!StringsKt.contains$default((CharSequence)string3, (CharSequence)_item, (boolean)false, (int)2, null)) continue;
                NineTBot.Companion.getMc().field_71439_g.field_71071_by.field_70461_c = i2;
                return true;
            }
        }
        return false;
    }

    public final boolean setInvItemByDamage(int itemDamage) {
        if (NineTBot.Companion.getMc().field_71439_g != null && NineTBot.Companion.getMc().field_71439_g.field_71071_by != null) {
            int n = 0;
            while (n < 9) {
                int i2;
                ItemStack stack;
                if ((stack = NineTBot.Companion.getMc().field_71439_g.field_71071_by.func_70301_a(i2 = n++)) == null || stack.func_77952_i() != itemDamage) continue;
                NineTBot.Companion.getMc().field_71439_g.field_71071_by.field_70461_c = i2;
                return true;
            }
        }
        return false;
    }

    public final void setInvSlot(int slot) {
        if (NineTBot.Companion.getMc().field_71439_g != null && NineTBot.Companion.getMc().field_71439_g.field_71071_by != null) {
            NineTBot.Companion.getMc().field_71439_g.field_71071_by.field_70461_c = slot;
        }
    }

    public final boolean hasItem(@NotNull String item) {
        Intrinsics.checkNotNullParameter((Object)item, (String)"item");
        ItemStack[] itemStackArray = item.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)itemStackArray, (String)"this as java.lang.String).toLowerCase(Locale.ROOT)");
        ItemStack[] _item = itemStackArray;
        if (NineTBot.Companion.getMc().field_71439_g != null) {
            itemStackArray = NineTBot.Companion.getMc().field_71439_g.func_70035_c();
            Intrinsics.checkNotNullExpressionValue((Object)itemStackArray, (String)"NineTBot.mc.thePlayer.getInventory()");
            for (ItemStack itemStack : itemStackArray) {
                String string = itemStack.func_77977_a();
                Intrinsics.checkNotNullExpressionValue((Object)string, (String)"itemStack.unlocalizedName");
                String string2 = string.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"this as java.lang.String).toLowerCase(Locale.ROOT)");
                if (!StringsKt.contains$default((CharSequence)string2, (CharSequence)((CharSequence)_item), (boolean)false, (int)2, null)) continue;
                return true;
            }
        }
        return false;
    }
}

