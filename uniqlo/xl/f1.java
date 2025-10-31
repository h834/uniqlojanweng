package xl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReviewProductInfoBusinessModel.kt */
/* loaded from: classes2.dex */
public final class f1 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f35875a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f35876b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f35877c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f35878d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f35879e;

    public f1(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z10, boolean z11) {
        ag.x.l(str, "productId", str2, "productName", str3, "priceGroup");
        this.f35875a = str;
        this.f35876b = str2;
        this.f35877c = str3;
        this.f35878d = z10;
        this.f35879e = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f1)) {
            return false;
        }
        f1 f1Var = (f1) obj;
        if (Intrinsics.a(this.f35875a, f1Var.f35875a) && Intrinsics.a(this.f35876b, f1Var.f35876b) && Intrinsics.a(this.f35877c, f1Var.f35877c) && this.f35878d == f1Var.f35878d && this.f35879e == f1Var.f35879e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f35879e) + a0.f.d(this.f35878d, a0.a.d(this.f35877c, a0.a.d(this.f35876b, this.f35875a.hashCode() * 31, 31), 31), 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ReviewProductInfoBusinessModel(productId=");
        sb2.append(this.f35875a);
        sb2.append(", productName=");
        sb2.append(this.f35876b);
        sb2.append(", priceGroup=");
        sb2.append(this.f35877c);
        sb2.append(", isFlower=");
        sb2.append(this.f35878d);
        sb2.append(", writeReviewAvailable=");
        return a0.f.m(sb2, this.f35879e, ")");
    }
}
