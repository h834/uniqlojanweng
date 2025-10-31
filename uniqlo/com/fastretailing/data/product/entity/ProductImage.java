package com.fastretailing.data.product.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductImage.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductImage {

    @b("colorDisplayCode")
    private final String colorDisplayCode;

    @b("model")
    private final List<Model> model;

    @b("modelSize")
    private final String modelSize;

    @b("productSize")
    private final String productSize;

    @b("url")
    private String url;

    @b("videoUrl")
    private final String videoUrl;

    public ProductImage(String str, String str2, String str3, String str4, String str5, List<Model> list) {
        this.colorDisplayCode = str;
        this.url = str2;
        this.videoUrl = str3;
        this.modelSize = str4;
        this.productSize = str5;
        this.model = list;
    }

    public static /* synthetic */ ProductImage copy$default(ProductImage productImage, String str, String str2, String str3, String str4, String str5, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = productImage.colorDisplayCode;
        }
        if ((i10 & 2) != 0) {
            str2 = productImage.url;
        }
        String str6 = str2;
        if ((i10 & 4) != 0) {
            str3 = productImage.videoUrl;
        }
        String str7 = str3;
        if ((i10 & 8) != 0) {
            str4 = productImage.modelSize;
        }
        String str8 = str4;
        if ((i10 & 16) != 0) {
            str5 = productImage.productSize;
        }
        String str9 = str5;
        if ((i10 & 32) != 0) {
            list = productImage.model;
        }
        return productImage.copy(str, str6, str7, str8, str9, list);
    }

    public final String component1() {
        return this.colorDisplayCode;
    }

    public final String component2() {
        return this.url;
    }

    public final String component3() {
        return this.videoUrl;
    }

    public final String component4() {
        return this.modelSize;
    }

    public final String component5() {
        return this.productSize;
    }

    public final List<Model> component6() {
        return this.model;
    }

    @NotNull
    public final ProductImage copy(String str, String str2, String str3, String str4, String str5, List<Model> list) {
        return new ProductImage(str, str2, str3, str4, str5, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductImage)) {
            return false;
        }
        ProductImage productImage = (ProductImage) obj;
        if (Intrinsics.a(this.colorDisplayCode, productImage.colorDisplayCode) && Intrinsics.a(this.url, productImage.url) && Intrinsics.a(this.videoUrl, productImage.videoUrl) && Intrinsics.a(this.modelSize, productImage.modelSize) && Intrinsics.a(this.productSize, productImage.productSize) && Intrinsics.a(this.model, productImage.model)) {
            return true;
        }
        return false;
    }

    public final String getColorDisplayCode() {
        return this.colorDisplayCode;
    }

    public final List<Model> getModel() {
        return this.model;
    }

    public final String getModelSize() {
        return this.modelSize;
    }

    public final String getProductSize() {
        return this.productSize;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        String str = this.colorDisplayCode;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.url;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.videoUrl;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.modelSize;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str5 = this.productSize;
        if (str5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str5.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        List<Model> list = this.model;
        if (list != null) {
            i10 = list.hashCode();
        }
        return i15 + i10;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ProductImage(colorDisplayCode=");
        sb2.append(this.colorDisplayCode);
        sb2.append(", url=");
        sb2.append(this.url);
        sb2.append(", videoUrl=");
        sb2.append(this.videoUrl);
        sb2.append(", modelSize=");
        sb2.append(this.modelSize);
        sb2.append(", productSize=");
        sb2.append(this.productSize);
        sb2.append(", model=");
        return x.j(sb2, this.model, ')');
    }
}
