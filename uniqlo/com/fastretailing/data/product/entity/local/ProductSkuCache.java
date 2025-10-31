package com.fastretailing.data.product.entity.local;

import com.fastretailing.data.inventory.entity.InventoryStockStatus;
import com.fastretailing.data.product.entity.LimitedPurchase;
import com.fastretailing.data.product.entity.ProductColor;
import com.fastretailing.data.product.entity.ProductFlag;
import com.fastretailing.data.product.entity.ProductPld;
import com.fastretailing.data.product.entity.ProductSalesPrice;
import com.fastretailing.data.product.entity.ProductSize;
import io.objectbox.BoxStore;
import io.objectbox.annotation.Entity;
import io.objectbox.relation.ToOne;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductSkuCache.kt */
@Metadata
@Entity
/* loaded from: classes.dex */
public final class ProductSkuCache {
    transient BoxStore __boxStore;
    private String alterationGroupId;
    private String arrivalDescription;
    private Boolean backInStockAvailable;
    private final ProductColor color;
    private final boolean displayAvailable;
    private Long earliestArrivalDate;
    private final List<ProductFlag> flags;

    /* renamed from: id, reason: collision with root package name */
    private long f8069id;
    private boolean isFavorite;
    private Boolean isPreOrder;
    private boolean isRepresentative;
    private Boolean isSynced;
    private final String l2Id;
    private final LimitedPurchase limitedPurchase;
    private InventoryStockStatus onlineStockStatus;
    private final ProductPld pld;
    private ProductSalesPrice prices;
    public ToOne<ProductCache> product;
    private Integer quantity;
    private final boolean salesAvailable;
    private final Boolean searchInOtherStoresAvailable;
    private final ProductSize size;
    private final String skuCode;
    private Integer sortIndex;
    private Integer unsyncedCount;

    public ProductSkuCache() {
        this(0L, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, null, false, null, null, null, null, null, null, 33554431, null);
    }

    public final void A(String str) {
        this.alterationGroupId = str;
    }

    public final void B(String str) {
        this.arrivalDescription = str;
    }

    public final void C(Boolean bool) {
        this.backInStockAvailable = bool;
    }

    public final void D(Long l10) {
        this.earliestArrivalDate = l10;
    }

    public final void E(boolean z10) {
        this.isFavorite = z10;
    }

    public final void F(long j10) {
        this.f8069id = j10;
    }

    public final void G(InventoryStockStatus inventoryStockStatus) {
        this.onlineStockStatus = inventoryStockStatus;
    }

    public final void H(Boolean bool) {
        this.isPreOrder = bool;
    }

    public final void I() {
        this.prices = null;
    }

    public final void J(Integer num) {
        this.quantity = num;
    }

    public final void K(boolean z10) {
        this.isRepresentative = z10;
    }

    public final void L(Integer num) {
        this.sortIndex = num;
    }

    public final void M(Boolean bool) {
        this.isSynced = bool;
    }

    public final void N(Integer num) {
        this.unsyncedCount = num;
    }

    public final String a() {
        return this.alterationGroupId;
    }

    public final String b() {
        return this.arrivalDescription;
    }

    public final Boolean c() {
        return this.backInStockAvailable;
    }

    public final ProductColor d() {
        return this.color;
    }

    public final boolean e() {
        return this.displayAvailable;
    }

    public final Long f() {
        return this.earliestArrivalDate;
    }

    public final List<ProductFlag> g() {
        return this.flags;
    }

    public final long h() {
        return this.f8069id;
    }

    public final int hashCode() {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int hashCode = Long.hashCode(this.f8069id) * 31;
        String str = this.l2Id;
        int i22 = 0;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        int i23 = (hashCode + i10) * 31;
        String str2 = this.alterationGroupId;
        if (str2 != null) {
            i11 = str2.hashCode();
        } else {
            i11 = 0;
        }
        int i24 = (i23 + i11) * 31;
        String str3 = this.skuCode;
        if (str3 != null) {
            i12 = str3.hashCode();
        } else {
            i12 = 0;
        }
        int i25 = (i24 + i12) * 31;
        ProductSalesPrice productSalesPrice = this.prices;
        if (productSalesPrice != null) {
            i13 = productSalesPrice.hashCode();
        } else {
            i13 = 0;
        }
        int i26 = (i25 + i13) * 31;
        ProductColor productColor = this.color;
        if (productColor != null) {
            i14 = productColor.hashCode();
        } else {
            i14 = 0;
        }
        int i27 = (i26 + i14) * 31;
        ProductSize productSize = this.size;
        if (productSize != null) {
            i15 = productSize.hashCode();
        } else {
            i15 = 0;
        }
        int i28 = (i27 + i15) * 31;
        ProductPld productPld = this.pld;
        if (productPld != null) {
            i16 = productPld.hashCode();
        } else {
            i16 = 0;
        }
        int i29 = (i28 + i16) * 31;
        List<ProductFlag> list = this.flags;
        if (list != null) {
            i17 = list.hashCode();
        } else {
            i17 = 0;
        }
        int d5 = a0.f.d(this.isFavorite, a0.f.d(this.displayAvailable, a0.f.d(this.salesAvailable, (i29 + i17) * 31, 31), 31), 31);
        Boolean bool = this.isSynced;
        if (bool != null) {
            i18 = bool.hashCode();
        } else {
            i18 = 0;
        }
        int i30 = (d5 + i18) * 31;
        Integer num = this.unsyncedCount;
        if (num != null) {
            i19 = num.intValue();
        } else {
            i19 = 0;
        }
        int i31 = (i30 + i19) * 31;
        Integer num2 = this.sortIndex;
        if (num2 != null) {
            i20 = num2.intValue();
        } else {
            i20 = 0;
        }
        int i32 = (i31 + i20) * 31;
        LimitedPurchase limitedPurchase = this.limitedPurchase;
        if (limitedPurchase != null) {
            i21 = limitedPurchase.hashCode();
        } else {
            i21 = 0;
        }
        int i33 = (i32 + i21) * 31;
        ToOne<ProductCache> toOne = this.product;
        if (toOne != null) {
            i22 = toOne.hashCode();
        }
        return i33 + i22;
    }

    public final String i() {
        return this.l2Id;
    }

    public final LimitedPurchase j() {
        return this.limitedPurchase;
    }

    public final InventoryStockStatus k() {
        return this.onlineStockStatus;
    }

    public final ProductPld l() {
        return this.pld;
    }

    public final ProductSalesPrice m() {
        return this.prices;
    }

    public final Integer n() {
        return this.quantity;
    }

    public final boolean o() {
        return this.salesAvailable;
    }

    public final Boolean p() {
        return this.searchInOtherStoresAvailable;
    }

    public final ProductSize q() {
        return this.size;
    }

    public final String r() {
        return this.skuCode;
    }

    public final Integer s() {
        return this.sortIndex;
    }

    public final Integer t() {
        return this.unsyncedCount;
    }

    @NotNull
    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("ProductSkuCache(l2Id=");
        sb2.append(this.l2Id);
        sb2.append(", isFavorite=");
        sb2.append(this.isFavorite);
        sb2.append(", isSynced=");
        sb2.append(this.isSynced);
        sb2.append(", unsyncedCount=");
        sb2.append(this.unsyncedCount);
        sb2.append(", sortIndex=");
        sb2.append(this.sortIndex);
        sb2.append(", color=");
        ProductColor productColor = this.color;
        String str2 = null;
        if (productColor != null) {
            str = productColor.getCode();
        } else {
            str = null;
        }
        sb2.append(str);
        sb2.append(", size=");
        ProductSize productSize = this.size;
        if (productSize != null) {
            str2 = productSize.getCode();
        }
        return androidx.activity.b.h(sb2, str2, ')');
    }

    public final boolean u() {
        return this.isFavorite;
    }

    public final Boolean v() {
        return this.isPreOrder;
    }

    public final boolean w() {
        return this.isRepresentative;
    }

    public final Boolean x() {
        return this.isSynced;
    }

    public final void y() {
        int i10;
        Integer num = this.unsyncedCount;
        if (num != null) {
            i10 = num.intValue();
        } else {
            i10 = 0;
        }
        if (i10 > -1) {
            this.unsyncedCount = Integer.valueOf(i10 - 1);
        }
    }

    public final void z() {
        int i10;
        Integer num = this.unsyncedCount;
        if (num != null) {
            i10 = num.intValue();
        } else {
            i10 = 0;
        }
        if (i10 < 1) {
            this.unsyncedCount = Integer.valueOf(i10 + 1);
        }
    }

    public ProductSkuCache(long j10, String str, String str2, String str3, Boolean bool, Boolean bool2, ProductSalesPrice productSalesPrice, ProductColor productColor, ProductSize productSize, ProductPld productPld, List<ProductFlag> list, boolean z10, boolean z11, boolean z12, Boolean bool3, Integer num, Integer num2, LimitedPurchase limitedPurchase, boolean z13, InventoryStockStatus inventoryStockStatus, String str4, Long l10, Integer num3, Boolean bool4, ToOne<ProductCache> toOne) {
        this.f8069id = j10;
        this.l2Id = str;
        this.alterationGroupId = str2;
        this.skuCode = str3;
        this.backInStockAvailable = bool;
        this.searchInOtherStoresAvailable = bool2;
        this.prices = productSalesPrice;
        this.color = productColor;
        this.size = productSize;
        this.pld = productPld;
        this.flags = list;
        this.salesAvailable = z10;
        this.displayAvailable = z11;
        this.isFavorite = z12;
        this.isSynced = bool3;
        this.unsyncedCount = num;
        this.sortIndex = num2;
        this.limitedPurchase = limitedPurchase;
        this.isRepresentative = z13;
        this.onlineStockStatus = inventoryStockStatus;
        this.arrivalDescription = str4;
        this.earliestArrivalDate = l10;
        this.quantity = num3;
        this.isPreOrder = bool4;
        this.product = toOne;
        this.product = new ToOne<>(this, l.f8132r);
    }

    public /* synthetic */ ProductSkuCache(long j10, String str, String str2, String str3, Boolean bool, Boolean bool2, ProductSalesPrice productSalesPrice, ProductColor productColor, ProductSize productSize, ProductPld productPld, List list, boolean z10, boolean z11, boolean z12, Boolean bool3, Integer num, Integer num2, LimitedPurchase limitedPurchase, boolean z13, InventoryStockStatus inventoryStockStatus, String str4, Long l10, Integer num3, Boolean bool4, ToOne toOne, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0L : j10, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : bool, (i10 & 32) != 0 ? null : bool2, (i10 & 64) != 0 ? null : productSalesPrice, (i10 & 128) != 0 ? null : productColor, (i10 & 256) != 0 ? null : productSize, (i10 & 512) != 0 ? null : productPld, (i10 & 1024) != 0 ? null : list, (i10 & 2048) != 0 ? false : z10, (i10 & 4096) != 0 ? false : z11, (i10 & 8192) != 0 ? false : z12, (i10 & 16384) != 0 ? Boolean.TRUE : bool3, (i10 & 32768) != 0 ? null : num, (i10 & 65536) != 0 ? null : num2, (i10 & 131072) != 0 ? null : limitedPurchase, (i10 & 262144) != 0 ? false : z13, (i10 & 524288) != 0 ? null : inventoryStockStatus, (i10 & 1048576) != 0 ? null : str4, (i10 & 2097152) != 0 ? null : l10, (i10 & 4194304) != 0 ? 0 : num3, (i10 & 8388608) != 0 ? Boolean.FALSE : bool4, (i10 & 16777216) != 0 ? null : toOne);
    }
}
