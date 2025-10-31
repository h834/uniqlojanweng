package com.fastretailing.data.product.entity.local;

import ag.x;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FavoriteProducts.kt */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f8087a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8088b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<ProductCache> f8089c;

    public a(int i10, int i11, @NotNull List<ProductCache> products) {
        Intrinsics.checkNotNullParameter(products, "products");
        this.f8087a = i10;
        this.f8088b = i11;
        this.f8089c = products;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f8087a == aVar.f8087a && this.f8088b == aVar.f8088b && Intrinsics.a(this.f8089c, aVar.f8089c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f8089c.hashCode() + x.c(this.f8088b, Integer.hashCode(this.f8087a) * 31, 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FavoriteProducts(totalCount=");
        sb2.append(this.f8087a);
        sb2.append(", unsyncedTotal=");
        sb2.append(this.f8088b);
        sb2.append(", products=");
        return x.j(sb2, this.f8089c, ')');
    }
}
