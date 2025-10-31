package com.fastretailing.data.product.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductDetailResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class L2Alterations {

    @b("groupId")
    private final Integer groupId;

    @b("methods")
    private final List<ProductAlterationMethod> methods;

    @b("position")
    private final String position;

    @b("required")
    private final Boolean required;

    @b("unit")
    private final String unit;

    public L2Alterations(Integer num, String str, Boolean bool, String str2, List<ProductAlterationMethod> list) {
        this.groupId = num;
        this.position = str;
        this.required = bool;
        this.unit = str2;
        this.methods = list;
    }

    public static /* synthetic */ L2Alterations copy$default(L2Alterations l2Alterations, Integer num, String str, Boolean bool, String str2, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = l2Alterations.groupId;
        }
        if ((i10 & 2) != 0) {
            str = l2Alterations.position;
        }
        String str3 = str;
        if ((i10 & 4) != 0) {
            bool = l2Alterations.required;
        }
        Boolean bool2 = bool;
        if ((i10 & 8) != 0) {
            str2 = l2Alterations.unit;
        }
        String str4 = str2;
        if ((i10 & 16) != 0) {
            list = l2Alterations.methods;
        }
        return l2Alterations.copy(num, str3, bool2, str4, list);
    }

    public final Integer component1() {
        return this.groupId;
    }

    public final String component2() {
        return this.position;
    }

    public final Boolean component3() {
        return this.required;
    }

    public final String component4() {
        return this.unit;
    }

    public final List<ProductAlterationMethod> component5() {
        return this.methods;
    }

    @NotNull
    public final L2Alterations copy(Integer num, String str, Boolean bool, String str2, List<ProductAlterationMethod> list) {
        return new L2Alterations(num, str, bool, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L2Alterations)) {
            return false;
        }
        L2Alterations l2Alterations = (L2Alterations) obj;
        if (Intrinsics.a(this.groupId, l2Alterations.groupId) && Intrinsics.a(this.position, l2Alterations.position) && Intrinsics.a(this.required, l2Alterations.required) && Intrinsics.a(this.unit, l2Alterations.unit) && Intrinsics.a(this.methods, l2Alterations.methods)) {
            return true;
        }
        return false;
    }

    public final Integer getGroupId() {
        return this.groupId;
    }

    public final List<ProductAlterationMethod> getMethods() {
        return this.methods;
    }

    public final String getPosition() {
        return this.position;
    }

    public final Boolean getRequired() {
        return this.required;
    }

    public final String getUnit() {
        return this.unit;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        Integer num = this.groupId;
        int i10 = 0;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i11 = hashCode * 31;
        String str = this.position;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Boolean bool = this.required;
        if (bool == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = bool.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str2 = this.unit;
        if (str2 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str2.hashCode();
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
        StringBuilder sb2 = new StringBuilder("L2Alterations(groupId=");
        sb2.append(this.groupId);
        sb2.append(", position=");
        sb2.append(this.position);
        sb2.append(", required=");
        sb2.append(this.required);
        sb2.append(", unit=");
        sb2.append(this.unit);
        sb2.append(", methods=");
        return x.j(sb2, this.methods, ')');
    }
}
