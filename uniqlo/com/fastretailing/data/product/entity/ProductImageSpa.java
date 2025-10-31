package com.fastretailing.data.product.entity;

import ag.x;
import java.util.List;
import java.util.Map;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductImageSpa.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductImageSpa {

    @b("image")
    private final String image;

    @b("model")
    private final List<Model> model;

    @b("video")
    private final String video;

    /* compiled from: ProductImageSpa.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Model {

        @b("modelExpirationDate")
        private final Map<String, String> modelExpirationDate;

        @b("modelId")
        private final String modelId;

        @b("modelSize")
        private final Map<String, ModelSize> modelSize;

        @b("products")
        private final List<ModelProduct> products;

        public Model(String str, Map<String, ModelSize> map, List<ModelProduct> list, Map<String, String> map2) {
            this.modelId = str;
            this.modelSize = map;
            this.products = list;
            this.modelExpirationDate = map2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Model copy$default(Model model, String str, Map map, List list, Map map2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = model.modelId;
            }
            if ((i10 & 2) != 0) {
                map = model.modelSize;
            }
            if ((i10 & 4) != 0) {
                list = model.products;
            }
            if ((i10 & 8) != 0) {
                map2 = model.modelExpirationDate;
            }
            return model.copy(str, map, list, map2);
        }

        public final String component1() {
            return this.modelId;
        }

        public final Map<String, ModelSize> component2() {
            return this.modelSize;
        }

        public final List<ModelProduct> component3() {
            return this.products;
        }

        public final Map<String, String> component4() {
            return this.modelExpirationDate;
        }

        @NotNull
        public final Model copy(String str, Map<String, ModelSize> map, List<ModelProduct> list, Map<String, String> map2) {
            return new Model(str, map, list, map2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Model)) {
                return false;
            }
            Model model = (Model) obj;
            if (Intrinsics.a(this.modelId, model.modelId) && Intrinsics.a(this.modelSize, model.modelSize) && Intrinsics.a(this.products, model.products) && Intrinsics.a(this.modelExpirationDate, model.modelExpirationDate)) {
                return true;
            }
            return false;
        }

        public final Map<String, String> getModelExpirationDate() {
            return this.modelExpirationDate;
        }

        public final String getModelId() {
            return this.modelId;
        }

        public final Map<String, ModelSize> getModelSize() {
            return this.modelSize;
        }

        public final List<ModelProduct> getProducts() {
            return this.products;
        }

        public int hashCode() {
            int hashCode;
            int hashCode2;
            int hashCode3;
            String str = this.modelId;
            int i10 = 0;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i11 = hashCode * 31;
            Map<String, ModelSize> map = this.modelSize;
            if (map == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = map.hashCode();
            }
            int i12 = (i11 + hashCode2) * 31;
            List<ModelProduct> list = this.products;
            if (list == null) {
                hashCode3 = 0;
            } else {
                hashCode3 = list.hashCode();
            }
            int i13 = (i12 + hashCode3) * 31;
            Map<String, String> map2 = this.modelExpirationDate;
            if (map2 != null) {
                i10 = map2.hashCode();
            }
            return i13 + i10;
        }

        @NotNull
        public String toString() {
            return "Model(modelId=" + this.modelId + ", modelSize=" + this.modelSize + ", products=" + this.products + ", modelExpirationDate=" + this.modelExpirationDate + ')';
        }
    }

    /* compiled from: ProductImageSpa.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class ModelProduct {

        @b("colorCode")
        private final String colorCode;

        @b("itemId")
        private final String itemId;

        @b("sampleCode")
        private final String sampleCode;

        @b("sizeCode")
        private final String sizeCode;

        public ModelProduct(String str, String str2, String str3, String str4) {
            this.itemId = str;
            this.sampleCode = str2;
            this.colorCode = str3;
            this.sizeCode = str4;
        }

        public static /* synthetic */ ModelProduct copy$default(ModelProduct modelProduct, String str, String str2, String str3, String str4, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = modelProduct.itemId;
            }
            if ((i10 & 2) != 0) {
                str2 = modelProduct.sampleCode;
            }
            if ((i10 & 4) != 0) {
                str3 = modelProduct.colorCode;
            }
            if ((i10 & 8) != 0) {
                str4 = modelProduct.sizeCode;
            }
            return modelProduct.copy(str, str2, str3, str4);
        }

        public final String component1() {
            return this.itemId;
        }

        public final String component2() {
            return this.sampleCode;
        }

        public final String component3() {
            return this.colorCode;
        }

        public final String component4() {
            return this.sizeCode;
        }

        @NotNull
        public final ModelProduct copy(String str, String str2, String str3, String str4) {
            return new ModelProduct(str, str2, str3, str4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ModelProduct)) {
                return false;
            }
            ModelProduct modelProduct = (ModelProduct) obj;
            if (Intrinsics.a(this.itemId, modelProduct.itemId) && Intrinsics.a(this.sampleCode, modelProduct.sampleCode) && Intrinsics.a(this.colorCode, modelProduct.colorCode) && Intrinsics.a(this.sizeCode, modelProduct.sizeCode)) {
                return true;
            }
            return false;
        }

        public final String getColorCode() {
            return this.colorCode;
        }

        public final String getItemId() {
            return this.itemId;
        }

        public final String getSampleCode() {
            return this.sampleCode;
        }

        public final String getSizeCode() {
            return this.sizeCode;
        }

        public int hashCode() {
            int hashCode;
            int hashCode2;
            int hashCode3;
            String str = this.itemId;
            int i10 = 0;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i11 = hashCode * 31;
            String str2 = this.sampleCode;
            if (str2 == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = str2.hashCode();
            }
            int i12 = (i11 + hashCode2) * 31;
            String str3 = this.colorCode;
            if (str3 == null) {
                hashCode3 = 0;
            } else {
                hashCode3 = str3.hashCode();
            }
            int i13 = (i12 + hashCode3) * 31;
            String str4 = this.sizeCode;
            if (str4 != null) {
                i10 = str4.hashCode();
            }
            return i13 + i10;
        }

        @NotNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder("ModelProduct(itemId=");
            sb2.append(this.itemId);
            sb2.append(", sampleCode=");
            sb2.append(this.sampleCode);
            sb2.append(", colorCode=");
            sb2.append(this.colorCode);
            sb2.append(", sizeCode=");
            return androidx.activity.b.h(sb2, this.sizeCode, ')');
        }
    }

    /* compiled from: ProductImageSpa.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class ModelSize {

        @b("bustSize")
        private final String bustSize;

        @b("height")
        private final String height;

        @b("hipSize")
        private final String hipSize;

        @b("waistSize")
        private final String waistSize;

        public ModelSize(String str, String str2, String str3, String str4) {
            this.height = str;
            this.bustSize = str2;
            this.waistSize = str3;
            this.hipSize = str4;
        }

        public static /* synthetic */ ModelSize copy$default(ModelSize modelSize, String str, String str2, String str3, String str4, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = modelSize.height;
            }
            if ((i10 & 2) != 0) {
                str2 = modelSize.bustSize;
            }
            if ((i10 & 4) != 0) {
                str3 = modelSize.waistSize;
            }
            if ((i10 & 8) != 0) {
                str4 = modelSize.hipSize;
            }
            return modelSize.copy(str, str2, str3, str4);
        }

        public final String component1() {
            return this.height;
        }

        public final String component2() {
            return this.bustSize;
        }

        public final String component3() {
            return this.waistSize;
        }

        public final String component4() {
            return this.hipSize;
        }

        @NotNull
        public final ModelSize copy(String str, String str2, String str3, String str4) {
            return new ModelSize(str, str2, str3, str4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ModelSize)) {
                return false;
            }
            ModelSize modelSize = (ModelSize) obj;
            if (Intrinsics.a(this.height, modelSize.height) && Intrinsics.a(this.bustSize, modelSize.bustSize) && Intrinsics.a(this.waistSize, modelSize.waistSize) && Intrinsics.a(this.hipSize, modelSize.hipSize)) {
                return true;
            }
            return false;
        }

        public final String getBustSize() {
            return this.bustSize;
        }

        public final String getHeight() {
            return this.height;
        }

        public final String getHipSize() {
            return this.hipSize;
        }

        public final String getWaistSize() {
            return this.waistSize;
        }

        public int hashCode() {
            int hashCode;
            int hashCode2;
            int hashCode3;
            String str = this.height;
            int i10 = 0;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i11 = hashCode * 31;
            String str2 = this.bustSize;
            if (str2 == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = str2.hashCode();
            }
            int i12 = (i11 + hashCode2) * 31;
            String str3 = this.waistSize;
            if (str3 == null) {
                hashCode3 = 0;
            } else {
                hashCode3 = str3.hashCode();
            }
            int i13 = (i12 + hashCode3) * 31;
            String str4 = this.hipSize;
            if (str4 != null) {
                i10 = str4.hashCode();
            }
            return i13 + i10;
        }

        @NotNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder("ModelSize(height=");
            sb2.append(this.height);
            sb2.append(", bustSize=");
            sb2.append(this.bustSize);
            sb2.append(", waistSize=");
            sb2.append(this.waistSize);
            sb2.append(", hipSize=");
            return androidx.activity.b.h(sb2, this.hipSize, ')');
        }
    }

    public ProductImageSpa(String str, String str2, List<Model> list) {
        this.image = str;
        this.video = str2;
        this.model = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductImageSpa copy$default(ProductImageSpa productImageSpa, String str, String str2, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = productImageSpa.image;
        }
        if ((i10 & 2) != 0) {
            str2 = productImageSpa.video;
        }
        if ((i10 & 4) != 0) {
            list = productImageSpa.model;
        }
        return productImageSpa.copy(str, str2, list);
    }

    public final String component1() {
        return this.image;
    }

    public final String component2() {
        return this.video;
    }

    public final List<Model> component3() {
        return this.model;
    }

    @NotNull
    public final ProductImageSpa copy(String str, String str2, List<Model> list) {
        return new ProductImageSpa(str, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductImageSpa)) {
            return false;
        }
        ProductImageSpa productImageSpa = (ProductImageSpa) obj;
        if (Intrinsics.a(this.image, productImageSpa.image) && Intrinsics.a(this.video, productImageSpa.video) && Intrinsics.a(this.model, productImageSpa.model)) {
            return true;
        }
        return false;
    }

    public final String getImage() {
        return this.image;
    }

    public final List<Model> getModel() {
        return this.model;
    }

    public final String getVideo() {
        return this.video;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        String str = this.image;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.video;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        List<Model> list = this.model;
        if (list != null) {
            i10 = list.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ProductImageSpa(image=");
        sb2.append(this.image);
        sb2.append(", video=");
        sb2.append(this.video);
        sb2.append(", model=");
        return x.j(sb2, this.model, ')');
    }
}
