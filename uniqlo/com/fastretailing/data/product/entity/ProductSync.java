package com.fastretailing.data.product.entity;

import a2.p;
import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.b0;

/* compiled from: ProductDetailResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductSync {

    @b("Content")
    @NotNull
    private final List<CmsItem> content;

    @b("Footer")
    @NotNull
    private final List<CmsItem> footer;

    @b("Header")
    @NotNull
    private final List<CmsItem> header;

    public ProductSync() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductSync copy$default(ProductSync productSync, List list, List list2, List list3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = productSync.header;
        }
        if ((i10 & 2) != 0) {
            list2 = productSync.content;
        }
        if ((i10 & 4) != 0) {
            list3 = productSync.footer;
        }
        return productSync.copy(list, list2, list3);
    }

    @NotNull
    public final List<CmsItem> component1() {
        return this.header;
    }

    @NotNull
    public final List<CmsItem> component2() {
        return this.content;
    }

    @NotNull
    public final List<CmsItem> component3() {
        return this.footer;
    }

    @NotNull
    public final ProductSync copy(@NotNull List<? extends CmsItem> header, @NotNull List<? extends CmsItem> content, @NotNull List<? extends CmsItem> footer) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(footer, "footer");
        return new ProductSync(header, content, footer);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductSync)) {
            return false;
        }
        ProductSync productSync = (ProductSync) obj;
        if (Intrinsics.a(this.header, productSync.header) && Intrinsics.a(this.content, productSync.content) && Intrinsics.a(this.footer, productSync.footer)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final List<CmsItem> getContent() {
        return this.content;
    }

    @NotNull
    public final List<CmsItem> getFooter() {
        return this.footer;
    }

    @NotNull
    public final List<CmsItem> getHeader() {
        return this.header;
    }

    public int hashCode() {
        return this.footer.hashCode() + p.c(this.content, this.header.hashCode() * 31, 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ProductSync(header=");
        sb2.append(this.header);
        sb2.append(", content=");
        sb2.append(this.content);
        sb2.append(", footer=");
        return x.j(sb2, this.footer, ')');
    }

    public ProductSync(List list, List list2, List list3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? b0.f39229a : list, (i10 & 2) != 0 ? b0.f39229a : list2, (i10 & 4) != 0 ? b0.f39229a : list3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ProductSync(@NotNull List<? extends CmsItem> header, @NotNull List<? extends CmsItem> content, @NotNull List<? extends CmsItem> footer) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(footer, "footer");
        this.header = header;
        this.content = content;
        this.footer = footer;
    }
}
