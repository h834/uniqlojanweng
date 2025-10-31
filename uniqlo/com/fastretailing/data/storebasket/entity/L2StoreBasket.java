package com.fastretailing.data.storebasket.entity;

import com.fastretailing.data.common.entity.SPABFFResponse;
import kh.b;
import kotlin.Metadata;

/* compiled from: L2StoreBasket.kt */
@Metadata
/* loaded from: classes.dex */
public final class L2StoreBasket implements SPABFFResponse {

    @b("result")
    private final L2StoreBasketResult result;

    @b("status")
    private final String status;

    public L2StoreBasket(String str, L2StoreBasketResult l2StoreBasketResult) {
        this.status = str;
        this.result = l2StoreBasketResult;
    }

    public final L2StoreBasketResult getResult() {
        return this.result;
    }

    public final String getStatus() {
        return this.status;
    }
}
