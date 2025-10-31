package xl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductColorItem.kt */
/* loaded from: classes2.dex */
public final class e0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f35857a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f35858b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f35859c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f35860d;

    /* renamed from: e, reason: collision with root package name */
    public final l0 f35861e;

    /* renamed from: f, reason: collision with root package name */
    public final String f35862f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f35863g;
    public final boolean h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final String f35864i;

    public e0(String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, l0 l0Var, String str5, boolean z10, boolean z11) {
        ag.x.l(str2, "code", str3, "displayCode", str4, "filterCode");
        this.f35857a = str;
        this.f35858b = str2;
        this.f35859c = str3;
        this.f35860d = str4;
        this.f35861e = l0Var;
        this.f35862f = str5;
        this.f35863g = z10;
        this.h = z11;
        this.f35864i = ag.x.h(str3, " ", str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        if (Intrinsics.a(this.f35857a, e0Var.f35857a) && Intrinsics.a(this.f35858b, e0Var.f35858b) && Intrinsics.a(this.f35859c, e0Var.f35859c) && Intrinsics.a(this.f35860d, e0Var.f35860d) && Intrinsics.a(this.f35861e, e0Var.f35861e) && Intrinsics.a(this.f35862f, e0Var.f35862f) && this.f35863g == e0Var.f35863g && this.h == e0Var.h) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int i10 = 0;
        String str = this.f35857a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int d5 = a0.a.d(this.f35860d, a0.a.d(this.f35859c, a0.a.d(this.f35858b, hashCode * 31, 31), 31), 31);
        l0 l0Var = this.f35861e;
        if (l0Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = l0Var.hashCode();
        }
        int i11 = (d5 + hashCode2) * 31;
        String str2 = this.f35862f;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return Boolean.hashCode(this.h) + a0.f.d(this.f35863g, (i11 + i10) * 31, 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProductColorItem(name=");
        sb2.append(this.f35857a);
        sb2.append(", code=");
        sb2.append(this.f35858b);
        sb2.append(", displayCode=");
        sb2.append(this.f35859c);
        sb2.append(", filterCode=");
        sb2.append(this.f35860d);
        sb2.append(", productImage=");
        sb2.append(this.f35861e);
        sb2.append(", chipUrl=");
        sb2.append(this.f35862f);
        sb2.append(", isAvailable=");
        sb2.append(this.f35863g);
        sb2.append(", isFavorite=");
        return a0.f.m(sb2, this.h, ")");
    }
}
