package com.fastretailing.data.product.entity;

import a0.a;
import a0.f;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductRepresentative.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductRepresentative {

    @b("color")
    @NotNull
    private final ProductColorSpa color;

    @b("communicationCode")
    @NotNull
    private final String communicationCode;

    @b("flags")
    @NotNull
    private final ProductFlags flags;

    @b("l2Id")
    @NotNull
    private final String l2Id;

    @b("pld")
    private final ProductPldSpa pld;

    @b("sales")
    private final boolean sales;

    @b("size")
    private final ProductSizeSpa size;

    public ProductRepresentative(@NotNull ProductColorSpa color, @NotNull String communicationCode, @NotNull ProductFlags flags, @NotNull String l2Id, ProductSizeSpa productSizeSpa, ProductPldSpa productPldSpa, boolean z10) {
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(communicationCode, "communicationCode");
        Intrinsics.checkNotNullParameter(flags, "flags");
        Intrinsics.checkNotNullParameter(l2Id, "l2Id");
        this.color = color;
        this.communicationCode = communicationCode;
        this.flags = flags;
        this.l2Id = l2Id;
        this.size = productSizeSpa;
        this.pld = productPldSpa;
        this.sales = z10;
    }

    public static /* synthetic */ ProductRepresentative copy$default(ProductRepresentative productRepresentative, ProductColorSpa productColorSpa, String str, ProductFlags productFlags, String str2, ProductSizeSpa productSizeSpa, ProductPldSpa productPldSpa, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            productColorSpa = productRepresentative.color;
        }
        if ((i10 & 2) != 0) {
            str = productRepresentative.communicationCode;
        }
        String str3 = str;
        if ((i10 & 4) != 0) {
            productFlags = productRepresentative.flags;
        }
        ProductFlags productFlags2 = productFlags;
        if ((i10 & 8) != 0) {
            str2 = productRepresentative.l2Id;
        }
        String str4 = str2;
        if ((i10 & 16) != 0) {
            productSizeSpa = productRepresentative.size;
        }
        ProductSizeSpa productSizeSpa2 = productSizeSpa;
        if ((i10 & 32) != 0) {
            productPldSpa = productRepresentative.pld;
        }
        ProductPldSpa productPldSpa2 = productPldSpa;
        if ((i10 & 64) != 0) {
            z10 = productRepresentative.sales;
        }
        return productRepresentative.copy(productColorSpa, str3, productFlags2, str4, productSizeSpa2, productPldSpa2, z10);
    }

    @NotNull
    public final ProductColorSpa component1() {
        return this.color;
    }

    @NotNull
    public final String component2() {
        return this.communicationCode;
    }

    @NotNull
    public final ProductFlags component3() {
        return this.flags;
    }

    @NotNull
    public final String component4() {
        return this.l2Id;
    }

    public final ProductSizeSpa component5() {
        return this.size;
    }

    public final ProductPldSpa component6() {
        return this.pld;
    }

    public final boolean component7() {
        return this.sales;
    }

    @NotNull
    public final ProductRepresentative copy(@NotNull ProductColorSpa color, @NotNull String communicationCode, @NotNull ProductFlags flags, @NotNull String l2Id, ProductSizeSpa productSizeSpa, ProductPldSpa productPldSpa, boolean z10) {
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(communicationCode, "communicationCode");
        Intrinsics.checkNotNullParameter(flags, "flags");
        Intrinsics.checkNotNullParameter(l2Id, "l2Id");
        return new ProductRepresentative(color, communicationCode, flags, l2Id, productSizeSpa, productPldSpa, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductRepresentative)) {
            return false;
        }
        ProductRepresentative productRepresentative = (ProductRepresentative) obj;
        if (Intrinsics.a(this.color, productRepresentative.color) && Intrinsics.a(this.communicationCode, productRepresentative.communicationCode) && Intrinsics.a(this.flags, productRepresentative.flags) && Intrinsics.a(this.l2Id, productRepresentative.l2Id) && Intrinsics.a(this.size, productRepresentative.size) && Intrinsics.a(this.pld, productRepresentative.pld) && this.sales == productRepresentative.sales) {
            return true;
        }
        return false;
    }

    @NotNull
    public final ProductColorSpa getColor() {
        return this.color;
    }

    @NotNull
    public final String getCommunicationCode() {
        return this.communicationCode;
    }

    @NotNull
    public final ProductFlags getFlags() {
        return this.flags;
    }

    @NotNull
    public final String getL2Id() {
        return this.l2Id;
    }

    public final ProductPldSpa getPld() {
        return this.pld;
    }

    public final boolean getSales() {
        return this.sales;
    }

    public final ProductSizeSpa getSize() {
        return this.size;
    }

    public int hashCode() {
        int hashCode;
        int d5 = a.d(this.l2Id, (this.flags.hashCode() + a.d(this.communicationCode, this.color.hashCode() * 31, 31)) * 31, 31);
        ProductSizeSpa productSizeSpa = this.size;
        int i10 = 0;
        if (productSizeSpa == null) {
            hashCode = 0;
        } else {
            hashCode = productSizeSpa.hashCode();
        }
        int i11 = (d5 + hashCode) * 31;
        ProductPldSpa productPldSpa = this.pld;
        if (productPldSpa != null) {
            i10 = productPldSpa.hashCode();
        }
        return Boolean.hashCode(this.sales) + ((i11 + i10) * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ProductRepresentative(color=");
        sb2.append(this.color);
        sb2.append(", communicationCode=");
        sb2.append(this.communicationCode);
        sb2.append(", flags=");
        sb2.append(this.flags);
        sb2.append(", l2Id=");
        sb2.append(this.l2Id);
        sb2.append(", size=");
        sb2.append(this.size);
        sb2.append(", pld=");
        sb2.append(this.pld);
        sb2.append(", sales=");
        return f.l(sb2, this.sales, ')');
    }
}
