package com.fastretailing.data.basket.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OrderSummaryEntry.kt */
@Metadata
/* loaded from: classes.dex */
public final class OrderSummaryEntry {

    @b("label")
    private final String label;

    @b("price")
    private final Price price;

    public OrderSummaryEntry(Price price, String str) {
        this.price = price;
        this.label = str;
    }

    public static /* synthetic */ OrderSummaryEntry copy$default(OrderSummaryEntry orderSummaryEntry, Price price, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            price = orderSummaryEntry.price;
        }
        if ((i10 & 2) != 0) {
            str = orderSummaryEntry.label;
        }
        return orderSummaryEntry.copy(price, str);
    }

    public final Price component1() {
        return this.price;
    }

    public final String component2() {
        return this.label;
    }

    @NotNull
    public final OrderSummaryEntry copy(Price price, String str) {
        return new OrderSummaryEntry(price, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderSummaryEntry)) {
            return false;
        }
        OrderSummaryEntry orderSummaryEntry = (OrderSummaryEntry) obj;
        if (Intrinsics.a(this.price, orderSummaryEntry.price) && Intrinsics.a(this.label, orderSummaryEntry.label)) {
            return true;
        }
        return false;
    }

    public final String getLabel() {
        return this.label;
    }

    public final Price getPrice() {
        return this.price;
    }

    public int hashCode() {
        int hashCode;
        Price price = this.price;
        int i10 = 0;
        if (price == null) {
            hashCode = 0;
        } else {
            hashCode = price.hashCode();
        }
        int i11 = hashCode * 31;
        String str = this.label;
        if (str != null) {
            i10 = str.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("OrderSummaryEntry(price=");
        sb2.append(this.price);
        sb2.append(", label=");
        return androidx.activity.b.h(sb2, this.label, ')');
    }
}
