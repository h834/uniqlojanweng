package com.fastretailing.data.basket.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PostBasketPriceSummary.kt */
@Metadata
/* loaded from: classes.dex */
public final class PostBasketPriceSummary {

    @b("currency")
    @NotNull
    private final String currency;

    @b("price")
    private final float price;

    public PostBasketPriceSummary(@NotNull String currency, float f10) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        this.currency = currency;
        this.price = f10;
    }

    public static /* synthetic */ PostBasketPriceSummary copy$default(PostBasketPriceSummary postBasketPriceSummary, String str, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = postBasketPriceSummary.currency;
        }
        if ((i10 & 2) != 0) {
            f10 = postBasketPriceSummary.price;
        }
        return postBasketPriceSummary.copy(str, f10);
    }

    @NotNull
    public final String component1() {
        return this.currency;
    }

    public final float component2() {
        return this.price;
    }

    @NotNull
    public final PostBasketPriceSummary copy(@NotNull String currency, float f10) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        return new PostBasketPriceSummary(currency, f10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PostBasketPriceSummary)) {
            return false;
        }
        PostBasketPriceSummary postBasketPriceSummary = (PostBasketPriceSummary) obj;
        if (Intrinsics.a(this.currency, postBasketPriceSummary.currency) && Float.compare(this.price, postBasketPriceSummary.price) == 0) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getCurrency() {
        return this.currency;
    }

    public final float getPrice() {
        return this.price;
    }

    public int hashCode() {
        return Float.hashCode(this.price) + (this.currency.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "PostBasketPriceSummary(currency=" + this.currency + ", price=" + this.price + ')';
    }
}
