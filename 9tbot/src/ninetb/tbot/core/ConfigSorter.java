/*
 * 
 * Could not load the following classes:
 *  gg.essential.vigilance.data.Category
 *  gg.essential.vigilance.data.SortingBehavior
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.comparisons.ComparisonsKt
 *  org.jetbrains.annotations.NotNull
 */
package ninetb.tbot.core;

import gg.essential.vigilance.data.Category;
import gg.essential.vigilance.data.SortingBehavior;
import java.util.ArrayList;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 6, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u001c\u0010\u0007\u001a\u0016\u0012\u0006\b\u0000\u0012\u00020\t0\bj\n\u0012\u0006\b\u0000\u0012\u00020\t`\nH\u0016R\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lninetb/tbot/core/ConfigSorter;", "Lgg/essential/vigilance/data/SortingBehavior;", "()V", "items", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "getCategoryComparator", "Ljava/util/Comparator;", "Lgg/essential/vigilance/data/Category;", "Lkotlin/Comparator;", "9tbot"})
public final class ConfigSorter
extends SortingBehavior {
    @NotNull
    private final ArrayList<String> items;

    public ConfigSorter() {
        Object[] objectArray = new String[]{"General", "Combat", "Queue Dodging", "Auto Requeue", "AutoGG", "Webhook", "Misc", "HUD"};
        this.items = CollectionsKt.arrayListOf((Object[])objectArray);
    }

    @NotNull
    public Comparator<? super Category> getCategoryComparator() {
        return new Comparator(this){
            final /* synthetic */ ConfigSorter this$0;
            {
                this.this$0 = configSorter;
            }

            public final int compare(T a, T b) {
                Category it = (Category)a;
                boolean bl = false;
                Comparable comparable = Integer.valueOf(ConfigSorter.access$getItems$p(this.this$0).indexOf(it.getName()));
                it = (Category)b;
                Comparable comparable2 = comparable;
                bl = false;
                return ComparisonsKt.compareValues((Comparable)comparable2, (Comparable)Integer.valueOf(ConfigSorter.access$getItems$p(this.this$0).indexOf(it.getName())));
            }
        };
    }

    public static final /* synthetic */ ArrayList access$getItems$p(ConfigSorter $this) {
        return $this.items;
    }
}

