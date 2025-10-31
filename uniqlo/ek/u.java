package ek;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CmsERLayoutBusinessModel.kt */
/* loaded from: classes2.dex */
public final class u {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ u[] $VALUES;

    @NotNull
    public static final a Companion;
    public static final u LEFT = new u("LEFT", 0, "left");
    public static final u RIGHT = new u("RIGHT", 1, "right");

    @NotNull
    private final String dualPriceOriginalAlignment;

    /* compiled from: CmsERLayoutBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    private static final /* synthetic */ u[] $values() {
        return new u[]{LEFT, RIGHT};
    }

    static {
        u[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private u(String str, int i10, String str2) {
        this.dualPriceOriginalAlignment = str2;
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

    @NotNull
    public final String getDualPriceOriginalAlignment() {
        return this.dualPriceOriginalAlignment;
    }
}
