package com.fastretailing.data.product.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NextModelProduct.kt */
@Metadata
/* loaded from: classes.dex */
public final class NextModelProduct {

    /* renamed from: id, reason: collision with root package name */
    @b("id")
    private final String f8006id;

    @b("priceGroups")
    @NotNull
    private final List<String> priceGroup;

    public NextModelProduct(String str, @NotNull List<String> priceGroup) {
        Intrinsics.checkNotNullParameter(priceGroup, "priceGroup");
        this.f8006id = str;
        this.priceGroup = priceGroup;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NextModelProduct copy$default(NextModelProduct nextModelProduct, String str, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = nextModelProduct.f8006id;
        }
        if ((i10 & 2) != 0) {
            list = nextModelProduct.priceGroup;
        }
        return nextModelProduct.copy(str, list);
    }

    public final String component1() {
        return this.f8006id;
    }

    @NotNull
    public final List<String> component2() {
        return this.priceGroup;
    }

    @NotNull
    public final NextModelProduct copy(String str, @NotNull List<String> priceGroup) {
        Intrinsics.checkNotNullParameter(priceGroup, "priceGroup");
        return new NextModelProduct(str, priceGroup);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NextModelProduct)) {
            return false;
        }
        NextModelProduct nextModelProduct = (NextModelProduct) obj;
        if (Intrinsics.a(this.f8006id, nextModelProduct.f8006id) && Intrinsics.a(this.priceGroup, nextModelProduct.priceGroup)) {
            return true;
        }
        return false;
    }

    public final String getId() {
        return this.f8006id;
    }

    @NotNull
    public final List<String> getPriceGroup() {
        return this.priceGroup;
    }

    public int hashCode() {
        int hashCode;
        String str = this.f8006id;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return this.priceGroup.hashCode() + (hashCode * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("NextModelProduct(id=");
        sb2.append(this.f8006id);
        sb2.append(", priceGroup=");
        return x.j(sb2, this.priceGroup, ')');
    }
}
