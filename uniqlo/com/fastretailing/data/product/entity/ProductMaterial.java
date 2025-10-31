package com.fastretailing.data.product.entity;

import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductMaterial.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductMaterial {

    @b("careInstruction")
    private final String careInstruction;

    @b("composition")
    private final String composition;

    @b("countriesOfOrigin")
    private final List<String> countriesOfOrigin;

    @b("designInformation")
    private final String designInformation;

    @b("extraInformation")
    private final String extraInformation;

    @b("freeInformation")
    private final String freeInformation;

    @b("importerInformation")
    private final String importerInformation;

    @b("manufacturerInformation")
    private final String manufacturerInformation;

    @b("sizeInformation")
    private final String sizeInformation;

    @b("washingInformation")
    private final String washingInformation;

    public ProductMaterial(String str, String str2, String str3, String str4, String str5, String str6, List<String> list, String str7, String str8, String str9) {
        this.careInstruction = str;
        this.composition = str2;
        this.sizeInformation = str3;
        this.washingInformation = str4;
        this.designInformation = str5;
        this.extraInformation = str6;
        this.countriesOfOrigin = list;
        this.manufacturerInformation = str7;
        this.importerInformation = str8;
        this.freeInformation = str9;
    }

    public static /* synthetic */ ProductMaterial copy$default(ProductMaterial productMaterial, String str, String str2, String str3, String str4, String str5, String str6, List list, String str7, String str8, String str9, int i10, Object obj) {
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        List list2;
        String str16;
        String str17;
        String str18;
        if ((i10 & 1) != 0) {
            str10 = productMaterial.careInstruction;
        } else {
            str10 = str;
        }
        if ((i10 & 2) != 0) {
            str11 = productMaterial.composition;
        } else {
            str11 = str2;
        }
        if ((i10 & 4) != 0) {
            str12 = productMaterial.sizeInformation;
        } else {
            str12 = str3;
        }
        if ((i10 & 8) != 0) {
            str13 = productMaterial.washingInformation;
        } else {
            str13 = str4;
        }
        if ((i10 & 16) != 0) {
            str14 = productMaterial.designInformation;
        } else {
            str14 = str5;
        }
        if ((i10 & 32) != 0) {
            str15 = productMaterial.extraInformation;
        } else {
            str15 = str6;
        }
        if ((i10 & 64) != 0) {
            list2 = productMaterial.countriesOfOrigin;
        } else {
            list2 = list;
        }
        if ((i10 & 128) != 0) {
            str16 = productMaterial.manufacturerInformation;
        } else {
            str16 = str7;
        }
        if ((i10 & 256) != 0) {
            str17 = productMaterial.importerInformation;
        } else {
            str17 = str8;
        }
        if ((i10 & 512) != 0) {
            str18 = productMaterial.freeInformation;
        } else {
            str18 = str9;
        }
        return productMaterial.copy(str10, str11, str12, str13, str14, str15, list2, str16, str17, str18);
    }

    public final String component1() {
        return this.careInstruction;
    }

    public final String component10() {
        return this.freeInformation;
    }

    public final String component2() {
        return this.composition;
    }

    public final String component3() {
        return this.sizeInformation;
    }

    public final String component4() {
        return this.washingInformation;
    }

    public final String component5() {
        return this.designInformation;
    }

    public final String component6() {
        return this.extraInformation;
    }

    public final List<String> component7() {
        return this.countriesOfOrigin;
    }

    public final String component8() {
        return this.manufacturerInformation;
    }

    public final String component9() {
        return this.importerInformation;
    }

    @NotNull
    public final ProductMaterial copy(String str, String str2, String str3, String str4, String str5, String str6, List<String> list, String str7, String str8, String str9) {
        return new ProductMaterial(str, str2, str3, str4, str5, str6, list, str7, str8, str9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductMaterial)) {
            return false;
        }
        ProductMaterial productMaterial = (ProductMaterial) obj;
        if (Intrinsics.a(this.careInstruction, productMaterial.careInstruction) && Intrinsics.a(this.composition, productMaterial.composition) && Intrinsics.a(this.sizeInformation, productMaterial.sizeInformation) && Intrinsics.a(this.washingInformation, productMaterial.washingInformation) && Intrinsics.a(this.designInformation, productMaterial.designInformation) && Intrinsics.a(this.extraInformation, productMaterial.extraInformation) && Intrinsics.a(this.countriesOfOrigin, productMaterial.countriesOfOrigin) && Intrinsics.a(this.manufacturerInformation, productMaterial.manufacturerInformation) && Intrinsics.a(this.importerInformation, productMaterial.importerInformation) && Intrinsics.a(this.freeInformation, productMaterial.freeInformation)) {
            return true;
        }
        return false;
    }

    public final String getCareInstruction() {
        return this.careInstruction;
    }

    public final String getComposition() {
        return this.composition;
    }

    public final List<String> getCountriesOfOrigin() {
        return this.countriesOfOrigin;
    }

    public final String getDesignInformation() {
        return this.designInformation;
    }

    public final String getExtraInformation() {
        return this.extraInformation;
    }

    public final String getFreeInformation() {
        return this.freeInformation;
    }

    public final String getImporterInformation() {
        return this.importerInformation;
    }

    public final String getManufacturerInformation() {
        return this.manufacturerInformation;
    }

    public final String getSizeInformation() {
        return this.sizeInformation;
    }

    public final String getWashingInformation() {
        return this.washingInformation;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        int hashCode8;
        int hashCode9;
        String str = this.careInstruction;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.composition;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.sizeInformation;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.washingInformation;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str5 = this.designInformation;
        if (str5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str5.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str6 = this.extraInformation;
        if (str6 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str6.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        List<String> list = this.countriesOfOrigin;
        if (list == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = list.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        String str7 = this.manufacturerInformation;
        if (str7 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str7.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        String str8 = this.importerInformation;
        if (str8 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = str8.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        String str9 = this.freeInformation;
        if (str9 != null) {
            i10 = str9.hashCode();
        }
        return i19 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ProductMaterial(careInstruction=");
        sb2.append(this.careInstruction);
        sb2.append(", composition=");
        sb2.append(this.composition);
        sb2.append(", sizeInformation=");
        sb2.append(this.sizeInformation);
        sb2.append(", washingInformation=");
        sb2.append(this.washingInformation);
        sb2.append(", designInformation=");
        sb2.append(this.designInformation);
        sb2.append(", extraInformation=");
        sb2.append(this.extraInformation);
        sb2.append(", countriesOfOrigin=");
        sb2.append(this.countriesOfOrigin);
        sb2.append(", manufacturerInformation=");
        sb2.append(this.manufacturerInformation);
        sb2.append(", importerInformation=");
        sb2.append(this.importerInformation);
        sb2.append(", freeInformation=");
        return androidx.activity.b.h(sb2, this.freeInformation, ')');
    }
}
