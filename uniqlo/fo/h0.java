package fo;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductDataItem.kt */
/* loaded from: classes2.dex */
public final class h0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f14085a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f14086b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f14087c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f14088d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f14089e;

    public h0(@NotNull String l2Id, @NotNull String productName, @NotNull String price, @NotNull String productId, @NotNull String l1Id) {
        Intrinsics.checkNotNullParameter(l2Id, "l2Id");
        Intrinsics.checkNotNullParameter(productName, "productName");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(l1Id, "l1Id");
        this.f14085a = l2Id;
        this.f14086b = productName;
        this.f14087c = price;
        this.f14088d = productId;
        this.f14089e = l1Id;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        if (Intrinsics.a(this.f14085a, h0Var.f14085a) && Intrinsics.a(this.f14086b, h0Var.f14086b) && Intrinsics.a(this.f14087c, h0Var.f14087c) && Intrinsics.a(this.f14088d, h0Var.f14088d) && Intrinsics.a(this.f14089e, h0Var.f14089e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f14089e.hashCode() + a0.a.d(this.f14088d, a0.a.d(this.f14087c, a0.a.d(this.f14086b, this.f14085a.hashCode() * 31, 31), 31), 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProductDataItem(l2Id=");
        sb2.append(this.f14085a);
        sb2.append(", productName=");
        sb2.append(this.f14086b);
        sb2.append(", price=");
        sb2.append(this.f14087c);
        sb2.append(", productId=");
        sb2.append(this.f14088d);
        sb2.append(", l1Id=");
        return a0.a.n(sb2, this.f14089e, ")");
    }
}
