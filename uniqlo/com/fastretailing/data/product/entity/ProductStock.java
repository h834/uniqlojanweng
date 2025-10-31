package com.fastretailing.data.product.entity;

import a0.f;
import ag.x;
import com.fastretailing.data.search.entity.StockStatus;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductStock.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductStock {

    @b("backInStock")
    private final boolean backInStock;

    @b("disableSizeChip")
    private final Boolean disableSizeChip;

    @b("preOrderEffectiveTime")
    private final String preOrderEffectiveTime;

    @b("quantity")
    private final int quantity;

    @b("statusLocalized")
    private final String statusLocalized;

    @b("statusCode")
    @NotNull
    private final StockStatus stockStatus;

    @b("storePurchaseFlag")
    private final Boolean storePurchaseFlag;

    @b("storeStockStatus")
    private final StockStatus storeStockStatus;

    @b("transitLocalized")
    private final String transitLocalized;

    @b("transitStatus")
    private final String transitStatus;

    public ProductStock(@NotNull StockStatus stockStatus, int i10, String str, String str2, String str3, boolean z10, String str4, Boolean bool, StockStatus stockStatus2, Boolean bool2) {
        Intrinsics.checkNotNullParameter(stockStatus, "stockStatus");
        this.stockStatus = stockStatus;
        this.quantity = i10;
        this.transitStatus = str;
        this.statusLocalized = str2;
        this.transitLocalized = str3;
        this.backInStock = z10;
        this.preOrderEffectiveTime = str4;
        this.disableSizeChip = bool;
        this.storeStockStatus = stockStatus2;
        this.storePurchaseFlag = bool2;
    }

    public static /* synthetic */ ProductStock copy$default(ProductStock productStock, StockStatus stockStatus, int i10, String str, String str2, String str3, boolean z10, String str4, Boolean bool, StockStatus stockStatus2, Boolean bool2, int i11, Object obj) {
        StockStatus stockStatus3;
        int i12;
        String str5;
        String str6;
        String str7;
        boolean z11;
        String str8;
        Boolean bool3;
        StockStatus stockStatus4;
        Boolean bool4;
        if ((i11 & 1) != 0) {
            stockStatus3 = productStock.stockStatus;
        } else {
            stockStatus3 = stockStatus;
        }
        if ((i11 & 2) != 0) {
            i12 = productStock.quantity;
        } else {
            i12 = i10;
        }
        if ((i11 & 4) != 0) {
            str5 = productStock.transitStatus;
        } else {
            str5 = str;
        }
        if ((i11 & 8) != 0) {
            str6 = productStock.statusLocalized;
        } else {
            str6 = str2;
        }
        if ((i11 & 16) != 0) {
            str7 = productStock.transitLocalized;
        } else {
            str7 = str3;
        }
        if ((i11 & 32) != 0) {
            z11 = productStock.backInStock;
        } else {
            z11 = z10;
        }
        if ((i11 & 64) != 0) {
            str8 = productStock.preOrderEffectiveTime;
        } else {
            str8 = str4;
        }
        if ((i11 & 128) != 0) {
            bool3 = productStock.disableSizeChip;
        } else {
            bool3 = bool;
        }
        if ((i11 & 256) != 0) {
            stockStatus4 = productStock.storeStockStatus;
        } else {
            stockStatus4 = stockStatus2;
        }
        if ((i11 & 512) != 0) {
            bool4 = productStock.storePurchaseFlag;
        } else {
            bool4 = bool2;
        }
        return productStock.copy(stockStatus3, i12, str5, str6, str7, z11, str8, bool3, stockStatus4, bool4);
    }

    @NotNull
    public final StockStatus component1() {
        return this.stockStatus;
    }

    public final Boolean component10() {
        return this.storePurchaseFlag;
    }

    public final int component2() {
        return this.quantity;
    }

    public final String component3() {
        return this.transitStatus;
    }

    public final String component4() {
        return this.statusLocalized;
    }

    public final String component5() {
        return this.transitLocalized;
    }

    public final boolean component6() {
        return this.backInStock;
    }

    public final String component7() {
        return this.preOrderEffectiveTime;
    }

    public final Boolean component8() {
        return this.disableSizeChip;
    }

    public final StockStatus component9() {
        return this.storeStockStatus;
    }

    @NotNull
    public final ProductStock copy(@NotNull StockStatus stockStatus, int i10, String str, String str2, String str3, boolean z10, String str4, Boolean bool, StockStatus stockStatus2, Boolean bool2) {
        Intrinsics.checkNotNullParameter(stockStatus, "stockStatus");
        return new ProductStock(stockStatus, i10, str, str2, str3, z10, str4, bool, stockStatus2, bool2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductStock)) {
            return false;
        }
        ProductStock productStock = (ProductStock) obj;
        if (this.stockStatus == productStock.stockStatus && this.quantity == productStock.quantity && Intrinsics.a(this.transitStatus, productStock.transitStatus) && Intrinsics.a(this.statusLocalized, productStock.statusLocalized) && Intrinsics.a(this.transitLocalized, productStock.transitLocalized) && this.backInStock == productStock.backInStock && Intrinsics.a(this.preOrderEffectiveTime, productStock.preOrderEffectiveTime) && Intrinsics.a(this.disableSizeChip, productStock.disableSizeChip) && this.storeStockStatus == productStock.storeStockStatus && Intrinsics.a(this.storePurchaseFlag, productStock.storePurchaseFlag)) {
            return true;
        }
        return false;
    }

    public final boolean getBackInStock() {
        return this.backInStock;
    }

    public final Boolean getDisableSizeChip() {
        return this.disableSizeChip;
    }

    public final String getPreOrderEffectiveTime() {
        return this.preOrderEffectiveTime;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    public final String getStatusLocalized() {
        return this.statusLocalized;
    }

    @NotNull
    public final StockStatus getStockStatus() {
        return this.stockStatus;
    }

    public final Boolean getStorePurchaseFlag() {
        return this.storePurchaseFlag;
    }

    public final StockStatus getStoreStockStatus() {
        return this.storeStockStatus;
    }

    public final String getTransitLocalized() {
        return this.transitLocalized;
    }

    public final String getTransitStatus() {
        return this.transitStatus;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int c10 = x.c(this.quantity, this.stockStatus.hashCode() * 31, 31);
        String str = this.transitStatus;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (c10 + hashCode) * 31;
        String str2 = this.statusLocalized;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.transitLocalized;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int d5 = f.d(this.backInStock, (i12 + hashCode3) * 31, 31);
        String str4 = this.preOrderEffectiveTime;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i13 = (d5 + hashCode4) * 31;
        Boolean bool = this.disableSizeChip;
        if (bool == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = bool.hashCode();
        }
        int i14 = (i13 + hashCode5) * 31;
        StockStatus stockStatus = this.storeStockStatus;
        if (stockStatus == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = stockStatus.hashCode();
        }
        int i15 = (i14 + hashCode6) * 31;
        Boolean bool2 = this.storePurchaseFlag;
        if (bool2 != null) {
            i10 = bool2.hashCode();
        }
        return i15 + i10;
    }

    @NotNull
    public String toString() {
        return "ProductStock(stockStatus=" + this.stockStatus + ", quantity=" + this.quantity + ", transitStatus=" + this.transitStatus + ", statusLocalized=" + this.statusLocalized + ", transitLocalized=" + this.transitLocalized + ", backInStock=" + this.backInStock + ", preOrderEffectiveTime=" + this.preOrderEffectiveTime + ", disableSizeChip=" + this.disableSizeChip + ", storeStockStatus=" + this.storeStockStatus + ", storePurchaseFlag=" + this.storePurchaseFlag + ')';
    }

    public /* synthetic */ ProductStock(StockStatus stockStatus, int i10, String str, String str2, String str3, boolean z10, String str4, Boolean bool, StockStatus stockStatus2, Boolean bool2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(stockStatus, i10, str, str2, str3, (i11 & 32) != 0 ? false : z10, str4, bool, stockStatus2, bool2);
    }
}
