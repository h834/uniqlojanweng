package an;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SupportedRegion.kt */
/* loaded from: classes2.dex */
public final class s1 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ s1[] $VALUES;

    @NotNull
    public static final a Companion;

    @NotNull
    private static final s1 DEFAULT;

    @NotNull
    private final String code;
    public static final s1 CA = new s1("CA", 0, "ca");
    public static final s1 JP = new s1("JP", 1, "jp");
    public static final s1 PH = new s1("PH", 2, "ph");
    public static final s1 SG = new s1("SG", 3, "sg");
    public static final s1 MY = new s1("MY", 4, "my");
    public static final s1 AU = new s1("AU", 5, "au");
    public static final s1 TH = new s1("TH", 6, "th");
    public static final s1 IN = new s1("IN", 7, "in");
    public static final s1 ID = new s1("ID", 8, "id");
    public static final s1 VN = new s1("VN", 9, "vn");
    public static final s1 US = new s1("US", 10, "us");

    /* compiled from: SupportedRegion.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        @NotNull
        public static s1 a(@NotNull String code) {
            Intrinsics.checkNotNullParameter(code, "code");
            s1 s1Var = s1.CA;
            if (!Intrinsics.a(code, s1Var.getCode())) {
                s1Var = s1.JP;
                if (!Intrinsics.a(code, s1Var.getCode())) {
                    s1Var = s1.PH;
                    if (!Intrinsics.a(code, s1Var.getCode())) {
                        s1Var = s1.SG;
                        if (!Intrinsics.a(code, s1Var.getCode())) {
                            s1Var = s1.MY;
                            if (!Intrinsics.a(code, s1Var.getCode())) {
                                s1Var = s1.AU;
                                if (!Intrinsics.a(code, s1Var.getCode())) {
                                    s1Var = s1.TH;
                                    if (!Intrinsics.a(code, s1Var.getCode())) {
                                        s1Var = s1.IN;
                                        if (!Intrinsics.a(code, s1Var.getCode())) {
                                            s1Var = s1.ID;
                                            if (!Intrinsics.a(code, s1Var.getCode())) {
                                                s1Var = s1.VN;
                                                if (!Intrinsics.a(code, s1Var.getCode())) {
                                                    s1Var = s1.US;
                                                    if (!Intrinsics.a(code, s1Var.getCode())) {
                                                        throw new UnsupportedOperationException(a0.f.i("No definition found for code: ", code, "."));
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return s1Var;
        }
    }

    private static final /* synthetic */ s1[] $values() {
        return new s1[]{CA, JP, PH, SG, MY, AU, TH, IN, ID, VN, US};
    }

    static {
        s1[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
        DEFAULT = a.a("sg");
    }

    private s1(String str, int i10, String str2) {
        this.code = str2;
    }

    @NotNull
    public static fs.a<s1> getEntries() {
        return $ENTRIES;
    }

    public static s1 valueOf(String str) {
        return (s1) Enum.valueOf(s1.class, str);
    }

    public static s1[] values() {
        return (s1[]) $VALUES.clone();
    }

    @NotNull
    public final String getCode() {
        return this.code;
    }
}
