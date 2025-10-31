package fk;

import com.uniqlo.sg.catalogue.R;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: HorizontalRulerMargin.kt */
/* loaded from: classes2.dex */
public final class h {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ h[] $VALUES;

    @NotNull
    public static final a Companion;
    public static final h FULL = new h("FULL", 0, "full", R.dimen.no_spacer);
    public static final h Inner = new h("Inner", 1, "inner", R.dimen.xm_spacing);
    private final int horizontalMargin;

    @NotNull
    private final String key;

    /* compiled from: HorizontalRulerMargin.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    private static final /* synthetic */ h[] $values() {
        return new h[]{FULL, Inner};
    }

    static {
        h[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private h(String str, int i10, String str2, int i11) {
        this.key = str2;
        this.horizontalMargin = i11;
    }

    @NotNull
    public static fs.a<h> getEntries() {
        return $ENTRIES;
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) $VALUES.clone();
    }

    public final int getHorizontalMargin() {
        return this.horizontalMargin;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }
}
