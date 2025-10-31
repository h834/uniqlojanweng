package com.fastretailing.data.product.entity;

import ag.x;
import b8.c;
import com.google.gson.JsonSyntaxException;
import java.lang.reflect.Type;
import java.util.List;
import jh.h;
import jh.j;
import jh.k;
import jh.l;
import jh.m;
import jh.o;
import kh.a;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductSubImage.kt */
@a(Deserializer.class)
@Metadata
/* loaded from: classes.dex */
public final class ProductSubImage {

    @b("model")
    private final List<Model> model;

    @b("modelSize")
    private final String modelSize;

    @b("productSize")
    private final String productSize;

    @b("url")
    private final String url;

    @b("videoUrl")
    private final String videoUrl;

    /* compiled from: ProductSubImage.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Deserializer implements l<ProductSubImage> {
        private final ProductSubImage getProductSubImageV1(m mVar) {
            return new ProductSubImage(mVar.h(), null, null, null, null);
        }

        private final ProductSubImage getProductSubImageV2(m mVar) {
            o a10 = mVar.a();
            return new ProductSubImage(c.a(a10, "url"), c.a(a10, "videoUrl"), c.a(a10, "modelSize"), c.a(a10, "productSize"), transformToModelList((j) a10.f18057a.get("model")));
        }

        private final List<Model> transformToModelList(m mVar) {
            Object f10;
            try {
                Type type = new oh.a<List<? extends Model>>() { // from class: com.fastretailing.data.product.entity.ProductSubImage$Deserializer$transformToModelList$listType$1
                }.getType();
                h hVar = new h();
                oh.a<?> aVar = oh.a.get(type);
                if (mVar == null) {
                    f10 = null;
                } else {
                    f10 = hVar.f(new com.google.gson.internal.bind.a(mVar), aVar);
                }
                return (List) f10;
            } catch (JsonSyntaxException unused) {
                return null;
            }
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // jh.l
        public ProductSubImage deserialize(m mVar, Type type, k kVar) {
            if (mVar == null) {
                return null;
            }
            if (mVar instanceof o) {
                return getProductSubImageV2(mVar);
            }
            return getProductSubImageV1(mVar);
        }
    }

    public ProductSubImage(String str, String str2, String str3, String str4, List<Model> list) {
        this.url = str;
        this.videoUrl = str2;
        this.modelSize = str3;
        this.productSize = str4;
        this.model = list;
    }

    public static /* synthetic */ ProductSubImage copy$default(ProductSubImage productSubImage, String str, String str2, String str3, String str4, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = productSubImage.url;
        }
        if ((i10 & 2) != 0) {
            str2 = productSubImage.videoUrl;
        }
        String str5 = str2;
        if ((i10 & 4) != 0) {
            str3 = productSubImage.modelSize;
        }
        String str6 = str3;
        if ((i10 & 8) != 0) {
            str4 = productSubImage.productSize;
        }
        String str7 = str4;
        if ((i10 & 16) != 0) {
            list = productSubImage.model;
        }
        return productSubImage.copy(str, str5, str6, str7, list);
    }

    public final String component1() {
        return this.url;
    }

    public final String component2() {
        return this.videoUrl;
    }

    public final String component3() {
        return this.modelSize;
    }

    public final String component4() {
        return this.productSize;
    }

    public final List<Model> component5() {
        return this.model;
    }

    @NotNull
    public final ProductSubImage copy(String str, String str2, String str3, String str4, List<Model> list) {
        return new ProductSubImage(str, str2, str3, str4, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductSubImage)) {
            return false;
        }
        ProductSubImage productSubImage = (ProductSubImage) obj;
        if (Intrinsics.a(this.url, productSubImage.url) && Intrinsics.a(this.videoUrl, productSubImage.videoUrl) && Intrinsics.a(this.modelSize, productSubImage.modelSize) && Intrinsics.a(this.productSize, productSubImage.productSize) && Intrinsics.a(this.model, productSubImage.model)) {
            return true;
        }
        return false;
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
        String str = this.url;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.videoUrl;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.modelSize;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.productSize;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        List<Model> list = this.model;
        if (list != null) {
            i10 = list.hashCode();
        }
        return i14 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ProductSubImage(url=");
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
