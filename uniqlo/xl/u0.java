package xl;

import org.jetbrains.annotations.NotNull;

/* compiled from: ProductBusinessModel.kt */
/* loaded from: classes2.dex */
public final class u0 {

    /* renamed from: a, reason: collision with root package name */
    public final float f36139a;

    /* renamed from: b, reason: collision with root package name */
    public final int f36140b;

    /* renamed from: c, reason: collision with root package name */
    public final float f36141c;

    /* renamed from: d, reason: collision with root package name */
    public final int f36142d;

    /* renamed from: e, reason: collision with root package name */
    public final int f36143e;

    /* renamed from: f, reason: collision with root package name */
    public final int f36144f;

    /* renamed from: g, reason: collision with root package name */
    public final int f36145g;
    public final int h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final String f36146i;

    public u0(float f10, int i10, float f11, int i11, int i12, int i13, int i14, int i15) {
        String valueOf;
        this.f36139a = f10;
        this.f36140b = i10;
        this.f36141c = f11;
        this.f36142d = i11;
        this.f36143e = i12;
        this.f36144f = i13;
        this.f36145g = i14;
        this.h = i15;
        if (i10 > 999) {
            valueOf = "999+";
        } else {
            valueOf = String.valueOf(i10);
        }
        this.f36146i = valueOf;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        if (Float.compare(this.f36139a, u0Var.f36139a) == 0 && this.f36140b == u0Var.f36140b && Float.compare(this.f36141c, u0Var.f36141c) == 0 && this.f36142d == u0Var.f36142d && this.f36143e == u0Var.f36143e && this.f36144f == u0Var.f36144f && this.f36145g == u0Var.f36145g && this.h == u0Var.h) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.h) + ag.x.c(this.f36145g, ag.x.c(this.f36144f, ag.x.c(this.f36143e, ag.x.c(this.f36142d, ag.x.b(this.f36141c, ag.x.c(this.f36140b, Float.hashCode(this.f36139a) * 31, 31), 31), 31), 31), 31), 31);
    }

    @NotNull
    public final String toString() {
        return "ProductRating(average=" + this.f36139a + ", totalCount=" + this.f36140b + ", fit=" + this.f36141c + ", starOneCount=" + this.f36142d + ", starTwoCount=" + this.f36143e + ", starThreeCount=" + this.f36144f + ", starFourCount=" + this.f36145g + ", starFiveCount=" + this.h + ")";
    }
}
