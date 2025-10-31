package rl;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: OrderStatusBusinessModel.kt */
/* loaded from: classes2.dex */
public final class f {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ f[] $VALUES;

    @NotNull
    public static final a Companion;

    @NotNull
    private final String apiVal;
    public static final f HOME = new f("HOME", 0, "HOME");
    public static final f STORE = new f("STORE", 1, "STORE");
    public static final f CVS = new f("CVS", 2, "CVS");
    public static final f MAIL = new f("MAIL", 3, "MAIL");
    public static final f EU_PUDO = new f("EU_PUDO", 4, "EU_PUDO");
    public static final f UNDEFINED = new f("UNDEFINED", 5, "");

    /* compiled from: OrderStatusBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    private static final /* synthetic */ f[] $values() {
        return new f[]{HOME, STORE, CVS, MAIL, EU_PUDO, UNDEFINED};
    }

    static {
        f[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private f(String str, int i10, String str2) {
        this.apiVal = str2;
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
