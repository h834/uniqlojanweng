package rl;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: OrderStatusBusinessModel.kt */
/* loaded from: classes2.dex */
public final class g {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ g[] $VALUES;

    @NotNull
    public static final a Companion;

    @NotNull
    private final String apiVal;
    public static final g COD = new g("COD", 0, "COD");
    public static final g PAY_LATER = new g("PAY_LATER", 1, "PAY_LATER");
    public static final g PAYPAY = new g("PAYPAY", 2, "PAYPAY");
    public static final g D_PAY = new g("D_PAY", 3, "D_PAY");
    public static final g CREDIT_CARD = new g("CREDIT_CARD", 4, "CREDIT_CARD");
    public static final g PAY_AT_STORE = new g("PAY_AT_STORE", 5, "STORE_PAYMENT");
    public static final g UNDEFINED = new g("UNDEFINED", 6, "");

    /* compiled from: OrderStatusBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    private static final /* synthetic */ g[] $values() {
        return new g[]{COD, PAY_LATER, PAYPAY, D_PAY, CREDIT_CARD, PAY_AT_STORE, UNDEFINED};
    }

    static {
        g[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private g(String str, int i10, String str2) {
        this.apiVal = str2;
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

    @NotNull
    public final String getApiVal() {
        return this.apiVal;
    }
}
