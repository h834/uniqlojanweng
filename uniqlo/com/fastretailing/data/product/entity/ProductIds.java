package com.fastretailing.data.product.entity;

import a2.p;
import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductDetailResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductIds {

    /* renamed from: default, reason: not valid java name */
    @b("default")
    @NotNull
    private final List<String> f3default;

    @b("deprioritized")
    @NotNull
    private final List<String> deprioritized;

    @b("prioritized")
    @NotNull
    private final List<String> prioritized;

    public ProductIds(@NotNull List<String> prioritized, @NotNull List<String> list, @NotNull List<String> deprioritized) {
        Intrinsics.checkNotNullParameter(prioritized, "prioritized");
        Intrinsics.checkNotNullParameter(list, "default");
        Intrinsics.checkNotNullParameter(deprioritized, "deprioritized");
        this.prioritized = prioritized;
        this.f3default = list;
        this.deprioritized = deprioritized;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductIds copy$default(ProductIds productIds, List list, List list2, List list3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = productIds.prioritized;
        }
        if ((i10 & 2) != 0) {
            list2 = productIds.f3default;
        }
        if ((i10 & 4) != 0) {
            list3 = productIds.deprioritized;
        }
        return productIds.copy(list, list2, list3);
    }

    @NotNull
    public final List<String> component1() {
        return this.prioritized;
    }

    @NotNull
    public final List<String> component2() {
        return this.f3default;
    }

    @NotNull
    public final List<String> component3() {
        return this.deprioritized;
    }

    @NotNull
    public final ProductIds copy(@NotNull List<String> prioritized, @NotNull List<String> list, @NotNull List<String> deprioritized) {
        Intrinsics.checkNotNullParameter(prioritized, "prioritized");
        Intrinsics.checkNotNullParameter(list, "default");
        Intrinsics.checkNotNullParameter(deprioritized, "deprioritized");
        return new ProductIds(prioritized, list, deprioritized);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductIds)) {
            return false;
        }
        ProductIds productIds = (ProductIds) obj;
        if (Intrinsics.a(this.prioritized, productIds.prioritized) && Intrinsics.a(this.f3default, productIds.f3default) && Intrinsics.a(this.deprioritized, productIds.deprioritized)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final List<String> getDefault() {
        return this.f3default;
    }

    @NotNull
    public final List<String> getDeprioritized() {
        return this.deprioritized;
    }

    @NotNull
    public final List<String> getPrioritized() {
        return this.prioritized;
    }

    public int hashCode() {
        return this.deprioritized.hashCode() + p.c(this.f3default, this.prioritized.hashCode() * 31, 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ProductIds(prioritized=");
        sb2.append(this.prioritized);
        sb2.append(", default=");
        sb2.append(this.f3default);
        sb2.append(", deprioritized=");
        return x.j(sb2, this.deprioritized, ')');
    }
}
