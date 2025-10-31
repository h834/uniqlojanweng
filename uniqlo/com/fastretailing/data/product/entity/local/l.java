package com.fastretailing.data.product.entity.local;

import com.fastretailing.data.inventory.entity.InventoryStockStatus;
import com.fastretailing.data.product.entity.LimitedPurchase;
import com.fastretailing.data.product.entity.ProductColor;
import com.fastretailing.data.product.entity.ProductPld;
import com.fastretailing.data.product.entity.ProductSalesPrice;
import com.fastretailing.data.product.entity.ProductSize;
import com.fastretailing.data.product.entity.local.ProductSkuCacheCursor;
import io.objectbox.relation.ToOne;
import java.util.List;

/* compiled from: ProductSkuCache_.java */
/* loaded from: classes.dex */
public final class l implements io.objectbox.c<ProductSkuCache> {

    /* renamed from: a, reason: collision with root package name */
    public static final ProductSkuCacheCursor.a f8123a = new ProductSkuCacheCursor.a();

    /* renamed from: b, reason: collision with root package name */
    public static final b f8124b = new b();

    /* renamed from: c, reason: collision with root package name */
    public static final l f8125c;

    /* renamed from: d, reason: collision with root package name */
    public static final io.objectbox.f<ProductSkuCache> f8126d;

    /* renamed from: e, reason: collision with root package name */
    public static final io.objectbox.f<ProductSkuCache> f8127e;

    /* renamed from: f, reason: collision with root package name */
    public static final io.objectbox.f<ProductSkuCache> f8128f;

    /* renamed from: i, reason: collision with root package name */
    public static final io.objectbox.f<ProductSkuCache> f8129i;

    /* renamed from: p, reason: collision with root package name */
    public static final io.objectbox.f<ProductSkuCache> f8130p;

    /* renamed from: q, reason: collision with root package name */
    public static final io.objectbox.f<ProductSkuCache>[] f8131q;

    /* renamed from: r, reason: collision with root package name */
    public static final yp.b<ProductSkuCache, ProductCache> f8132r;

    /* compiled from: ProductSkuCache_.java */
    /* loaded from: classes.dex */
    public class a implements vp.g<ProductSkuCache, ProductCache> {
        @Override // vp.g
        public final ToOne<ProductCache> B(ProductSkuCache productSkuCache) {
            return productSkuCache.product;
        }
    }

    /* compiled from: ProductSkuCache_.java */
    /* loaded from: classes.dex */
    public static final class b implements vp.b<ProductSkuCache> {
        @Override // vp.b
        public final long getId(ProductSkuCache productSkuCache) {
            return productSkuCache.h();
        }
    }

    static {
        l lVar = new l();
        f8125c = lVar;
        io.objectbox.f<ProductSkuCache> fVar = new io.objectbox.f<>(lVar, 1, "id", "id");
        io.objectbox.f<ProductSkuCache> fVar2 = new io.objectbox.f<>(lVar, 1, 2, "l2Id");
        f8126d = fVar2;
        io.objectbox.f<ProductSkuCache> fVar3 = new io.objectbox.f<>(lVar, 2, 25, "alterationGroupId");
        io.objectbox.f<ProductSkuCache> fVar4 = new io.objectbox.f<>(lVar, 3, 4, "skuCode");
        io.objectbox.f<ProductSkuCache> fVar5 = new io.objectbox.f<>(lVar, 4, 20, "backInStockAvailable");
        io.objectbox.f<ProductSkuCache> fVar6 = new io.objectbox.f<>(lVar, 5, 24, "searchInOtherStoresAvailable");
        io.objectbox.f<ProductSkuCache> fVar7 = new io.objectbox.f<>(lVar, 6, 5, "prices", false, "prices", ProductSalesPriceConverter.class, ProductSalesPrice.class);
        io.objectbox.f<ProductSkuCache> fVar8 = new io.objectbox.f<>(lVar, 7, 8, "color", false, "color", ProductColorConverter.class, ProductColor.class);
        io.objectbox.f<ProductSkuCache> fVar9 = new io.objectbox.f<>(lVar, 8, 9, "size", false, "size", ProductSizeConverter.class, ProductSize.class);
        io.objectbox.f<ProductSkuCache> fVar10 = new io.objectbox.f<>(lVar, 9, 10, "pld", false, "pld", ProductPldConverter.class, ProductPld.class);
        io.objectbox.f<ProductSkuCache> fVar11 = new io.objectbox.f<>(lVar, 10, 11, "flags", false, "flags", ProductFragListConverter.class, List.class);
        io.objectbox.f<ProductSkuCache> fVar12 = new io.objectbox.f<>(lVar, 11, 12, "salesAvailable");
        io.objectbox.f<ProductSkuCache> fVar13 = new io.objectbox.f<>(lVar, 12, 13, "displayAvailable");
        io.objectbox.f<ProductSkuCache> fVar14 = new io.objectbox.f<>(lVar, 13, 14, "isFavorite");
        f8127e = fVar14;
        io.objectbox.f<ProductSkuCache> fVar15 = new io.objectbox.f<>(lVar, 14, 15, "isSynced");
        f8128f = fVar15;
        io.objectbox.f<ProductSkuCache> fVar16 = new io.objectbox.f<>(lVar, 15, 16, "unsyncedCount");
        f8129i = fVar16;
        io.objectbox.f<ProductSkuCache> fVar17 = new io.objectbox.f<>(lVar, 16, 17, "sortIndex");
        io.objectbox.f<ProductSkuCache> fVar18 = new io.objectbox.f<>(lVar, 17, 22, "limitedPurchase", false, "limitedPurchase", LimitedPurchaseConverter.class, LimitedPurchase.class);
        io.objectbox.f<ProductSkuCache> fVar19 = new io.objectbox.f<>(lVar, 18, 21, "isRepresentative");
        io.objectbox.f<ProductSkuCache> fVar20 = new io.objectbox.f<>(lVar, 19, 23, "onlineStockStatus", false, "onlineStockStatus", InventoryStockStatus.Converter.class, InventoryStockStatus.class);
        io.objectbox.f<ProductSkuCache> fVar21 = new io.objectbox.f<>(lVar, 20, 28, "arrivalDescription");
        io.objectbox.f<ProductSkuCache> fVar22 = new io.objectbox.f<>(lVar, 21, 29, "earliestArrivalDate");
        io.objectbox.f<ProductSkuCache> fVar23 = new io.objectbox.f<>(lVar, 22, 30, "quantity");
        io.objectbox.f<ProductSkuCache> fVar24 = new io.objectbox.f<>(lVar, 23, 31, "isPreOrder");
        io.objectbox.f<ProductSkuCache> fVar25 = new io.objectbox.f<>(lVar, 24, 19);
        f8130p = fVar25;
        f8131q = new io.objectbox.f[]{fVar, fVar2, fVar3, fVar4, fVar5, fVar6, fVar7, fVar8, fVar9, fVar10, fVar11, fVar12, fVar13, fVar14, fVar15, fVar16, fVar17, fVar18, fVar19, fVar20, fVar21, fVar22, fVar23, fVar24, fVar25};
        f8132r = new yp.b<>(lVar, h.f8102c, fVar25, new a());
    }

    @Override // io.objectbox.c
    public final io.objectbox.f<ProductSkuCache>[] getAllProperties() {
        return f8131q;
    }

    @Override // io.objectbox.c
    public final vp.a<ProductSkuCache> getCursorFactory() {
        return f8123a;
    }

    @Override // io.objectbox.c
    public final String getDbName() {
        return "ProductSkuCache";
    }

    @Override // io.objectbox.c
    public final Class<ProductSkuCache> getEntityClass() {
        return ProductSkuCache.class;
    }

    @Override // io.objectbox.c
    public final int getEntityId() {
        return 12;
    }

    @Override // io.objectbox.c
    public final String getEntityName() {
        return "ProductSkuCache";
    }

    @Override // io.objectbox.c
    public final vp.b<ProductSkuCache> getIdGetter() {
        return f8124b;
    }
}
