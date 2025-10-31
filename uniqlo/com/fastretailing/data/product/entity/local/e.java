package com.fastretailing.data.product.entity.local;

import com.fastretailing.data.collection.entity.ProductCollectionItem;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductCache.kt */
/* loaded from: classes.dex */
public final class e extends ms.j implements Function1<ProductCollectionItem, Boolean> {

    /* renamed from: a, reason: collision with root package name */
    public static final e f8098a = new e();

    public e() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(ProductCollectionItem productCollectionItem) {
        boolean z10;
        ProductCollectionItem it = productCollectionItem;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getProduct() != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
