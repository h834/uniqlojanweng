package zr;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AbstractIterator.kt */
/* loaded from: classes2.dex */
public final class p0 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ p0[] $VALUES;
    public static final p0 Ready = new p0("Ready", 0);
    public static final p0 NotReady = new p0("NotReady", 1);
    public static final p0 Done = new p0("Done", 2);
    public static final p0 Failed = new p0("Failed", 3);

    private static final /* synthetic */ p0[] $values() {
        return new p0[]{Ready, NotReady, Done, Failed};
    }

    static {
        p0[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private p0(String str, int i10) {
    }

    @NotNull
    public static fs.a<p0> getEntries() {
        return $ENTRIES;
    }

    public static p0 valueOf(String str) {
        return (p0) Enum.valueOf(p0.class, str);
    }

    public static p0[] values() {
        return (p0[]) $VALUES.clone();
    }
}
