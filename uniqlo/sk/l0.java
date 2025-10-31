package sk;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class l0 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ l0[] $VALUES;

    @NotNull
    public static final a Companion;

    @NotNull
    private final String margins;
    public static final l0 WITH_MARGIN = new l0("WITH_MARGIN", 0, "withMargin");
    public static final l0 NO_MARGIN = new l0("NO_MARGIN", 1, "noMargin");

    /* compiled from: HomeBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    private static final /* synthetic */ l0[] $values() {
        return new l0[]{WITH_MARGIN, NO_MARGIN};
    }

    static {
        l0[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private l0(String str, int i10, String str2) {
        this.margins = str2;
    }

    @NotNull
    public static fs.a<l0> getEntries() {
        return $ENTRIES;
    }

    public static l0 valueOf(String str) {
        return (l0) Enum.valueOf(l0.class, str);
    }

    public static l0[] values() {
        return (l0[]) $VALUES.clone();
    }

    @NotNull
    public final String getMargins() {
        return this.margins;
    }
}
