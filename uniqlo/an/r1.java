package an;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SupportedBrand.kt */
/* loaded from: classes2.dex */
public final class r1 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ r1[] $VALUES;

    @NotNull
    public static final a Companion;

    @NotNull
    private static final r1 DEFAULT;
    public static final r1 PL;
    public static final r1 UQ;

    @NotNull
    private final String code;

    /* compiled from: SupportedBrand.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    private static final /* synthetic */ r1[] $values() {
        return new r1[]{UQ, PL};
    }

    static {
        r1 r1Var = new r1("UQ", 0, "uq");
        UQ = r1Var;
        r1 r1Var2 = new r1("PL", 1, "pl");
        PL = r1Var2;
        r1[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
        Intrinsics.checkNotNullParameter("uq", "code");
        if (!Intrinsics.a("uq", r1Var.getCode())) {
            if (Intrinsics.a("uq", r1Var2.getCode())) {
                r1Var = r1Var2;
            } else {
                throw new UnsupportedOperationException("No definition found for code: uq.");
            }
        }
        DEFAULT = r1Var;
    }

    private r1(String str, int i10, String str2) {
        this.code = str2;
    }

    @NotNull
    public static fs.a<r1> getEntries() {
        return $ENTRIES;
    }

    public static r1 valueOf(String str) {
        return (r1) Enum.valueOf(r1.class, str);
    }

    public static r1[] values() {
        return (r1[]) $VALUES.clone();
    }

    @NotNull
    public final String getCode() {
        return this.code;
    }
}
