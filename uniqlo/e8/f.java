package e8;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.inventory.entity.EcInventory;
import com.fastretailing.data.inventory.entity.InventoryStockStatus;
import com.fastretailing.data.inventory.entity.StoreInventoryV2;
import com.fastretailing.data.product.entity.ProductStock;
import com.fastretailing.data.search.entity.StockStatus;
import e8.o;
import hr.a0;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r8.g0;
import r8.y0;
import w7.s;
import w7.x;
import w7.y;
import wq.p;
import zr.k0;

/* compiled from: InventoryDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class f<INVENTORY, STORE_INVENTORY> implements e8.a<INVENTORY, STORE_INVENTORY> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final o f12595a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final y0 f12596b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final g0 f12597c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final x<STORE_INVENTORY, StoreInventoryV2> f12598d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final x<STORE_INVENTORY, SPAResponseT<Map<String, ProductStock>>> f12599e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final x<INVENTORY, SPAResponseT<Map<String, ProductStock>>> f12600f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final y<INVENTORY> f12601g;

    @NotNull
    public final tr.b<Pair<String, STORE_INVENTORY>> h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final tr.b<STORE_INVENTORY> f12602i;

    /* compiled from: InventoryDataManagerV2Impl.kt */
    /* loaded from: classes.dex */
    public static final class a<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f<INVENTORY, STORE_INVENTORY> f12603a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f12604b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f12605c;

        public a(f<INVENTORY, STORE_INVENTORY> fVar, String str, String str2) {
            this.f12603a = fVar;
            this.f12604b = str;
            this.f12605c = str2;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            InventoryStockStatus inventoryStockStatus;
            SPAResponseT<Map<String, ProductStock>> inventories = (SPAResponseT) obj;
            Intrinsics.checkNotNullParameter(inventories, "inventories");
            f<INVENTORY, STORE_INVENTORY> fVar = this.f12603a;
            fVar.f12601g.b(fVar.f12600f.a(inventories), this.f12604b + '-' + this.f12605c);
            Map<String, ProductStock> result = inventories.getResult();
            if (result != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(k0.a(result.size()));
                Iterator<T> it = result.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object key = entry.getKey();
                    StockStatus stockStatus = ((ProductStock) entry.getValue()).getStockStatus();
                    String transitStatus = ((ProductStock) entry.getValue()).getTransitStatus();
                    if (stockStatus == StockStatus.IN_STOCK && Intrinsics.a(transitStatus, "NO_TRANSIT")) {
                        inventoryStockStatus = InventoryStockStatus.IN_STOCK;
                    } else if (stockStatus == StockStatus.OUT_OF_STOCK && Intrinsics.a(transitStatus, "NO_TRANSIT")) {
                        inventoryStockStatus = InventoryStockStatus.OUT_OF_STOCK;
                    } else if (stockStatus == StockStatus.LOW_STOCK && Intrinsics.a(transitStatus, "NO_TRANSIT")) {
                        inventoryStockStatus = InventoryStockStatus.LOW_STOCK;
                    } else if (Intrinsics.a(transitStatus, "MAY_TRANSIT")) {
                        inventoryStockStatus = InventoryStockStatus.BACK_ORDER_MAY_TRANSIT;
                    } else if (Intrinsics.a(transitStatus, "WILL_TRANSIT")) {
                        inventoryStockStatus = InventoryStockStatus.BACK_ORDER_WILL_TRANSIT;
                    } else {
                        inventoryStockStatus = InventoryStockStatus.OUT_OF_STOCK;
                    }
                    linkedHashMap.put(key, new EcInventory(((ProductStock) entry.getValue()).getQuantity(), inventoryStockStatus, transitStatus, ((ProductStock) entry.getValue()).getPreOrderEffectiveTime(), ((ProductStock) entry.getValue()).getPreOrderEffectiveTime(), ((ProductStock) entry.getValue()).getBackInStock()));
                }
                fVar.f12597c.d(linkedHashMap);
            }
        }
    }

    /* compiled from: InventoryDataManagerV2Impl.kt */
    /* loaded from: classes.dex */
    public static final class b<T, R> implements yq.j {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f<INVENTORY, STORE_INVENTORY> f12606a;

        public b(f<INVENTORY, STORE_INVENTORY> fVar) {
            this.f12606a = fVar;
        }

        @Override // yq.j
        public final Object apply(Object obj) {
            SPAResponseT productStockResponse = (SPAResponseT) obj;
            Intrinsics.checkNotNullParameter(productStockResponse, "productStockResponse");
            f<INVENTORY, STORE_INVENTORY> fVar = this.f12606a;
            fVar.getClass();
            return ag.x.d(new ir.f(new ir.n(new ir.n(p.f(productStockResponse), h.f12610a), new i(fVar)), new j(fVar)), "ignoreElement(...)");
        }
    }

    public f(@NotNull o remote, @NotNull y0 productRemote, @NotNull g0 productLocal, @NotNull x<STORE_INVENTORY, StoreInventoryV2> storeInventoryMapperV2, @NotNull x<STORE_INVENTORY, SPAResponseT<Map<String, ProductStock>>> productStoreInventoryMapperV2, @NotNull x<INVENTORY, SPAResponseT<Map<String, ProductStock>>> inventoryMapper) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(productRemote, "productRemote");
        Intrinsics.checkNotNullParameter(productLocal, "productLocal");
        Intrinsics.checkNotNullParameter(storeInventoryMapperV2, "storeInventoryMapperV2");
        Intrinsics.checkNotNullParameter(productStoreInventoryMapperV2, "productStoreInventoryMapperV2");
        Intrinsics.checkNotNullParameter(inventoryMapper, "inventoryMapper");
        this.f12595a = remote;
        this.f12596b = productRemote;
        this.f12597c = productLocal;
        this.f12598d = storeInventoryMapperV2;
        this.f12599e = productStoreInventoryMapperV2;
        this.f12600f = inventoryMapper;
        this.f12601g = new y<>(0);
        this.h = androidx.activity.b.l("create(...)");
        this.f12602i = androidx.activity.b.l("create(...)");
    }

    @Override // e8.a
    @NotNull
    public final a0 a() {
        tr.b<Pair<String, STORE_INVENTORY>> bVar = this.h;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // e8.a
    @NotNull
    public final wq.b b(String str, @NotNull String productId, String str2, boolean z10) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        if (str2 != null) {
            return new dr.j(new ir.f(this.f12596b.c(productId, str2, null), new a(this, productId, str2)));
        }
        return wq.b.i(new IllegalArgumentException("priceGroupSequenceList is null"));
    }

    @Override // e8.a
    @NotNull
    public final wq.b c(@NotNull String skuId, String str, @NotNull String productId, @NotNull String priceGroup, @NotNull String storeIds, @NotNull List skuFilters, boolean z10) {
        Intrinsics.checkNotNullParameter(skuId, "skuId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(priceGroup, "priceGroup");
        Intrinsics.checkNotNullParameter(skuFilters, "skuFilters");
        Intrinsics.checkNotNullParameter(storeIds, "storeIds");
        o oVar = this.f12595a;
        oVar.getClass();
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(priceGroup, "priceGroup");
        Intrinsics.checkNotNullParameter(storeIds, "storeIds");
        o.a aVar = oVar.f12620a;
        w7.b bVar = oVar.f12621b;
        ir.i iVar = new ir.i(s.f(aVar.a(bVar.B0(), bVar.getLocale(), productId, priceGroup, storeIds, true), oVar.f12622c), new g(this, skuId, skuFilters, storeIds));
        Intrinsics.checkNotNullExpressionValue(iVar, "flatMapCompletable(...)");
        return iVar;
    }

    @Override // e8.a
    @NotNull
    public final wq.b d(@NotNull String productId, @NotNull String priceGroupSequence, String str) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(priceGroupSequence, "priceGroupSequence");
        ir.i iVar = new ir.i(this.f12596b.c(productId, priceGroupSequence, str), new b(this));
        Intrinsics.checkNotNullExpressionValue(iVar, "flatMapCompletable(...)");
        return iVar;
    }

    @Override // e8.a
    @NotNull
    public final a0 e(@NotNull String productId, String str) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        a0 a0Var = new a0(this.f12601g.a(productId + '-' + str));
        Intrinsics.checkNotNullExpressionValue(a0Var, "hide(...)");
        return a0Var;
    }
}
