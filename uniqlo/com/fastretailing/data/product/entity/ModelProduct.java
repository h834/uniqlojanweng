package com.fastretailing.data.product.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ModelProduct.kt */
@Metadata
/* loaded from: classes.dex */
public final class ModelProduct {

    @b("sizeCode")
    private final String sizeCode;

    public ModelProduct(String str) {
        this.sizeCode = str;
    }

    public static /* synthetic */ ModelProduct copy$default(ModelProduct modelProduct, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = modelProduct.sizeCode;
        }
        return modelProduct.copy(str);
    }

    public final String component1() {
        return this.sizeCode;
    }

    @NotNull
    public final ModelProduct copy(String str) {
        return new ModelProduct(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ModelProduct) && Intrinsics.a(this.sizeCode, ((ModelProduct) obj).sizeCode)) {
            return true;
        }
        return false;
    }

    public final String getSizeCode() {
        return this.sizeCode;
    }

    public int hashCode() {
        String str = this.sizeCode;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @NotNull
    public String toString() {
        return androidx.activity.b.h(new StringBuilder("ModelProduct(sizeCode="), this.sizeCode, ')');
    }
}
