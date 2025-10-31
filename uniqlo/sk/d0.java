package sk;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class d0 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ d0[] $VALUES;

    @NotNull
    public static final a Companion;

    @NotNull
    private final String key;
    private final float ratio;
    public static final d0 SMALL = new d0("SMALL", 0, "small", 0.32142857f);
    public static final d0 LARGE = new d0("LARGE", 1, "large", 0.5f);

    /* compiled from: HomeBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    private static final /* synthetic */ d0[] $values() {
        return new d0[]{SMALL, LARGE};
    }

    static {
        d0[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private d0(String str, int i10, String str2, float f10) {
        this.key = str2;
        this.ratio = f10;
    }

    @NotNull
    public static fs.a<d0> getEntries() {
        return $ENTRIES;
    }

    public static d0 valueOf(String str) {
        return (d0) Enum.valueOf(d0.class, str);
    }

    public static d0[] values() {
        return (d0[]) $VALUES.clone();
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    public final float getRatio() {
        return this.ratio;
    }
}
