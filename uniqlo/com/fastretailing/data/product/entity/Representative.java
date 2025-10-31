package com.fastretailing.data.product.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Representative.kt */
@Metadata
/* loaded from: classes.dex */
public final class Representative {

    @b("color")
    private final ProductColorSpa color;

    @b("communicationCode")
    private final String communicationCode;

    @b("flags")
    private final ProductFlagSpa flags;

    @b("l2Id")
    private final String l2Id;

    @b("pld")
    private final ProductPldSpa pld;

    @b("sales")
    private final Boolean sales;

    @b("size")
    private final ProductSizeSpa size;

    public Representative(ProductColorSpa productColorSpa, ProductFlagSpa productFlagSpa, String str, ProductPldSpa productPldSpa, ProductSizeSpa productSizeSpa, Boolean bool, String str2) {
        this.color = productColorSpa;
        this.flags = productFlagSpa;
        this.l2Id = str;
        this.pld = productPldSpa;
        this.size = productSizeSpa;
        this.sales = bool;
        this.communicationCode = str2;
    }

    public static /* synthetic */ Representative copy$default(Representative representative, ProductColorSpa productColorSpa, ProductFlagSpa productFlagSpa, String str, ProductPldSpa productPldSpa, ProductSizeSpa productSizeSpa, Boolean bool, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            productColorSpa = representative.color;
        }
        if ((i10 & 2) != 0) {
            productFlagSpa = representative.flags;
        }
        ProductFlagSpa productFlagSpa2 = productFlagSpa;
        if ((i10 & 4) != 0) {
            str = representative.l2Id;
        }
        String str3 = str;
        if ((i10 & 8) != 0) {
            productPldSpa = representative.pld;
        }
        ProductPldSpa productPldSpa2 = productPldSpa;
        if ((i10 & 16) != 0) {
            productSizeSpa = representative.size;
        }
        ProductSizeSpa productSizeSpa2 = productSizeSpa;
        if ((i10 & 32) != 0) {
            bool = representative.sales;
        }
        Boolean bool2 = bool;
        if ((i10 & 64) != 0) {
            str2 = representative.communicationCode;
        }
        return representative.copy(productColorSpa, productFlagSpa2, str3, productPldSpa2, productSizeSpa2, bool2, str2);
    }

    public final ProductColorSpa component1() {
        return this.color;
    }

    public final ProductFlagSpa component2() {
        return this.flags;
    }

    public final String component3() {
        return this.l2Id;
    }

    public final ProductPldSpa component4() {
        return this.pld;
    }

    public final ProductSizeSpa component5() {
        return this.size;
    }

    public final Boolean component6() {
        return this.sales;
    }

    public final String component7() {
        return this.communicationCode;
    }

    @NotNull
    public final Representative copy(ProductColorSpa productColorSpa, ProductFlagSpa productFlagSpa, String str, ProductPldSpa productPldSpa, ProductSizeSpa productSizeSpa, Boolean bool, String str2) {
        return new Representative(productColorSpa, productFlagSpa, str, productPldSpa, productSizeSpa, bool, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Representative)) {
            return false;
        }
        Representative representative = (Representative) obj;
        if (Intrinsics.a(this.color, representative.color) && Intrinsics.a(this.flags, representative.flags) && Intrinsics.a(this.l2Id, representative.l2Id) && Intrinsics.a(this.pld, representative.pld) && Intrinsics.a(this.size, representative.size) && Intrinsics.a(this.sales, representative.sales) && Intrinsics.a(this.communicationCode, representative.communicationCode)) {
            return true;
        }
        return false;
    }

    public final ProductColorSpa getColor() {
        return this.color;
    }

    public final String getCommunicationCode() {
        return this.communicationCode;
    }

    public final ProductFlagSpa getFlags() {
        return this.flags;
    }

    public final String getL2Id() {
        return this.l2Id;
    }

    public final ProductPldSpa getPld() {
        return this.pld;
    }

    public final Boolean getSales() {
        return this.sales;
    }

    public final ProductSizeSpa getSize() {
        return this.size;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        ProductColorSpa productColorSpa = this.color;
        int i10 = 0;
        if (productColorSpa == null) {
            hashCode = 0;
        } else {
            hashCode = productColorSpa.hashCode();
        }
        int i11 = hashCode * 31;
        ProductFlagSpa productFlagSpa = this.flags;
        if (productFlagSpa == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = productFlagSpa.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str = this.l2Id;
        if (str == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        ProductPldSpa productPldSpa = this.pld;
        if (productPldSpa == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = productPldSpa.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        ProductSizeSpa productSizeSpa = this.size;
        if (productSizeSpa == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = productSizeSpa.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        Boolean bool = this.sales;
        if (bool == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = bool.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        String str2 = this.communicationCode;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return i16 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("Representative(color=");
        sb2.append(this.color);
        sb2.append(", flags=");
        sb2.append(this.flags);
        sb2.append(", l2Id=");
        sb2.append(this.l2Id);
        sb2.append(", pld=");
        sb2.append(this.pld);
        sb2.append(", size=");
        sb2.append(this.size);
        sb2.append(", sales=");
        sb2.append(this.sales);
        sb2.append(", communicationCode=");
        return androidx.activity.b.h(sb2, this.communicationCode, ')');
    }
}
