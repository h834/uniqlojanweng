package pk;

import kotlin.jvm.internal.Intrinsics;
import lj.o0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FavoriteSizeAndPldItem.kt */
/* loaded from: classes2.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final String f27581a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f27582b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f27583c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f27584d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f27585e;

    /* renamed from: f, reason: collision with root package name */
    public final b f27586f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f27587g;

    public p(String str, @NotNull String code, @NotNull String displayCode, boolean z10, boolean z11, b bVar) {
        boolean z12;
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(displayCode, "displayCode");
        this.f27581a = str;
        this.f27582b = code;
        this.f27583c = displayCode;
        this.f27584d = z10;
        this.f27585e = z11;
        this.f27586f = bVar;
        if (bVar != null && o0.f(bVar.f27545a)) {
            z12 = true;
        } else {
            z12 = false;
        }
        this.f27587g = z12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        if (Intrinsics.a(this.f27581a, pVar.f27581a) && Intrinsics.a(this.f27582b, pVar.f27582b) && Intrinsics.a(this.f27583c, pVar.f27583c) && this.f27584d == pVar.f27584d && this.f27585e == pVar.f27585e && Intrinsics.a(this.f27586f, pVar.f27586f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i10 = 0;
        String str = this.f27581a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int d5 = a0.f.d(this.f27585e, a0.f.d(this.f27584d, a0.a.d(this.f27583c, a0.a.d(this.f27582b, hashCode * 31, 31), 31), 31), 31);
        b bVar = this.f27586f;
        if (bVar != null) {
            i10 = bVar.hashCode();
        }
        return d5 + i10;
    }

    @NotNull
    public final String toString() {
        return "FavoriteSizeAndPldItem(name=" + this.f27581a + ", code=" + this.f27582b + ", displayCode=" + this.f27583c + ", isFavorite=" + this.f27584d + ", hidden=" + this.f27585e + ", pld=" + this.f27586f + ")";
    }
}
