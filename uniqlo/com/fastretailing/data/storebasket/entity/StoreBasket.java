package com.fastretailing.data.storebasket.entity;

import kh.b;
import kotlin.Metadata;

/* compiled from: StoreBasket.kt */
@Metadata
/* loaded from: classes.dex */
public final class StoreBasket {

    @b("result")
    private final StoreBasketResult result;

    @b("status")
    private final String status;

    public StoreBasket(String str, StoreBasketResult storeBasketResult) {
        this.status = str;
        this.result = storeBasketResult;
    }

    public final StoreBasketResult getResult() {
        return this.result;
    }

    public final String getStatus() {
        return this.status;
    }
}
