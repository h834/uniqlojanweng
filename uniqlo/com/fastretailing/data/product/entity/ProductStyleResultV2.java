package com.fastretailing.data.product.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductStyleResultV2.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductStyleResultV2 {

    @b("defaultStyles")
    @NotNull
    private final List<DefaultStyleItem> defaultStyles;

    @b("userStyles")
    @NotNull
    private final List<UserStyleItemV2> userStyles;

    public ProductStyleResultV2(@NotNull List<DefaultStyleItem> defaultStyles, @NotNull List<UserStyleItemV2> userStyles) {
        Intrinsics.checkNotNullParameter(defaultStyles, "defaultStyles");
        Intrinsics.checkNotNullParameter(userStyles, "userStyles");
        this.defaultStyles = defaultStyles;
        this.userStyles = userStyles;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductStyleResultV2 copy$default(ProductStyleResultV2 productStyleResultV2, List list, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = productStyleResultV2.defaultStyles;
        }
        if ((i10 & 2) != 0) {
            list2 = productStyleResultV2.userStyles;
        }
        return productStyleResultV2.copy(list, list2);
    }

    @NotNull
    public final List<DefaultStyleItem> component1() {
        return this.defaultStyles;
    }

    @NotNull
    public final List<UserStyleItemV2> component2() {
        return this.userStyles;
    }

    @NotNull
    public final ProductStyleResultV2 copy(@NotNull List<DefaultStyleItem> defaultStyles, @NotNull List<UserStyleItemV2> userStyles) {
        Intrinsics.checkNotNullParameter(defaultStyles, "defaultStyles");
        Intrinsics.checkNotNullParameter(userStyles, "userStyles");
        return new ProductStyleResultV2(defaultStyles, userStyles);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductStyleResultV2)) {
            return false;
        }
        ProductStyleResultV2 productStyleResultV2 = (ProductStyleResultV2) obj;
        if (Intrinsics.a(this.defaultStyles, productStyleResultV2.defaultStyles) && Intrinsics.a(this.userStyles, productStyleResultV2.userStyles)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final List<DefaultStyleItem> getDefaultStyles() {
        return this.defaultStyles;
    }

    @NotNull
    public final List<UserStyleItemV2> getUserStyles() {
        return this.userStyles;
    }

    public int hashCode() {
        return this.userStyles.hashCode() + (this.defaultStyles.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ProductStyleResultV2(defaultStyles=");
        sb2.append(this.defaultStyles);
        sb2.append(", userStyles=");
        return x.j(sb2, this.userStyles, ')');
    }
}
