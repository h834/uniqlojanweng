package com.fastretailing.data.basket.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PostBasketOrder.kt */
@Metadata
/* loaded from: classes.dex */
public final class PostBasketOrder {

    @b("price")
    private final PostBasketPriceSummary price;

    @b("type")
    private final BasketOrderType type;

    public PostBasketOrder(BasketOrderType basketOrderType, PostBasketPriceSummary postBasketPriceSummary) {
        this.type = basketOrderType;
        this.price = postBasketPriceSummary;
    }

    public static /* synthetic */ PostBasketOrder copy$default(PostBasketOrder postBasketOrder, BasketOrderType basketOrderType, PostBasketPriceSummary postBasketPriceSummary, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            basketOrderType = postBasketOrder.type;
        }
        if ((i10 & 2) != 0) {
            postBasketPriceSummary = postBasketOrder.price;
        }
        return postBasketOrder.copy(basketOrderType, postBasketPriceSummary);
    }

    public final BasketOrderType component1() {
        return this.type;
    }

    public final PostBasketPriceSummary component2() {
        return this.price;
    }

    @NotNull
    public final PostBasketOrder copy(BasketOrderType basketOrderType, PostBasketPriceSummary postBasketPriceSummary) {
        return new PostBasketOrder(basketOrderType, postBasketPriceSummary);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PostBasketOrder)) {
            return false;
        }
        PostBasketOrder postBasketOrder = (PostBasketOrder) obj;
        if (this.type == postBasketOrder.type && Intrinsics.a(this.price, postBasketOrder.price)) {
            return true;
        }
        return false;
    }

    public final PostBasketPriceSummary getPrice() {
        return this.price;
    }

    public final BasketOrderType getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode;
        BasketOrderType basketOrderType = this.type;
        int i10 = 0;
        if (basketOrderType == null) {
            hashCode = 0;
        } else {
            hashCode = basketOrderType.hashCode();
        }
        int i11 = hashCode * 31;
        PostBasketPriceSummary postBasketPriceSummary = this.price;
        if (postBasketPriceSummary != null) {
            i10 = postBasketPriceSummary.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        return "PostBasketOrder(type=" + this.type + ", price=" + this.price + ')';
    }
}
