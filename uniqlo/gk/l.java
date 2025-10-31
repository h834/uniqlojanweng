package gk;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DisplayedStoreType.kt */
/* loaded from: classes2.dex */
public final class l {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ l[] $VALUES;
    public static final l RECOMMEND = new l("RECOMMEND", 0);
    public static final l NEAREST = new l("NEAREST", 1);
    public static final l UNKNOWN = new l("UNKNOWN", 2);

    private static final /* synthetic */ l[] $values() {
        return new l[]{RECOMMEND, NEAREST, UNKNOWN};
    }

    static {
        l[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private l(String str, int i10) {
    }

    @NotNull
    public static fs.a<l> getEntries() {
        return $ENTRIES;
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) $VALUES.clone();
    }
}
