package sk;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class q0 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ q0[] $VALUES;

    @NotNull
    public static final a Companion;

    @NotNull
    private final String type;
    public static final q0 DEFAULT = new q0("DEFAULT", 0, "default");
    public static final q0 WITH_PRICE = new q0("WITH_PRICE", 1, "withPrice");
    public static final q0 SUBCATEGORY = new q0("SUBCATEGORY", 2, "subcategory");
    public static final q0 WITH_DUAL_PRICE_ORIGINAL = new q0("WITH_DUAL_PRICE_ORIGINAL", 3, "withDualPriceOriginal");

    /* compiled from: HomeBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    private static final /* synthetic */ q0[] $values() {
        return new q0[]{DEFAULT, WITH_PRICE, SUBCATEGORY, WITH_DUAL_PRICE_ORIGINAL};
    }

    static {
        q0[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private q0(String str, int i10, String str2) {
        this.type = str2;
    }

    @NotNull
    public static fs.a<q0> getEntries() {
        return $ENTRIES;
    }

    public static q0 valueOf(String str) {
        return (q0) Enum.valueOf(q0.class, str);
    }

    public static q0[] values() {
        return (q0[]) $VALUES.clone();
    }

    @NotNull
    public final String getType() {
        return this.type;
    }
}
