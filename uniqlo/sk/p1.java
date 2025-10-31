package sk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.m;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class p1 extends m {

    /* renamed from: c, reason: collision with root package name */
    public final m.a f31041c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public String f31042d;

    /* renamed from: e, reason: collision with root package name */
    public String f31043e;

    /* renamed from: f, reason: collision with root package name */
    public String f31044f;

    /* renamed from: i, reason: collision with root package name */
    public String f31045i;

    /* renamed from: p, reason: collision with root package name */
    public final String f31046p;

    public p1() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p1)) {
            return false;
        }
        p1 p1Var = (p1) obj;
        if (Intrinsics.a(this.f31041c, p1Var.f31041c) && Intrinsics.a(this.f31042d, p1Var.f31042d) && Intrinsics.a(this.f31043e, p1Var.f31043e) && Intrinsics.a(this.f31044f, p1Var.f31044f) && Intrinsics.a(this.f31045i, p1Var.f31045i)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int i10 = 0;
        m.a aVar = this.f31041c;
        if (aVar == null) {
            hashCode = 0;
        } else {
            hashCode = aVar.hashCode();
        }
        int d5 = a0.a.d(this.f31042d, hashCode * 31, 31);
        String str = this.f31043e;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i11 = (d5 + hashCode2) * 31;
        String str2 = this.f31044f;
        if (str2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str2.hashCode();
        }
        int i12 = (i11 + hashCode3) * 31;
        String str3 = this.f31045i;
        if (str3 != null) {
            i10 = str3.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public final String toString() {
        String str = this.f31042d;
        String str2 = this.f31043e;
        String str3 = this.f31044f;
        String str4 = this.f31045i;
        StringBuilder sb2 = new StringBuilder("ProductDestination(dest=");
        sb2.append(this.f31041c);
        sb2.append(", productId=");
        sb2.append(str);
        sb2.append(", l1Id=");
        ag.x.m(sb2, str2, ", l2Id=", str3, ", priceGroupSequence=");
        return a0.a.n(sb2, str4, ")");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(int i10) {
        super(null);
        Intrinsics.checkNotNullParameter("", "productId");
        this.f31041c = null;
        this.f31042d = "";
        this.f31043e = null;
        this.f31044f = "";
        this.f31045i = null;
        this.f31046p = null;
    }
}
