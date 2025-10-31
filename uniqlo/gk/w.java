package gk;

import com.uniqlo.sg.catalogue.R;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SearchSort.kt */
/* loaded from: classes2.dex */
public final class w {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ w[] $VALUES;

    @NotNull
    public static final a Companion;
    private final int label;
    private final int value;
    public static final w RECOMMENDED = new w("RECOMMENDED", 0, 0, R.string.text_sort_byrecommend);
    public static final w NEW = new w("NEW", 1, 1, R.string.text_sort_bynew);
    public static final w LOWEST_PRICE = new w("LOWEST_PRICE", 2, 2, R.string.text_sort_bylowprice);
    public static final w HIGHEST_PRICE = new w("HIGHEST_PRICE", 3, 3, R.string.text_sort_byhightprice);
    public static final w RATING = new w("RATING", 4, 4, R.string.text_sort_byreview);

    /* compiled from: SearchSort.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    private static final /* synthetic */ w[] $values() {
        return new w[]{RECOMMENDED, NEW, LOWEST_PRICE, HIGHEST_PRICE, RATING};
    }

    static {
        w[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private w(String str, int i10, int i11, int i12) {
        this.value = i11;
        this.label = i12;
    }

    @NotNull
    public static fs.a<w> getEntries() {
        return $ENTRIES;
    }

    public static w valueOf(String str) {
        return (w) Enum.valueOf(w.class, str);
    }

    public static w[] values() {
        return (w[]) $VALUES.clone();
    }

    public final int getLabel() {
        return this.label;
    }

    public final int getValue() {
        return this.value;
    }
}
