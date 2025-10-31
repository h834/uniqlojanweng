package a8;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LoginHashProviderImpl.kt */
/* loaded from: classes.dex */
public final class c0 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ c0[] $VALUES;

    @NotNull
    public static final a Companion;

    @NotNull
    private final String brand;

    @NotNull
    private final String code;
    public static final c0 UQ = new c0("UQ", 0, "uq", "1");
    public static final c0 PLST = new c0("PLST", 1, "pl", "2");
    public static final c0 OTHER = new c0("OTHER", 2, "", "0");

    /* compiled from: LoginHashProviderImpl.kt */
    /* loaded from: classes.dex */
    public static final class a {
    }

    private static final /* synthetic */ c0[] $values() {
        return new c0[]{UQ, PLST, OTHER};
    }

    static {
        c0[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private c0(String str, int i10, String str2, String str3) {
        this.brand = str2;
        this.code = str3;
    }

    @NotNull
    public static fs.a<c0> getEntries() {
        return $ENTRIES;
    }

    public static c0 valueOf(String str) {
        return (c0) Enum.valueOf(c0.class, str);
    }

    public static c0[] values() {
        return (c0[]) $VALUES.clone();
    }

    @NotNull
    public final String getBrand() {
        return this.brand;
    }

    @NotNull
    public final String getCode() {
        return this.code;
    }
}
