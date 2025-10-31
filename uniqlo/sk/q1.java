package sk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class q1 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f31047a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f31048b;

    public q1(@NotNull String productId, @NotNull String priceGroup) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(priceGroup, "priceGroup");
        this.f31047a = productId;
        this.f31048b = priceGroup;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q1)) {
            return false;
        }
        q1 q1Var = (q1) obj;
        if (Intrinsics.a(this.f31047a, q1Var.f31047a) && Intrinsics.a(this.f31048b, q1Var.f31048b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f31048b.hashCode() + (this.f31047a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProductIdWithPriceGroup(productId=");
        sb2.append(this.f31047a);
        sb2.append(", priceGroup=");
        return a0.a.n(sb2, this.f31048b, ")");
    }
}
