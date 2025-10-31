package com.fastretailing.data.storebasket.entity;

import a0.a;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BasketProductCountResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class BasketProductCountResult {

    @b("productsCount1")
    private final BasketProductCountItem basketProductCountItem;

    @b("productsCount")
    private final Integer productsCount;

    public BasketProductCountResult(BasketProductCountItem basketProductCountItem, Integer num) {
        this.basketProductCountItem = basketProductCountItem;
        this.productsCount = num;
    }

    public static /* synthetic */ BasketProductCountResult copy$default(BasketProductCountResult basketProductCountResult, BasketProductCountItem basketProductCountItem, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            basketProductCountItem = basketProductCountResult.basketProductCountItem;
        }
        if ((i10 & 2) != 0) {
            num = basketProductCountResult.productsCount;
        }
        return basketProductCountResult.copy(basketProductCountItem, num);
    }

    public final BasketProductCountItem component1() {
        return this.basketProductCountItem;
    }

    public final Integer component2() {
        return this.productsCount;
    }

    @NotNull
    public final BasketProductCountResult copy(BasketProductCountItem basketProductCountItem, Integer num) {
        return new BasketProductCountResult(basketProductCountItem, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BasketProductCountResult)) {
            return false;
        }
        BasketProductCountResult basketProductCountResult = (BasketProductCountResult) obj;
        if (Intrinsics.a(this.basketProductCountItem, basketProductCountResult.basketProductCountItem) && Intrinsics.a(this.productsCount, basketProductCountResult.productsCount)) {
            return true;
        }
        return false;
    }

    public final BasketProductCountItem getBasketProductCountItem() {
        return this.basketProductCountItem;
    }

    public final Integer getProductsCount() {
        return this.productsCount;
    }

    public int hashCode() {
        int hashCode;
        BasketProductCountItem basketProductCountItem = this.basketProductCountItem;
        int i10 = 0;
        if (basketProductCountItem == null) {
            hashCode = 0;
        } else {
            hashCode = basketProductCountItem.hashCode();
        }
        int i11 = hashCode * 31;
        Integer num = this.productsCount;
        if (num != null) {
            i10 = num.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("BasketProductCountResult(basketProductCountItem=");
        sb2.append(this.basketProductCountItem);
        sb2.append(", productsCount=");
        return a.m(sb2, this.productsCount, ')');
    }
}
