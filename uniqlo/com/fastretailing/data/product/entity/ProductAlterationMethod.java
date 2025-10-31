package com.fastretailing.data.product.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductAlterationMethod.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductAlterationMethod {

    /* renamed from: id, reason: collision with root package name */
    @b("id")
    private final Integer f8011id;

    @b("lengths")
    private final List<Float> lengths;

    @b("name")
    private final String name;

    @b("plu")
    private final String plu;

    @b("price")
    private final ProductAlterationPrice price;

    public ProductAlterationMethod(Integer num, String str, String str2, ProductAlterationPrice productAlterationPrice, List<Float> list) {
        this.f8011id = num;
        this.name = str;
        this.plu = str2;
        this.price = productAlterationPrice;
        this.lengths = list;
    }

    public static /* synthetic */ ProductAlterationMethod copy$default(ProductAlterationMethod productAlterationMethod, Integer num, String str, String str2, ProductAlterationPrice productAlterationPrice, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = productAlterationMethod.f8011id;
        }
        if ((i10 & 2) != 0) {
            str = productAlterationMethod.name;
        }
        String str3 = str;
        if ((i10 & 4) != 0) {
            str2 = productAlterationMethod.plu;
        }
        String str4 = str2;
        if ((i10 & 8) != 0) {
            productAlterationPrice = productAlterationMethod.price;
        }
        ProductAlterationPrice productAlterationPrice2 = productAlterationPrice;
        if ((i10 & 16) != 0) {
            list = productAlterationMethod.lengths;
        }
        return productAlterationMethod.copy(num, str3, str4, productAlterationPrice2, list);
    }

    public final Integer component1() {
        return this.f8011id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.plu;
    }

    public final ProductAlterationPrice component4() {
        return this.price;
    }

    public final List<Float> component5() {
        return this.lengths;
    }

    @NotNull
    public final ProductAlterationMethod copy(Integer num, String str, String str2, ProductAlterationPrice productAlterationPrice, List<Float> list) {
        return new ProductAlterationMethod(num, str, str2, productAlterationPrice, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductAlterationMethod)) {
            return false;
        }
        ProductAlterationMethod productAlterationMethod = (ProductAlterationMethod) obj;
        if (Intrinsics.a(this.f8011id, productAlterationMethod.f8011id) && Intrinsics.a(this.name, productAlterationMethod.name) && Intrinsics.a(this.plu, productAlterationMethod.plu) && Intrinsics.a(this.price, productAlterationMethod.price) && Intrinsics.a(this.lengths, productAlterationMethod.lengths)) {
            return true;
        }
        return false;
    }

    public final Integer getId() {
        return this.f8011id;
    }

    public final List<Float> getLengths() {
        return this.lengths;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPlu() {
        return this.plu;
    }

    public final ProductAlterationPrice getPrice() {
        return this.price;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        Integer num = this.f8011id;
        int i10 = 0;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i11 = hashCode * 31;
        String str = this.name;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str2 = this.plu;
        if (str2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str2.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        ProductAlterationPrice productAlterationPrice = this.price;
        if (productAlterationPrice == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = productAlterationPrice.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        List<Float> list = this.lengths;
        if (list != null) {
            i10 = list.hashCode();
        }
        return i14 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ProductAlterationMethod(id=");
        sb2.append(this.f8011id);
        sb2.append(", name=");
        sb2.append(this.name);
        sb2.append(", plu=");
        sb2.append(this.plu);
        sb2.append(", price=");
        sb2.append(this.price);
        sb2.append(", lengths=");
        return x.j(sb2, this.lengths, ')');
    }
}
