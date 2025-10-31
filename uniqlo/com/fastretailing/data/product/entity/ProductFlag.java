package com.fastretailing.data.product.entity;

import a0.f;
import ag.x;
import com.fastretailing.data.product.entity.ProductFlags;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductFlag.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductFlag {

    @b("code")
    private final String code;

    @b("description")
    private final String description;

    @b("flagColor")
    private final String flagColor;

    /* renamed from: id, reason: collision with root package name */
    @b("id")
    private final int f8012id;

    @b("name")
    private final String name;

    @b("nameWording")
    private final ProductFlags.NameWording nameWording;

    @b("representative")
    private final boolean representative;

    @b("type")
    private final String type;

    public ProductFlag(String str, int i10, String str2, String str3, String str4, String str5, boolean z10, ProductFlags.NameWording nameWording) {
        this.code = str;
        this.f8012id = i10;
        this.name = str2;
        this.type = str3;
        this.flagColor = str4;
        this.description = str5;
        this.representative = z10;
        this.nameWording = nameWording;
    }

    public static /* synthetic */ ProductFlag copy$default(ProductFlag productFlag, String str, int i10, String str2, String str3, String str4, String str5, boolean z10, ProductFlags.NameWording nameWording, int i11, Object obj) {
        String str6;
        int i12;
        String str7;
        String str8;
        String str9;
        String str10;
        boolean z11;
        ProductFlags.NameWording nameWording2;
        if ((i11 & 1) != 0) {
            str6 = productFlag.code;
        } else {
            str6 = str;
        }
        if ((i11 & 2) != 0) {
            i12 = productFlag.f8012id;
        } else {
            i12 = i10;
        }
        if ((i11 & 4) != 0) {
            str7 = productFlag.name;
        } else {
            str7 = str2;
        }
        if ((i11 & 8) != 0) {
            str8 = productFlag.type;
        } else {
            str8 = str3;
        }
        if ((i11 & 16) != 0) {
            str9 = productFlag.flagColor;
        } else {
            str9 = str4;
        }
        if ((i11 & 32) != 0) {
            str10 = productFlag.description;
        } else {
            str10 = str5;
        }
        if ((i11 & 64) != 0) {
            z11 = productFlag.representative;
        } else {
            z11 = z10;
        }
        if ((i11 & 128) != 0) {
            nameWording2 = productFlag.nameWording;
        } else {
            nameWording2 = nameWording;
        }
        return productFlag.copy(str6, i12, str7, str8, str9, str10, z11, nameWording2);
    }

    public final String component1() {
        return this.code;
    }

    public final int component2() {
        return this.f8012id;
    }

    public final String component3() {
        return this.name;
    }

    public final String component4() {
        return this.type;
    }

    public final String component5() {
        return this.flagColor;
    }

    public final String component6() {
        return this.description;
    }

    public final boolean component7() {
        return this.representative;
    }

    public final ProductFlags.NameWording component8() {
        return this.nameWording;
    }

    @NotNull
    public final ProductFlag copy(String str, int i10, String str2, String str3, String str4, String str5, boolean z10, ProductFlags.NameWording nameWording) {
        return new ProductFlag(str, i10, str2, str3, str4, str5, z10, nameWording);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductFlag)) {
            return false;
        }
        ProductFlag productFlag = (ProductFlag) obj;
        if (Intrinsics.a(this.code, productFlag.code) && this.f8012id == productFlag.f8012id && Intrinsics.a(this.name, productFlag.name) && Intrinsics.a(this.type, productFlag.type) && Intrinsics.a(this.flagColor, productFlag.flagColor) && Intrinsics.a(this.description, productFlag.description) && this.representative == productFlag.representative && Intrinsics.a(this.nameWording, productFlag.nameWording)) {
            return true;
        }
        return false;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getFlagColor() {
        return this.flagColor;
    }

    public final int getId() {
        return this.f8012id;
    }

    public final String getName() {
        return this.name;
    }

    public final ProductFlags.NameWording getNameWording() {
        return this.nameWording;
    }

    public final boolean getRepresentative() {
        return this.representative;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        String str = this.code;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int c10 = x.c(this.f8012id, hashCode * 31, 31);
        String str2 = this.name;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i11 = (c10 + hashCode2) * 31;
        String str3 = this.type;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i12 = (i11 + hashCode3) * 31;
        String str4 = this.flagColor;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i13 = (i12 + hashCode4) * 31;
        String str5 = this.description;
        if (str5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str5.hashCode();
        }
        int d5 = f.d(this.representative, (i13 + hashCode5) * 31, 31);
        ProductFlags.NameWording nameWording = this.nameWording;
        if (nameWording != null) {
            i10 = nameWording.hashCode();
        }
        return d5 + i10;
    }

    @NotNull
    public String toString() {
        return "ProductFlag(code=" + this.code + ", id=" + this.f8012id + ", name=" + this.name + ", type=" + this.type + ", flagColor=" + this.flagColor + ", description=" + this.description + ", representative=" + this.representative + ", nameWording=" + this.nameWording + ')';
    }
}
