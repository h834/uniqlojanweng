package com.fastretailing.data.preferences.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Cart.kt */
@Metadata
/* loaded from: classes.dex */
public final class Cart {
    private final int cartNumber;

    @NotNull
    private final String cartToken;
    private final int productsInCart;

    public Cart(int i10, int i11, @NotNull String cartToken) {
        Intrinsics.checkNotNullParameter(cartToken, "cartToken");
        this.cartNumber = i10;
        this.productsInCart = i11;
        this.cartToken = cartToken;
    }

    public final int getCartNumber() {
        return this.cartNumber;
    }

    @NotNull
    public final String getCartToken() {
        return this.cartToken;
    }

    public final int getProductsInCart() {
        return this.productsInCart;
    }
}
