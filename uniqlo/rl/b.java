package rl;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: OrderStatusBusinessModel.kt */
/* loaded from: classes2.dex */
public final class b {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;

    @NotNull
    public static final a Companion;

    @NotNull
    private final String apiVal;
    public static final b NONE = new b("NONE", 0, "NONE");
    public static final b DATE = new b("DATE", 1, "DATE");
    public static final b TIME = new b("TIME", 2, "TIME");
    public static final b DATETIME = new b("DATETIME", 3, "BOTH");

    /* compiled from: OrderStatusBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    private static final /* synthetic */ b[] $values() {
        return new b[]{NONE, DATE, TIME, DATETIME};
    }

    static {
        b[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private b(String str, int i10, String str2) {
        this.apiVal = str2;
    }

    @NotNull
    public static fs.a<b> getEntries() {
        return $ENTRIES;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }
}
