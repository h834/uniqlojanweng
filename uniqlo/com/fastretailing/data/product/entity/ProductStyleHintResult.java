package com.fastretailing.data.product.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.z;

/* compiled from: ProductStyleHintResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductStyleHintResult {

    @b("pagination")
    private final z pagination;

    @b("userStyles")
    @NotNull
    private final List<UserStyleItem> userStyles;

    public ProductStyleHintResult(z zVar, @NotNull List<UserStyleItem> userStyles) {
        Intrinsics.checkNotNullParameter(userStyles, "userStyles");
        this.pagination = zVar;
        this.userStyles = userStyles;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductStyleHintResult copy$default(ProductStyleHintResult productStyleHintResult, z zVar, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            zVar = productStyleHintResult.pagination;
        }
        if ((i10 & 2) != 0) {
            list = productStyleHintResult.userStyles;
        }
        return productStyleHintResult.copy(zVar, list);
    }

    public final z component1() {
        return this.pagination;
    }

    @NotNull
    public final List<UserStyleItem> component2() {
        return this.userStyles;
    }

    @NotNull
    public final ProductStyleHintResult copy(z zVar, @NotNull List<UserStyleItem> userStyles) {
        Intrinsics.checkNotNullParameter(userStyles, "userStyles");
        return new ProductStyleHintResult(zVar, userStyles);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductStyleHintResult)) {
            return false;
        }
        ProductStyleHintResult productStyleHintResult = (ProductStyleHintResult) obj;
        if (Intrinsics.a(this.pagination, productStyleHintResult.pagination) && Intrinsics.a(this.userStyles, productStyleHintResult.userStyles)) {
            return true;
        }
        return false;
    }

    public final z getPagination() {
        return this.pagination;
    }

    @NotNull
    public final List<UserStyleItem> getUserStyles() {
        return this.userStyles;
    }

    public int hashCode() {
        int hashCode;
        z zVar = this.pagination;
        if (zVar == null) {
            hashCode = 0;
        } else {
            hashCode = zVar.hashCode();
        }
        return this.userStyles.hashCode() + (hashCode * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ProductStyleHintResult(pagination=");
        sb2.append(this.pagination);
        sb2.append(", userStyles=");
        return x.j(sb2, this.userStyles, ')');
    }
}
