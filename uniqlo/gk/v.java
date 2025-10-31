package gk;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ReviewType.kt */
/* loaded from: classes2.dex */
public final class v {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ v[] $VALUES;
    public static final v TOP = new v("TOP", 0);
    public static final v LIST = new v("LIST", 1);
    public static final v MORE = new v("MORE", 2);

    private static final /* synthetic */ v[] $values() {
        return new v[]{TOP, LIST, MORE};
    }

    static {
        v[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private v(String str, int i10) {
    }

    @NotNull
    public static fs.a<v> getEntries() {
        return $ENTRIES;
    }

    public static v valueOf(String str) {
        return (v) Enum.valueOf(v.class, str);
    }

    public static v[] values() {
        return (v[]) $VALUES.clone();
    }
}
