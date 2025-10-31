package com.fastretailing.data.product.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductDetailResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class NextModelProductsSpa {

    /* renamed from: id, reason: collision with root package name */
    @b("id")
    private final String f8007id;

    @b("priceGroups")
    @NotNull
    private final List<String> priceGroup;

    public NextModelProductsSpa(String str, @NotNull List<String> priceGroup) {
        Intrinsics.checkNotNullParameter(priceGroup, "priceGroup");
        this.f8007id = str;
        this.priceGroup = priceGroup;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NextModelProductsSpa copy$default(NextModelProductsSpa nextModelProductsSpa, String str, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = nextModelProductsSpa.f8007id;
        }
        if ((i10 & 2) != 0) {
            list = nextModelProductsSpa.priceGroup;
        }
        return nextModelProductsSpa.copy(str, list);
    }

    public final String component1() {
        return this.f8007id;
    }

    @NotNull
    public final List<String> component2() {
        return this.priceGroup;
    }

    @NotNull
    public final NextModelProductsSpa copy(String str, @NotNull List<String> priceGroup) {
        Intrinsics.checkNotNullParameter(priceGroup, "priceGroup");
        return new NextModelProductsSpa(str, priceGroup);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NextModelProductsSpa)) {
            return false;
        }
        NextModelProductsSpa nextModelProductsSpa = (NextModelProductsSpa) obj;
        if (Intrinsics.a(this.f8007id, nextModelProductsSpa.f8007id) && Intrinsics.a(this.priceGroup, nextModelProductsSpa.priceGroup)) {
            return true;
        }
        return false;
    }

    public final String getId() {
        return this.f8007id;
    }

    @NotNull
    public final List<String> getPriceGroup() {
        return this.priceGroup;
    }

    public int hashCode() {
        int hashCode;
        String str = this.f8007id;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return this.priceGroup.hashCode() + (hashCode * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("NextModelProductsSpa(id=");
        sb2.append(this.f8007id);
        sb2.append(", priceGroup=");
        return x.j(sb2, this.priceGroup, ')');
    }
}
