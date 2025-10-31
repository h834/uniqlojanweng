package com.fastretailing.data.product.entity;

import a0.a;
import androidx.activity.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductCategoryKey.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductCategoryKey {

    @NotNull
    private final String categoryKey;

    @NotNull
    private final String categoryName;

    @NotNull
    private final String classKey;

    @NotNull
    private final String className;

    @NotNull
    private final String genderKey;

    @NotNull
    private final String priority;

    public ProductCategoryKey(@NotNull String priority, @NotNull String genderKey, @NotNull String classKey, @NotNull String categoryKey, @NotNull String className, @NotNull String categoryName) {
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(genderKey, "genderKey");
        Intrinsics.checkNotNullParameter(classKey, "classKey");
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        this.priority = priority;
        this.genderKey = genderKey;
        this.classKey = classKey;
        this.categoryKey = categoryKey;
        this.className = className;
        this.categoryName = categoryName;
    }

    public static /* synthetic */ ProductCategoryKey copy$default(ProductCategoryKey productCategoryKey, String str, String str2, String str3, String str4, String str5, String str6, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = productCategoryKey.priority;
        }
        if ((i10 & 2) != 0) {
            str2 = productCategoryKey.genderKey;
        }
        String str7 = str2;
        if ((i10 & 4) != 0) {
            str3 = productCategoryKey.classKey;
        }
        String str8 = str3;
        if ((i10 & 8) != 0) {
            str4 = productCategoryKey.categoryKey;
        }
        String str9 = str4;
        if ((i10 & 16) != 0) {
            str5 = productCategoryKey.className;
        }
        String str10 = str5;
        if ((i10 & 32) != 0) {
            str6 = productCategoryKey.categoryName;
        }
        return productCategoryKey.copy(str, str7, str8, str9, str10, str6);
    }

    @NotNull
    public final String component1() {
        return this.priority;
    }

    @NotNull
    public final String component2() {
        return this.genderKey;
    }

    @NotNull
    public final String component3() {
        return this.classKey;
    }

    @NotNull
    public final String component4() {
        return this.categoryKey;
    }

    @NotNull
    public final String component5() {
        return this.className;
    }

    @NotNull
    public final String component6() {
        return this.categoryName;
    }

    @NotNull
    public final ProductCategoryKey copy(@NotNull String priority, @NotNull String genderKey, @NotNull String classKey, @NotNull String categoryKey, @NotNull String className, @NotNull String categoryName) {
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(genderKey, "genderKey");
        Intrinsics.checkNotNullParameter(classKey, "classKey");
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        return new ProductCategoryKey(priority, genderKey, classKey, categoryKey, className, categoryName);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCategoryKey)) {
            return false;
        }
        ProductCategoryKey productCategoryKey = (ProductCategoryKey) obj;
        if (Intrinsics.a(this.priority, productCategoryKey.priority) && Intrinsics.a(this.genderKey, productCategoryKey.genderKey) && Intrinsics.a(this.classKey, productCategoryKey.classKey) && Intrinsics.a(this.categoryKey, productCategoryKey.categoryKey) && Intrinsics.a(this.className, productCategoryKey.className) && Intrinsics.a(this.categoryName, productCategoryKey.categoryName)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getCategoryKey() {
        return this.categoryKey;
    }

    @NotNull
    public final String getCategoryName() {
        return this.categoryName;
    }

    @NotNull
    public final String getClassKey() {
        return this.classKey;
    }

    @NotNull
    public final String getClassName() {
        return this.className;
    }

    @NotNull
    public final String getGenderKey() {
        return this.genderKey;
    }

    @NotNull
    public final String getPriority() {
        return this.priority;
    }

    public int hashCode() {
        return this.categoryName.hashCode() + a.d(this.className, a.d(this.categoryKey, a.d(this.classKey, a.d(this.genderKey, this.priority.hashCode() * 31, 31), 31), 31), 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ProductCategoryKey(priority=");
        sb2.append(this.priority);
        sb2.append(", genderKey=");
        sb2.append(this.genderKey);
        sb2.append(", classKey=");
        sb2.append(this.classKey);
        sb2.append(", categoryKey=");
        sb2.append(this.categoryKey);
        sb2.append(", className=");
        sb2.append(this.className);
        sb2.append(", categoryName=");
        return b.h(sb2, this.categoryName, ')');
    }
}
