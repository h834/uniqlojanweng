package jk;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CouponSection.kt */
/* loaded from: classes2.dex */
public final class y {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ y[] $VALUES;
    public static final y STORE = new y("STORE", 0);
    public static final y EC = new y("EC", 1);
    public static final y STORE_EC = new y("STORE_EC", 2);

    private static final /* synthetic */ y[] $values() {
        return new y[]{STORE, EC, STORE_EC};
    }

    static {
        y[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private y(String str, int i10) {
    }

    @NotNull
    public static fs.a<y> getEntries() {
        return $ENTRIES;
    }

    public static y valueOf(String str) {
        return (y) Enum.valueOf(y.class, str);
    }

    public static y[] values() {
        return (y[]) $VALUES.clone();
    }
}
