package com.fastretailing.data.product.entity;

import java.util.Map;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Model.kt */
@Metadata
/* loaded from: classes.dex */
public final class Model {

    @b("modelSize")
    private final Map<String, ModelSize> modelSize;

    @b("products")
    private final ModelProduct products;

    public Model(Map<String, ModelSize> map, ModelProduct modelProduct) {
        this.modelSize = map;
        this.products = modelProduct;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Model copy$default(Model model, Map map, ModelProduct modelProduct, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            map = model.modelSize;
        }
        if ((i10 & 2) != 0) {
            modelProduct = model.products;
        }
        return model.copy(map, modelProduct);
    }

    public final Map<String, ModelSize> component1() {
        return this.modelSize;
    }

    public final ModelProduct component2() {
        return this.products;
    }

    @NotNull
    public final Model copy(Map<String, ModelSize> map, ModelProduct modelProduct) {
        return new Model(map, modelProduct);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Model)) {
            return false;
        }
        Model model = (Model) obj;
        if (Intrinsics.a(this.modelSize, model.modelSize) && Intrinsics.a(this.products, model.products)) {
            return true;
        }
        return false;
    }

    public final Map<String, ModelSize> getModelSize() {
        return this.modelSize;
    }

    public final ModelProduct getProducts() {
        return this.products;
    }

    public int hashCode() {
        int hashCode;
        Map<String, ModelSize> map = this.modelSize;
        int i10 = 0;
        if (map == null) {
            hashCode = 0;
        } else {
            hashCode = map.hashCode();
        }
        int i11 = hashCode * 31;
        ModelProduct modelProduct = this.products;
        if (modelProduct != null) {
            i10 = modelProduct.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        return "Model(modelSize=" + this.modelSize + ", products=" + this.products + ')';
    }
}
