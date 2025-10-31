package com.fastretailing.data.storebasket.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: L2StoreBasketOrderSummaryEntity.kt */
@Metadata
/* loaded from: classes.dex */
public final class L2StoreBasketOrderSummaryEntity {

    @b("itemsSubtotal")
    private final L2StoreBasketOrderSummaryEntryEntity itemsSubtotal;

    @b("productsCount")
    private final int productsCount;

    @b("subtotal")
    private final L2StoreBasketOrderSummaryEntryEntity subtotal;

    @b("tax")
    private final L2StoreBasketOrderSummaryEntryEntity tax;

    @b("total")
    private final L2StoreBasketOrderSummaryEntryEntity total;

    public L2StoreBasketOrderSummaryEntity(int i10, L2StoreBasketOrderSummaryEntryEntity l2StoreBasketOrderSummaryEntryEntity, L2StoreBasketOrderSummaryEntryEntity l2StoreBasketOrderSummaryEntryEntity2, L2StoreBasketOrderSummaryEntryEntity l2StoreBasketOrderSummaryEntryEntity3, L2StoreBasketOrderSummaryEntryEntity l2StoreBasketOrderSummaryEntryEntity4) {
        this.productsCount = i10;
        this.itemsSubtotal = l2StoreBasketOrderSummaryEntryEntity;
        this.subtotal = l2StoreBasketOrderSummaryEntryEntity2;
        this.tax = l2StoreBasketOrderSummaryEntryEntity3;
        this.total = l2StoreBasketOrderSummaryEntryEntity4;
    }

    public static /* synthetic */ L2StoreBasketOrderSummaryEntity copy$default(L2StoreBasketOrderSummaryEntity l2StoreBasketOrderSummaryEntity, int i10, L2StoreBasketOrderSummaryEntryEntity l2StoreBasketOrderSummaryEntryEntity, L2StoreBasketOrderSummaryEntryEntity l2StoreBasketOrderSummaryEntryEntity2, L2StoreBasketOrderSummaryEntryEntity l2StoreBasketOrderSummaryEntryEntity3, L2StoreBasketOrderSummaryEntryEntity l2StoreBasketOrderSummaryEntryEntity4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = l2StoreBasketOrderSummaryEntity.productsCount;
        }
        if ((i11 & 2) != 0) {
            l2StoreBasketOrderSummaryEntryEntity = l2StoreBasketOrderSummaryEntity.itemsSubtotal;
        }
        L2StoreBasketOrderSummaryEntryEntity l2StoreBasketOrderSummaryEntryEntity5 = l2StoreBasketOrderSummaryEntryEntity;
        if ((i11 & 4) != 0) {
            l2StoreBasketOrderSummaryEntryEntity2 = l2StoreBasketOrderSummaryEntity.subtotal;
        }
        L2StoreBasketOrderSummaryEntryEntity l2StoreBasketOrderSummaryEntryEntity6 = l2StoreBasketOrderSummaryEntryEntity2;
        if ((i11 & 8) != 0) {
            l2StoreBasketOrderSummaryEntryEntity3 = l2StoreBasketOrderSummaryEntity.tax;
        }
        L2StoreBasketOrderSummaryEntryEntity l2StoreBasketOrderSummaryEntryEntity7 = l2StoreBasketOrderSummaryEntryEntity3;
        if ((i11 & 16) != 0) {
            l2StoreBasketOrderSummaryEntryEntity4 = l2StoreBasketOrderSummaryEntity.total;
        }
        return l2StoreBasketOrderSummaryEntity.copy(i10, l2StoreBasketOrderSummaryEntryEntity5, l2StoreBasketOrderSummaryEntryEntity6, l2StoreBasketOrderSummaryEntryEntity7, l2StoreBasketOrderSummaryEntryEntity4);
    }

    public final int component1() {
        return this.productsCount;
    }

    public final L2StoreBasketOrderSummaryEntryEntity component2() {
        return this.itemsSubtotal;
    }

    public final L2StoreBasketOrderSummaryEntryEntity component3() {
        return this.subtotal;
    }

    public final L2StoreBasketOrderSummaryEntryEntity component4() {
        return this.tax;
    }

    public final L2StoreBasketOrderSummaryEntryEntity component5() {
        return this.total;
    }

    @NotNull
    public final L2StoreBasketOrderSummaryEntity copy(int i10, L2StoreBasketOrderSummaryEntryEntity l2StoreBasketOrderSummaryEntryEntity, L2StoreBasketOrderSummaryEntryEntity l2StoreBasketOrderSummaryEntryEntity2, L2StoreBasketOrderSummaryEntryEntity l2StoreBasketOrderSummaryEntryEntity3, L2StoreBasketOrderSummaryEntryEntity l2StoreBasketOrderSummaryEntryEntity4) {
        return new L2StoreBasketOrderSummaryEntity(i10, l2StoreBasketOrderSummaryEntryEntity, l2StoreBasketOrderSummaryEntryEntity2, l2StoreBasketOrderSummaryEntryEntity3, l2StoreBasketOrderSummaryEntryEntity4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L2StoreBasketOrderSummaryEntity)) {
            return false;
        }
        L2StoreBasketOrderSummaryEntity l2StoreBasketOrderSummaryEntity = (L2StoreBasketOrderSummaryEntity) obj;
        if (this.productsCount == l2StoreBasketOrderSummaryEntity.productsCount && Intrinsics.a(this.itemsSubtotal, l2StoreBasketOrderSummaryEntity.itemsSubtotal) && Intrinsics.a(this.subtotal, l2StoreBasketOrderSummaryEntity.subtotal) && Intrinsics.a(this.tax, l2StoreBasketOrderSummaryEntity.tax) && Intrinsics.a(this.total, l2StoreBasketOrderSummaryEntity.total)) {
            return true;
        }
        return false;
    }

    public final L2StoreBasketOrderSummaryEntryEntity getItemsSubtotal() {
        return this.itemsSubtotal;
    }

    public final int getProductsCount() {
        return this.productsCount;
    }

    public final L2StoreBasketOrderSummaryEntryEntity getSubtotal() {
        return this.subtotal;
    }

    public final L2StoreBasketOrderSummaryEntryEntity getTax() {
        return this.tax;
    }

    public final L2StoreBasketOrderSummaryEntryEntity getTotal() {
        return this.total;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4 = Integer.hashCode(this.productsCount) * 31;
        L2StoreBasketOrderSummaryEntryEntity l2StoreBasketOrderSummaryEntryEntity = this.itemsSubtotal;
        int i10 = 0;
        if (l2StoreBasketOrderSummaryEntryEntity == null) {
            hashCode = 0;
        } else {
            hashCode = l2StoreBasketOrderSummaryEntryEntity.hashCode();
        }
        int i11 = (hashCode4 + hashCode) * 31;
        L2StoreBasketOrderSummaryEntryEntity l2StoreBasketOrderSummaryEntryEntity2 = this.subtotal;
        if (l2StoreBasketOrderSummaryEntryEntity2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = l2StoreBasketOrderSummaryEntryEntity2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        L2StoreBasketOrderSummaryEntryEntity l2StoreBasketOrderSummaryEntryEntity3 = this.tax;
        if (l2StoreBasketOrderSummaryEntryEntity3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = l2StoreBasketOrderSummaryEntryEntity3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        L2StoreBasketOrderSummaryEntryEntity l2StoreBasketOrderSummaryEntryEntity4 = this.total;
        if (l2StoreBasketOrderSummaryEntryEntity4 != null) {
            i10 = l2StoreBasketOrderSummaryEntryEntity4.hashCode();
        }
        return i13 + i10;
    }

    @NotNull
    public String toString() {
        return "L2StoreBasketOrderSummaryEntity(productsCount=" + this.productsCount + ", itemsSubtotal=" + this.itemsSubtotal + ", subtotal=" + this.subtotal + ", tax=" + this.tax + ", total=" + this.total + ')';
    }
}
