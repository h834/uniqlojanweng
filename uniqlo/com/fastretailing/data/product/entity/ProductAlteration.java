package com.fastretailing.data.product.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductAlteration.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductAlteration {

    @b("alterationRequired")
    private final Boolean alterationRequired;

    @b("groupId")
    private final String groupId;

    @b("methods")
    private final List<ProductAlterationMethod> methods;

    @b("positionName")
    private final String positionName;

    @b("unit")
    private final String unit;

    public ProductAlteration(String str, String str2, String str3, Boolean bool, List<ProductAlterationMethod> list) {
        this.groupId = str;
        this.positionName = str2;
        this.unit = str3;
        this.alterationRequired = bool;
        this.methods = list;
    }

    public static /* synthetic */ ProductAlteration copy$default(ProductAlteration productAlteration, String str, String str2, String str3, Boolean bool, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = productAlteration.groupId;
        }
        if ((i10 & 2) != 0) {
            str2 = productAlteration.positionName;
        }
        String str4 = str2;
        if ((i10 & 4) != 0) {
            str3 = productAlteration.unit;
        }
        String str5 = str3;
        if ((i10 & 8) != 0) {
            bool = productAlteration.alterationRequired;
        }
        Boolean bool2 = bool;
        if ((i10 & 16) != 0) {
            list = productAlteration.methods;
        }
        return productAlteration.copy(str, str4, str5, bool2, list);
    }

    public final String component1() {
        return this.groupId;
    }

    public final String component2() {
        return this.positionName;
    }

    public final String component3() {
        return this.unit;
    }

    public final Boolean component4() {
        return this.alterationRequired;
    }

    public final List<ProductAlterationMethod> component5() {
        return this.methods;
    }

    @NotNull
    public final ProductAlteration copy(String str, String str2, String str3, Boolean bool, List<ProductAlterationMethod> list) {
        return new ProductAlteration(str, str2, str3, bool, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductAlteration)) {
            return false;
        }
        ProductAlteration productAlteration = (ProductAlteration) obj;
        if (Intrinsics.a(this.groupId, productAlteration.groupId) && Intrinsics.a(this.positionName, productAlteration.positionName) && Intrinsics.a(this.unit, productAlteration.unit) && Intrinsics.a(this.alterationRequired, productAlteration.alterationRequired) && Intrinsics.a(this.methods, productAlteration.methods)) {
            return true;
        }
        return false;
    }

    public final Boolean getAlterationRequired() {
        return this.alterationRequired;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final List<ProductAlterationMethod> getMethods() {
        return this.methods;
    }

    public final String getPositionName() {
        return this.positionName;
    }

    public final String getUnit() {
        return this.unit;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        String str = this.groupId;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.positionName;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.unit;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        Boolean bool = this.alterationRequired;
        if (bool == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = bool.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        List<ProductAlterationMethod> list = this.methods;
        if (list != null) {
            i10 = list.hashCode();
        }
        return i14 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ProductAlteration(groupId=");
        sb2.append(this.groupId);
        sb2.append(", positionName=");
        sb2.append(this.positionName);
        sb2.append(", unit=");
        sb2.append(this.unit);
        sb2.append(", alterationRequired=");
        sb2.append(this.alterationRequired);
        sb2.append(", methods=");
        return x.j(sb2, this.methods, ')');
    }
}
