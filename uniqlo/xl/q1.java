package xl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductStylingBusinessModel.kt */
/* loaded from: classes2.dex */
public final class q1 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f36045a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f36046b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f36047c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f36048d;

    /* renamed from: e, reason: collision with root package name */
    public final Boolean f36049e;

    /* renamed from: f, reason: collision with root package name */
    public final String f36050f;

    /* compiled from: ProductStylingBusinessModel.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f36051a;

        static {
            int[] iArr = new int[an.s1.values().length];
            try {
                iArr[an.s1.CA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[an.s1.PH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f36051a = iArr;
        }
    }

    public q1(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, Boolean bool, String str5) {
        a0.a.t(str, "image", str2, "name", str3, "height", str4, "size");
        this.f36045a = str;
        this.f36046b = str2;
        this.f36047c = str3;
        this.f36048d = str4;
        this.f36049e = bool;
        this.f36050f = str5;
    }

    @NotNull
    public final String a() {
        q8.a1 a1Var = ac.g.f451b;
        if (a1Var != null) {
            int i10 = a.f36051a[lj.l0.a(a1Var).ordinal()];
            boolean z10 = false;
            String str = this.f36047c;
            if (i10 != 1 && i10 != 2) {
                if (str == null || kotlin.text.n.k(str)) {
                    z10 = true;
                }
                if (z10) {
                    return "-";
                }
                return str;
            }
            if (str == null || kotlin.text.n.k(str)) {
                z10 = true;
            }
            if (z10) {
                return "-'-\"";
            }
            return str;
        }
        Intrinsics.k("regionPreferences");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q1)) {
            return false;
        }
        q1 q1Var = (q1) obj;
        if (Intrinsics.a(this.f36045a, q1Var.f36045a) && Intrinsics.a(this.f36046b, q1Var.f36046b) && Intrinsics.a(this.f36047c, q1Var.f36047c) && Intrinsics.a(this.f36048d, q1Var.f36048d) && Intrinsics.a(this.f36049e, q1Var.f36049e) && Intrinsics.a(this.f36050f, q1Var.f36050f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int d5 = a0.a.d(this.f36048d, a0.a.d(this.f36047c, a0.a.d(this.f36046b, this.f36045a.hashCode() * 31, 31), 31), 31);
        int i10 = 0;
        Boolean bool = this.f36049e;
        if (bool == null) {
            hashCode = 0;
        } else {
            hashCode = bool.hashCode();
        }
        int i11 = (d5 + hashCode) * 31;
        String str = this.f36050f;
        if (str != null) {
            i10 = str.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("UserInfos(image=");
        sb2.append(this.f36045a);
        sb2.append(", name=");
        sb2.append(this.f36046b);
        sb2.append(", height=");
        sb2.append(this.f36047c);
        sb2.append(", size=");
        sb2.append(this.f36048d);
        sb2.append(", isFromInstagram=");
        sb2.append(this.f36049e);
        sb2.append(", userType=");
        return a0.a.n(sb2, this.f36050f, ")");
    }
}
