package xl;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PDPBannerBusinessModel.kt */
/* loaded from: classes2.dex */
public final class p1 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ p1[] $VALUES;

    @NotNull
    public static final a Companion;
    public static final p1 STATIC = new p1("STATIC", 0, "static");
    public static final p1 WITH_LINK = new p1("WITH_LINK", 1, "withLink");

    @NotNull
    private final String value;

    /* compiled from: PDPBannerBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    private static final /* synthetic */ p1[] $values() {
        return new p1[]{STATIC, WITH_LINK};
    }

    static {
        p1[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private p1(String str, int i10, String str2) {
        this.value = str2;
    }

    @NotNull
    public static fs.a<p1> getEntries() {
        return $ENTRIES;
    }

    public static p1 valueOf(String str) {
        return (p1) Enum.valueOf(p1.class, str);
    }

    public static p1[] values() {
        return (p1[]) $VALUES.clone();
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
