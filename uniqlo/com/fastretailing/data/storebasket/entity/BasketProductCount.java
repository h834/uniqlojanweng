package com.fastretailing.data.storebasket.entity;

import com.fastretailing.data.common.entity.SPABFFResponse;
import kh.b;
import kotlin.Metadata;

/* compiled from: BasketProductCount.kt */
@Metadata
/* loaded from: classes.dex */
public final class BasketProductCount implements SPABFFResponse {

    @b("result")
    private final BasketProductCountResult result;

    @b("status")
    private final String status;

    public BasketProductCount(String str, BasketProductCountResult basketProductCountResult) {
        this.status = str;
        this.result = basketProductCountResult;
    }

    public final BasketProductCountResult getResult() {
        return this.result;
    }

    public final String getStatus() {
        return this.status;
    }
}
