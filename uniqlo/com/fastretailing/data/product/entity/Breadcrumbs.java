package com.fastretailing.data.product.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductDetailResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class Breadcrumbs {

    @b("category")
    private final BreadcrumbsData category;

    @b("class")
    private final BreadcrumbsData clazz;

    @b("gender")
    private final BreadcrumbsData gender;

    @b("subcategory")
    private final BreadcrumbsData subcategory;

    public Breadcrumbs(BreadcrumbsData breadcrumbsData, BreadcrumbsData breadcrumbsData2, BreadcrumbsData breadcrumbsData3, BreadcrumbsData breadcrumbsData4) {
        this.gender = breadcrumbsData;
        this.clazz = breadcrumbsData2;
        this.category = breadcrumbsData3;
        this.subcategory = breadcrumbsData4;
    }

    public static /* synthetic */ Breadcrumbs copy$default(Breadcrumbs breadcrumbs, BreadcrumbsData breadcrumbsData, BreadcrumbsData breadcrumbsData2, BreadcrumbsData breadcrumbsData3, BreadcrumbsData breadcrumbsData4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            breadcrumbsData = breadcrumbs.gender;
        }
        if ((i10 & 2) != 0) {
            breadcrumbsData2 = breadcrumbs.clazz;
        }
        if ((i10 & 4) != 0) {
            breadcrumbsData3 = breadcrumbs.category;
        }
        if ((i10 & 8) != 0) {
            breadcrumbsData4 = breadcrumbs.subcategory;
        }
        return breadcrumbs.copy(breadcrumbsData, breadcrumbsData2, breadcrumbsData3, breadcrumbsData4);
    }

    public final BreadcrumbsData component1() {
        return this.gender;
    }

    public final BreadcrumbsData component2() {
        return this.clazz;
    }

    public final BreadcrumbsData component3() {
        return this.category;
    }

    public final BreadcrumbsData component4() {
        return this.subcategory;
    }

    @NotNull
    public final Breadcrumbs copy(BreadcrumbsData breadcrumbsData, BreadcrumbsData breadcrumbsData2, BreadcrumbsData breadcrumbsData3, BreadcrumbsData breadcrumbsData4) {
        return new Breadcrumbs(breadcrumbsData, breadcrumbsData2, breadcrumbsData3, breadcrumbsData4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Breadcrumbs)) {
            return false;
        }
        Breadcrumbs breadcrumbs = (Breadcrumbs) obj;
        if (Intrinsics.a(this.gender, breadcrumbs.gender) && Intrinsics.a(this.clazz, breadcrumbs.clazz) && Intrinsics.a(this.category, breadcrumbs.category) && Intrinsics.a(this.subcategory, breadcrumbs.subcategory)) {
            return true;
        }
        return false;
    }

    public final BreadcrumbsData getCategory() {
        return this.category;
    }

    public final BreadcrumbsData getClazz() {
        return this.clazz;
    }

    public final BreadcrumbsData getGender() {
        return this.gender;
    }

    public final BreadcrumbsData getSubcategory() {
        return this.subcategory;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        BreadcrumbsData breadcrumbsData = this.gender;
        int i10 = 0;
        if (breadcrumbsData == null) {
            hashCode = 0;
        } else {
            hashCode = breadcrumbsData.hashCode();
        }
        int i11 = hashCode * 31;
        BreadcrumbsData breadcrumbsData2 = this.clazz;
        if (breadcrumbsData2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = breadcrumbsData2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        BreadcrumbsData breadcrumbsData3 = this.category;
        if (breadcrumbsData3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = breadcrumbsData3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        BreadcrumbsData breadcrumbsData4 = this.subcategory;
        if (breadcrumbsData4 != null) {
            i10 = breadcrumbsData4.hashCode();
        }
        return i13 + i10;
    }

    @NotNull
    public String toString() {
        return "Breadcrumbs(gender=" + this.gender + ", clazz=" + this.clazz + ", category=" + this.category + ", subcategory=" + this.subcategory + ')';
    }
}
