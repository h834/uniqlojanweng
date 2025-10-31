package sk;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class y0 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ y0[] $VALUES;

    @NotNull
    public static final a Companion;

    @NotNull
    private final String type;
    public static final y0 DEFAULT = new y0("DEFAULT", 0, "default");
    public static final y0 NORMAL = new y0("NORMAL", 1, "normal");
    public static final y0 WITH_PRICE = new y0("WITH_PRICE", 2, "withPrice");
    public static final y0 SEPARATE_NORMAL = new y0("SEPARATE_NORMAL", 3, "separateNormal");
    public static final y0 SEPARATE_WITH_PRICE = new y0("SEPARATE_WITH_PRICE", 4, "separateWithPrice");
    public static final y0 WITH_DUAL_PRICE_ORIGINAL = new y0("WITH_DUAL_PRICE_ORIGINAL", 5, "withDualPriceOriginal");

    /* compiled from: HomeBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    private static final /* synthetic */ y0[] $values() {
        return new y0[]{DEFAULT, NORMAL, WITH_PRICE, SEPARATE_NORMAL, SEPARATE_WITH_PRICE, WITH_DUAL_PRICE_ORIGINAL};
    }

    static {
        y0[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private y0(String str, int i10, String str2) {
        this.type = str2;
    }

    @NotNull
    public static fs.a<y0> getEntries() {
        return $ENTRIES;
    }

    public static y0 valueOf(String str) {
        return (y0) Enum.valueOf(y0.class, str);
    }

    public static y0[] values() {
        return (y0[]) $VALUES.clone();
    }

    @NotNull
    public final String getType() {
        return this.type;
    }
}
