package p9;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CardListMode.kt */
/* loaded from: classes.dex */
public final class q {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ q[] $VALUES;
    public static final q MODE_LOADING = new q("MODE_LOADING", 0);
    public static final q MODE_PAYMENT_FEATURE_DISABLE = new q("MODE_PAYMENT_FEATURE_DISABLE", 1);
    public static final q MODE_LOGIN = new q("MODE_LOGIN", 2);
    public static final q MODE_REGISTER = new q("MODE_REGISTER", 3);
    public static final q MODE_ERROR = new q("MODE_ERROR", 4);
    public static final q MODE_NORMAL = new q("MODE_NORMAL", 5);

    private static final /* synthetic */ q[] $values() {
        return new q[]{MODE_LOADING, MODE_PAYMENT_FEATURE_DISABLE, MODE_LOGIN, MODE_REGISTER, MODE_ERROR, MODE_NORMAL};
    }

    static {
        q[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private q(String str, int i10) {
    }

    @NotNull
    public static fs.a<q> getEntries() {
        return $ENTRIES;
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) $VALUES.clone();
    }
}
