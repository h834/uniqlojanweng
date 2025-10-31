package com.fastretailing.data.product.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductStyleResultV1.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductStyleResultV1 {

    @b("defaultStyles")
    private final List<DefaultStyleItem> defaultStyles;

    @b("userStyles")
    private final List<UserStyleItemV1> userStyles;

    public ProductStyleResultV1(List<DefaultStyleItem> list, List<UserStyleItemV1> list2) {
        this.defaultStyles = list;
        this.userStyles = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductStyleResultV1 copy$default(ProductStyleResultV1 productStyleResultV1, List list, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = productStyleResultV1.defaultStyles;
        }
        if ((i10 & 2) != 0) {
            list2 = productStyleResultV1.userStyles;
        }
        return productStyleResultV1.copy(list, list2);
    }

    public final List<DefaultStyleItem> component1() {
        return this.defaultStyles;
    }

    public final List<UserStyleItemV1> component2() {
        return this.userStyles;
    }

    @NotNull
    public final ProductStyleResultV1 copy(List<DefaultStyleItem> list, List<UserStyleItemV1> list2) {
        return new ProductStyleResultV1(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductStyleResultV1)) {
            return false;
        }
        ProductStyleResultV1 productStyleResultV1 = (ProductStyleResultV1) obj;
        if (Intrinsics.a(this.defaultStyles, productStyleResultV1.defaultStyles) && Intrinsics.a(this.userStyles, productStyleResultV1.userStyles)) {
            return true;
        }
        return false;
    }

    public final List<DefaultStyleItem> getDefaultStyles() {
        return this.defaultStyles;
    }

    public final List<UserStyleItemV1> getUserStyles() {
        return this.userStyles;
    }

    public int hashCode() {
        int hashCode;
        List<DefaultStyleItem> list = this.defaultStyles;
        int i10 = 0;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        int i11 = hashCode * 31;
        List<UserStyleItemV1> list2 = this.userStyles;
        if (list2 != null) {
            i10 = list2.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ProductStyleResultV1(defaultStyles=");
        sb2.append(this.defaultStyles);
        sb2.append(", userStyles=");
        return x.j(sb2, this.userStyles, ')');
    }
}
