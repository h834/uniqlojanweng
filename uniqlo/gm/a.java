package gm;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FeedbackType.kt */
/* loaded from: classes2.dex */
public final class a {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    public static final a LIKE = new a("LIKE", 0);
    public static final a REPORT_ABUSE = new a("REPORT_ABUSE", 1);

    private static final /* synthetic */ a[] $values() {
        return new a[]{LIKE, REPORT_ABUSE};
    }

    static {
        a[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private a(String str, int i10) {
    }

    @NotNull
    public static fs.a<a> getEntries() {
        return $ENTRIES;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }
}
