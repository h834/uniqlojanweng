package zk;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LiveStationDestination.kt */
/* loaded from: classes2.dex */
public final class e {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ e[] $VALUES;

    @NotNull
    public static final a Companion;
    public static final e L1 = new e("L1", 0, "l1");
    public static final e L2 = new e("L2", 1, "l2");
    public static final e L3 = new e("L3", 2, "l3");
    public static final e L4 = new e("L4", 3, "l4");
    public static final e NO_LIVE_STATION = new e("NO_LIVE_STATION", 4, "no_live_station");

    @NotNull
    private final String destination;

    /* compiled from: LiveStationDestination.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    private static final /* synthetic */ e[] $values() {
        return new e[]{L1, L2, L3, L4, NO_LIVE_STATION};
    }

    static {
        e[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private e(String str, int i10, String str2) {
        this.destination = str2;
    }

    @NotNull
    public static fs.a<e> getEntries() {
        return $ENTRIES;
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) $VALUES.clone();
    }
}
