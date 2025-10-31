package xl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductPldItem.kt */
/* loaded from: classes2.dex */
public final class t0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f36116a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f36117b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f36118c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f36119d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f36120e;

    public t0(String str, @NotNull String code, @NotNull String displayCode, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(displayCode, "displayCode");
        this.f36116a = str;
        this.f36117b = code;
        this.f36118c = displayCode;
        this.f36119d = z10;
        this.f36120e = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        if (Intrinsics.a(this.f36116a, t0Var.f36116a) && Intrinsics.a(this.f36117b, t0Var.f36117b) && Intrinsics.a(this.f36118c, t0Var.f36118c) && this.f36119d == t0Var.f36119d && this.f36120e == t0Var.f36120e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        String str = this.f36116a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return Boolean.hashCode(this.f36120e) + a0.f.d(this.f36119d, a0.a.d(this.f36118c, a0.a.d(this.f36117b, hashCode * 31, 31), 31), 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProductPldItem(name=");
        sb2.append(this.f36116a);
        sb2.append(", code=");
        sb2.append(this.f36117b);
        sb2.append(", displayCode=");
        sb2.append(this.f36118c);
        sb2.append(", hidden=");
        sb2.append(this.f36119d);
        sb2.append(", isAvailable=");
        return a0.f.m(sb2, this.f36120e, ")");
    }
}
