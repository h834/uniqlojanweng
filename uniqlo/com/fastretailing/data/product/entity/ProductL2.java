package com.fastretailing.data.product.entity;

import a0.a;
import a0.f;
import com.fastretailing.data.search.entity.StockStatus;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductL2.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductL2 {

    @b("color")
    @NotNull
    private final ProductColorSpa color;

    @b("communicationCode")
    @NotNull
    private final String communicationCode;

    @b("display")
    private final boolean display;

    @b("flags")
    @NotNull
    private final ProductFlags flags;

    @b("l2Id")
    @NotNull
    private final String l2Id;

    @b("pld")
    @NotNull
    private final ProductPldSpa pld;

    @b("priceGroup")
    @NotNull
    private final String priceGroup;

    @b("productId")
    @NotNull
    private final String productId;

    @b("sales")
    private final boolean sales;

    @b("size")
    @NotNull
    private final ProductSizeSpa size;

    @b("stock")
    @NotNull
    private final Stock stock;

    /* compiled from: ProductL2.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Stock {

        @b("backInStockAvailable")
        private final Boolean backInStockAvailable;

        @b("earliestArrivalDate")
        private final Long earliestArrivalDate;

        @b("isPreOrder")
        private final Boolean isPreOrder;

        @b("quantity")
        private final Integer quantity;

        @b("statusCode")
        @NotNull
        private final StockStatus statusCode;

        @b("transitStatus")
        private final String transitStatus;

        public Stock(@NotNull StockStatus statusCode, Boolean bool, Long l10, Integer num, Boolean bool2, String str) {
            Intrinsics.checkNotNullParameter(statusCode, "statusCode");
            this.statusCode = statusCode;
            this.backInStockAvailable = bool;
            this.earliestArrivalDate = l10;
            this.quantity = num;
            this.isPreOrder = bool2;
            this.transitStatus = str;
        }

        public static /* synthetic */ Stock copy$default(Stock stock, StockStatus stockStatus, Boolean bool, Long l10, Integer num, Boolean bool2, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                stockStatus = stock.statusCode;
            }
            if ((i10 & 2) != 0) {
                bool = stock.backInStockAvailable;
            }
            Boolean bool3 = bool;
            if ((i10 & 4) != 0) {
                l10 = stock.earliestArrivalDate;
            }
            Long l11 = l10;
            if ((i10 & 8) != 0) {
                num = stock.quantity;
            }
            Integer num2 = num;
            if ((i10 & 16) != 0) {
                bool2 = stock.isPreOrder;
            }
            Boolean bool4 = bool2;
            if ((i10 & 32) != 0) {
                str = stock.transitStatus;
            }
            return stock.copy(stockStatus, bool3, l11, num2, bool4, str);
        }

        @NotNull
        public final StockStatus component1() {
            return this.statusCode;
        }

        public final Boolean component2() {
            return this.backInStockAvailable;
        }

        public final Long component3() {
            return this.earliestArrivalDate;
        }

        public final Integer component4() {
            return this.quantity;
        }

        public final Boolean component5() {
            return this.isPreOrder;
        }

        public final String component6() {
            return this.transitStatus;
        }

        @NotNull
        public final Stock copy(@NotNull StockStatus statusCode, Boolean bool, Long l10, Integer num, Boolean bool2, String str) {
            Intrinsics.checkNotNullParameter(statusCode, "statusCode");
            return new Stock(statusCode, bool, l10, num, bool2, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Stock)) {
                return false;
            }
            Stock stock = (Stock) obj;
            if (this.statusCode == stock.statusCode && Intrinsics.a(this.backInStockAvailable, stock.backInStockAvailable) && Intrinsics.a(this.earliestArrivalDate, stock.earliestArrivalDate) && Intrinsics.a(this.quantity, stock.quantity) && Intrinsics.a(this.isPreOrder, stock.isPreOrder) && Intrinsics.a(this.transitStatus, stock.transitStatus)) {
                return true;
            }
            return false;
        }

        public final Boolean getBackInStockAvailable() {
            return this.backInStockAvailable;
        }

        public final Long getEarliestArrivalDate() {
            return this.earliestArrivalDate;
        }

        public final Integer getQuantity() {
            return this.quantity;
        }

        @NotNull
        public final StockStatus getStatusCode() {
            return this.statusCode;
        }

        public final String getTransitStatus() {
            return this.transitStatus;
        }

        public int hashCode() {
            int hashCode;
            int hashCode2;
            int hashCode3;
            int hashCode4;
            int hashCode5 = this.statusCode.hashCode() * 31;
            Boolean bool = this.backInStockAvailable;
            int i10 = 0;
            if (bool == null) {
                hashCode = 0;
            } else {
                hashCode = bool.hashCode();
            }
            int i11 = (hashCode5 + hashCode) * 31;
            Long l10 = this.earliestArrivalDate;
            if (l10 == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = l10.hashCode();
            }
            int i12 = (i11 + hashCode2) * 31;
            Integer num = this.quantity;
            if (num == null) {
                hashCode3 = 0;
            } else {
                hashCode3 = num.hashCode();
            }
            int i13 = (i12 + hashCode3) * 31;
            Boolean bool2 = this.isPreOrder;
            if (bool2 == null) {
                hashCode4 = 0;
            } else {
                hashCode4 = bool2.hashCode();
            }
            int i14 = (i13 + hashCode4) * 31;
            String str = this.transitStatus;
            if (str != null) {
                i10 = str.hashCode();
            }
            return i14 + i10;
        }

        public final Boolean isPreOrder() {
            return this.isPreOrder;
        }

        @NotNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder("Stock(statusCode=");
            sb2.append(this.statusCode);
            sb2.append(", backInStockAvailable=");
            sb2.append(this.backInStockAvailable);
            sb2.append(", earliestArrivalDate=");
            sb2.append(this.earliestArrivalDate);
            sb2.append(", quantity=");
            sb2.append(this.quantity);
            sb2.append(", isPreOrder=");
            sb2.append(this.isPreOrder);
            sb2.append(", transitStatus=");
            return androidx.activity.b.h(sb2, this.transitStatus, ')');
        }
    }

    public ProductL2(@NotNull String l2Id, @NotNull String productId, @NotNull String priceGroup, @NotNull ProductFlags flags, @NotNull String communicationCode, @NotNull ProductColorSpa color, @NotNull ProductSizeSpa size, @NotNull ProductPldSpa pld, boolean z10, boolean z11, @NotNull Stock stock) {
        Intrinsics.checkNotNullParameter(l2Id, "l2Id");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(priceGroup, "priceGroup");
        Intrinsics.checkNotNullParameter(flags, "flags");
        Intrinsics.checkNotNullParameter(communicationCode, "communicationCode");
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(pld, "pld");
        Intrinsics.checkNotNullParameter(stock, "stock");
        this.l2Id = l2Id;
        this.productId = productId;
        this.priceGroup = priceGroup;
        this.flags = flags;
        this.communicationCode = communicationCode;
        this.color = color;
        this.size = size;
        this.pld = pld;
        this.sales = z10;
        this.display = z11;
        this.stock = stock;
    }

    public static /* synthetic */ ProductL2 copy$default(ProductL2 productL2, String str, String str2, String str3, ProductFlags productFlags, String str4, ProductColorSpa productColorSpa, ProductSizeSpa productSizeSpa, ProductPldSpa productPldSpa, boolean z10, boolean z11, Stock stock, int i10, Object obj) {
        String str5;
        String str6;
        String str7;
        ProductFlags productFlags2;
        String str8;
        ProductColorSpa productColorSpa2;
        ProductSizeSpa productSizeSpa2;
        ProductPldSpa productPldSpa2;
        boolean z12;
        boolean z13;
        Stock stock2;
        if ((i10 & 1) != 0) {
            str5 = productL2.l2Id;
        } else {
            str5 = str;
        }
        if ((i10 & 2) != 0) {
            str6 = productL2.productId;
        } else {
            str6 = str2;
        }
        if ((i10 & 4) != 0) {
            str7 = productL2.priceGroup;
        } else {
            str7 = str3;
        }
        if ((i10 & 8) != 0) {
            productFlags2 = productL2.flags;
        } else {
            productFlags2 = productFlags;
        }
        if ((i10 & 16) != 0) {
            str8 = productL2.communicationCode;
        } else {
            str8 = str4;
        }
        if ((i10 & 32) != 0) {
            productColorSpa2 = productL2.color;
        } else {
            productColorSpa2 = productColorSpa;
        }
        if ((i10 & 64) != 0) {
            productSizeSpa2 = productL2.size;
        } else {
            productSizeSpa2 = productSizeSpa;
        }
        if ((i10 & 128) != 0) {
            productPldSpa2 = productL2.pld;
        } else {
            productPldSpa2 = productPldSpa;
        }
        if ((i10 & 256) != 0) {
            z12 = productL2.sales;
        } else {
            z12 = z10;
        }
        if ((i10 & 512) != 0) {
            z13 = productL2.display;
        } else {
            z13 = z11;
        }
        if ((i10 & 1024) != 0) {
            stock2 = productL2.stock;
        } else {
            stock2 = stock;
        }
        return productL2.copy(str5, str6, str7, productFlags2, str8, productColorSpa2, productSizeSpa2, productPldSpa2, z12, z13, stock2);
    }

    @NotNull
    public final String component1() {
        return this.l2Id;
    }

    public final boolean component10() {
        return this.display;
    }

    @NotNull
    public final Stock component11() {
        return this.stock;
    }

    @NotNull
    public final String component2() {
        return this.productId;
    }

    @NotNull
    public final String component3() {
        return this.priceGroup;
    }

    @NotNull
    public final ProductFlags component4() {
        return this.flags;
    }

    @NotNull
    public final String component5() {
        return this.communicationCode;
    }

    @NotNull
    public final ProductColorSpa component6() {
        return this.color;
    }

    @NotNull
    public final ProductSizeSpa component7() {
        return this.size;
    }

    @NotNull
    public final ProductPldSpa component8() {
        return this.pld;
    }

    public final boolean component9() {
        return this.sales;
    }

    @NotNull
    public final ProductL2 copy(@NotNull String l2Id, @NotNull String productId, @NotNull String priceGroup, @NotNull ProductFlags flags, @NotNull String communicationCode, @NotNull ProductColorSpa color, @NotNull ProductSizeSpa size, @NotNull ProductPldSpa pld, boolean z10, boolean z11, @NotNull Stock stock) {
        Intrinsics.checkNotNullParameter(l2Id, "l2Id");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(priceGroup, "priceGroup");
        Intrinsics.checkNotNullParameter(flags, "flags");
        Intrinsics.checkNotNullParameter(communicationCode, "communicationCode");
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(pld, "pld");
        Intrinsics.checkNotNullParameter(stock, "stock");
        return new ProductL2(l2Id, productId, priceGroup, flags, communicationCode, color, size, pld, z10, z11, stock);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductL2)) {
            return false;
        }
        ProductL2 productL2 = (ProductL2) obj;
        if (Intrinsics.a(this.l2Id, productL2.l2Id) && Intrinsics.a(this.productId, productL2.productId) && Intrinsics.a(this.priceGroup, productL2.priceGroup) && Intrinsics.a(this.flags, productL2.flags) && Intrinsics.a(this.communicationCode, productL2.communicationCode) && Intrinsics.a(this.color, productL2.color) && Intrinsics.a(this.size, productL2.size) && Intrinsics.a(this.pld, productL2.pld) && this.sales == productL2.sales && this.display == productL2.display && Intrinsics.a(this.stock, productL2.stock)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final ProductColorSpa getColor() {
        return this.color;
    }

    @NotNull
    public final String getCommunicationCode() {
        return this.communicationCode;
    }

    public final boolean getDisplay() {
        return this.display;
    }

    @NotNull
    public final ProductFlags getFlags() {
        return this.flags;
    }

    @NotNull
    public final String getL2Id() {
        return this.l2Id;
    }

    @NotNull
    public final ProductPldSpa getPld() {
        return this.pld;
    }

    @NotNull
    public final String getPriceGroup() {
        return this.priceGroup;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    public final boolean getSales() {
        return this.sales;
    }

    @NotNull
    public final ProductSizeSpa getSize() {
        return this.size;
    }

    @NotNull
    public final Stock getStock() {
        return this.stock;
    }

    public int hashCode() {
        return this.stock.hashCode() + f.d(this.display, f.d(this.sales, (this.pld.hashCode() + ((this.size.hashCode() + ((this.color.hashCode() + a.d(this.communicationCode, (this.flags.hashCode() + a.d(this.priceGroup, a.d(this.productId, this.l2Id.hashCode() * 31, 31), 31)) * 31, 31)) * 31)) * 31)) * 31, 31), 31);
    }

    @NotNull
    public String toString() {
        return "ProductL2(l2Id=" + this.l2Id + ", productId=" + this.productId + ", priceGroup=" + this.priceGroup + ", flags=" + this.flags + ", communicationCode=" + this.communicationCode + ", color=" + this.color + ", size=" + this.size + ", pld=" + this.pld + ", sales=" + this.sales + ", display=" + this.display + ", stock=" + this.stock + ')';
    }
}
