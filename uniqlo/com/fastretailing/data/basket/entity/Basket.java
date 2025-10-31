package com.fastretailing.data.basket.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Basket.kt */
@Metadata
/* loaded from: classes.dex */
public final class Basket {

    @b("result")
    private final BasketResult result;

    @b("status")
    private final String status;

    public Basket(String str, BasketResult basketResult) {
        this.status = str;
        this.result = basketResult;
    }

    public static /* synthetic */ Basket copy$default(Basket basket, String str, BasketResult basketResult, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = basket.status;
        }
        if ((i10 & 2) != 0) {
            basketResult = basket.result;
        }
        return basket.copy(str, basketResult);
    }

    public final String component1() {
        return this.status;
    }

    public final BasketResult component2() {
        return this.result;
    }

    @NotNull
    public final Basket copy(String str, BasketResult basketResult) {
        return new Basket(str, basketResult);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Basket)) {
            return false;
        }
        Basket basket = (Basket) obj;
        if (Intrinsics.a(this.status, basket.status) && Intrinsics.a(this.result, basket.result)) {
            return true;
        }
        return false;
    }

    public final BasketResult getResult() {
        return this.result;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int hashCode;
        String str = this.status;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        BasketResult basketResult = this.result;
        if (basketResult != null) {
            i10 = basketResult.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        return "Basket(status=" + this.status + ", result=" + this.result + ')';
    }
}
