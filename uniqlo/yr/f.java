package yr;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Lazy.kt */
/* loaded from: classes2.dex */
public final class f {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ f[] $VALUES;
    public static final f SYNCHRONIZED = new f("SYNCHRONIZED", 0);
    public static final f PUBLICATION = new f("PUBLICATION", 1);
    public static final f NONE = new f("NONE", 2);

    private static final /* synthetic */ f[] $values() {
        return new f[]{SYNCHRONIZED, PUBLICATION, NONE};
    }

    static {
        f[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private f(String str, int i10) {
    }

    @NotNull
    public static fs.a<f> getEntries() {
        return $ENTRIES;
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) $VALUES.clone();
    }
}
