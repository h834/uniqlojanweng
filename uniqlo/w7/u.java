package w7;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Gender.kt */
/* loaded from: classes.dex */
public final class u {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ u[] $VALUES;

    @NotNull
    public static final a Companion;
    private final int value;

    @kh.b("0")
    public static final u MALE = new u("MALE", 0, 0);

    @kh.b("1")
    public static final u FEMALE = new u("FEMALE", 1, 1);

    private static final /* synthetic */ u[] $values() {
        return new u[]{MALE, FEMALE};
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [w7.u$a] */
    static {
        u[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new Object() { // from class: w7.u.a
        };
    }

    private u(String str, int i10, int i11) {
        this.value = i11;
    }

    @NotNull
    public static fs.a<u> getEntries() {
        return $ENTRIES;
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
