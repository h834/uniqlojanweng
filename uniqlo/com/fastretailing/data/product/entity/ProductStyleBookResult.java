package com.fastretailing.data.product.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductStyleBookResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductStyleBookResult {

    @b("defaultStyles")
    @NotNull
    private final List<DefaultStyleItem> defaultStyles;

    public ProductStyleBookResult(@NotNull List<DefaultStyleItem> defaultStyles) {
        Intrinsics.checkNotNullParameter(defaultStyles, "defaultStyles");
        this.defaultStyles = defaultStyles;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductStyleBookResult copy$default(ProductStyleBookResult productStyleBookResult, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = productStyleBookResult.defaultStyles;
        }
        return productStyleBookResult.copy(list);
    }

    @NotNull
    public final List<DefaultStyleItem> component1() {
        return this.defaultStyles;
    }

    @NotNull
    public final ProductStyleBookResult copy(@NotNull List<DefaultStyleItem> defaultStyles) {
        Intrinsics.checkNotNullParameter(defaultStyles, "defaultStyles");
        return new ProductStyleBookResult(defaultStyles);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ProductStyleBookResult) && Intrinsics.a(this.defaultStyles, ((ProductStyleBookResult) obj).defaultStyles)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final List<DefaultStyleItem> getDefaultStyles() {
        return this.defaultStyles;
    }

    public int hashCode() {
        return this.defaultStyles.hashCode();
    }

    @NotNull
    public String toString() {
        return x.j(new StringBuilder("ProductStyleBookResult(defaultStyles="), this.defaultStyles, ')');
    }
}
