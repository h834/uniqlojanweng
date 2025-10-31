package wm;

import com.uniqlo.sg.catalogue.R;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FilterState.kt */
/* loaded from: classes2.dex */
public final class g {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ g[] $VALUES;
    private final int titleResId;
    public static final g ALL = new g("ALL", 0, R.string.text_all);
    public static final g WOMEN = new g("WOMEN", 1, R.string.text_styling_book_gender_menu_women);
    public static final g MEN = new g("MEN", 2, R.string.text_styling_book_gender_menu_men);
    public static final g KIDS_BABY = new g("KIDS_BABY", 3, R.string.text_styling_book_gender_menu_kids_and_baby);

    private static final /* synthetic */ g[] $values() {
        return new g[]{ALL, WOMEN, MEN, KIDS_BABY};
    }

    static {
        g[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private g(String str, int i10, int i11) {
        this.titleResId = i11;
    }

    @NotNull
    public static fs.a<g> getEntries() {
        return $ENTRIES;
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) $VALUES.clone();
    }

    public final int getTitleResId() {
        return this.titleResId;
    }
}
