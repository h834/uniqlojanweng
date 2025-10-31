package com.fastretailing.data.product.entity;

import com.fastretailing.data.common.entity.SPABFFResponse;
import java.util.Map;
import kh.b;
import kotlin.Metadata;

/* compiled from: ProductPrice.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductPrice implements SPABFFResponse {

    @b("result")
    private final Map<String, L2Id> result;

    @b("status")
    private final String status;

    public ProductPrice(String str, Map<String, L2Id> map) {
        this.status = str;
        this.result = map;
    }

    public final Map<String, L2Id> getResult() {
        return this.result;
    }

    public final String getStatus() {
        return this.status;
    }
}
