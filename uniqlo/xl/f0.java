package xl;

import org.jetbrains.annotations.NotNull;

/* compiled from: ProductFeatureFlags.kt */
/* loaded from: classes2.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f35867a;

    /* renamed from: b, reason: collision with root package name */
    public final int f35868b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f35869c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f35870d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f35871e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f35872f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f35873g;
    public final boolean h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f35874i;

    public f0(boolean z10, int i10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17) {
        this.f35867a = z10;
        this.f35868b = i10;
        this.f35869c = z11;
        this.f35870d = z12;
        this.f35871e = z13;
        this.f35872f = z14;
        this.f35873g = z15;
        this.h = z16;
        this.f35874i = z17;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        if (this.f35867a == f0Var.f35867a && this.f35868b == f0Var.f35868b && this.f35869c == f0Var.f35869c && this.f35870d == f0Var.f35870d && this.f35871e == f0Var.f35871e && this.f35872f == f0Var.f35872f && this.f35873g == f0Var.f35873g && this.h == f0Var.h && this.f35874i == f0Var.f35874i) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f35874i) + a0.f.d(this.h, a0.f.d(this.f35873g, a0.f.d(this.f35872f, a0.f.d(this.f35871e, a0.f.d(this.f35870d, a0.f.d(this.f35869c, ag.x.c(this.f35868b, Boolean.hashCode(this.f35867a) * 31, 31), 31), 31), 31), 31), 31), 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProductFeatureFlags(videoEnabled=");
        sb2.append(this.f35867a);
        sb2.append(", recommendStoreMaxNumber=");
        sb2.append(this.f35868b);
        sb2.append(", mySizeAssistTooltipEnabled=");
        sb2.append(this.f35869c);
        sb2.append(", pdpOrderAndPickEnable=");
        sb2.append(this.f35870d);
        sb2.append(", nextModelEnabled=");
        sb2.append(this.f35871e);
        sb2.append(", isPdpSizeChartEnabled=");
        sb2.append(this.f35872f);
        sb2.append(", isPdpMySizeAssistEnabled=");
        sb2.append(this.f35873g);
        sb2.append(", isPdpBackInStockEnabled=");
        sb2.append(this.h);
        sb2.append(", showPdpProductIdAtBottomOnImage=");
        return a0.f.m(sb2, this.f35874i, ")");
    }
}
