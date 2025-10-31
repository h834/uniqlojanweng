package sk;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class y {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ y[] $VALUES;

    @NotNull
    public static final a Companion;
    private final String key;

    @NotNull
    private final xl.e1 value;
    public static final y USER = new y("USER", 0, "user", xl.e1.HINT);
    public static final y OFFICIAL = new y("OFFICIAL", 1, "official", xl.e1.BOOK);

    /* compiled from: HomeBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    private static final /* synthetic */ y[] $values() {
        return new y[]{USER, OFFICIAL};
    }

    static {
        y[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private y(String str, int i10, String str2, xl.e1 e1Var) {
        this.key = str2;
        this.value = e1Var;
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

    public final String getKey() {
        return this.key;
    }

    @NotNull
    public final xl.e1 getValue() {
        return this.value;
    }
}
