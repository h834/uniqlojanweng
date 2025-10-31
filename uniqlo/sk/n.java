package sk;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class n {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ n[] $VALUES;

    @NotNull
    public static final a Companion;
    public static final n LEFT = new n("LEFT", 0, "left");
    public static final n RIGHT = new n("RIGHT", 1, "right");

    @NotNull
    private final String dualPriceOriginalAlignment;

    /* compiled from: HomeBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    private static final /* synthetic */ n[] $values() {
        return new n[]{LEFT, RIGHT};
    }

    static {
        n[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private n(String str, int i10, String str2) {
        this.dualPriceOriginalAlignment = str2;
    }

    @NotNull
    public static fs.a<n> getEntries() {
        return $ENTRIES;
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) $VALUES.clone();
    }

    @NotNull
    public final String getDualPriceOriginalAlignment() {
        return this.dualPriceOriginalAlignment;
    }
}
