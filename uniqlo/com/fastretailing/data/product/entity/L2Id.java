package com.fastretailing.data.product.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductPrice.kt */
@Metadata
/* loaded from: classes.dex */
public final class L2Id {

    @NotNull
    private final Base base;

    @NotNull
    private final Base promo;

    public L2Id(@NotNull Base base, @NotNull Base promo) {
        Intrinsics.checkNotNullParameter(base, "base");
        Intrinsics.checkNotNullParameter(promo, "promo");
        this.base = base;
        this.promo = promo;
    }

    public static /* synthetic */ L2Id copy$default(L2Id l2Id, Base base, Base base2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            base = l2Id.base;
        }
        if ((i10 & 2) != 0) {
            base2 = l2Id.promo;
        }
        return l2Id.copy(base, base2);
    }

    @NotNull
    public final Base component1() {
        return this.base;
    }

    @NotNull
    public final Base component2() {
        return this.promo;
    }

    @NotNull
    public final L2Id copy(@NotNull Base base, @NotNull Base promo) {
        Intrinsics.checkNotNullParameter(base, "base");
        Intrinsics.checkNotNullParameter(promo, "promo");
        return new L2Id(base, promo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L2Id)) {
            return false;
        }
        L2Id l2Id = (L2Id) obj;
        if (Intrinsics.a(this.base, l2Id.base) && Intrinsics.a(this.promo, l2Id.promo)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final Base getBase() {
        return this.base;
    }

    @NotNull
    public final Base getPromo() {
        return this.promo;
    }

    public int hashCode() {
        return this.promo.hashCode() + (this.base.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "L2Id(base=" + this.base + ", promo=" + this.promo + ')';
    }
}
