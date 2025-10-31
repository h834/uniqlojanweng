package fo;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ProductModelType.kt */
/* loaded from: classes2.dex */
public final class b2 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ b2[] $VALUES;
    public static final b2 NEXT = new b2("NEXT", 0);
    public static final b2 COLLECTION = new b2("COLLECTION", 1);

    private static final /* synthetic */ b2[] $values() {
        return new b2[]{NEXT, COLLECTION};
    }

    static {
        b2[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private b2(String str, int i10) {
    }

    @NotNull
    public static fs.a<b2> getEntries() {
        return $ENTRIES;
    }

    public static b2 valueOf(String str) {
        return (b2) Enum.valueOf(b2.class, str);
    }

    public static b2[] values() {
        return (b2[]) $VALUES.clone();
    }
}
