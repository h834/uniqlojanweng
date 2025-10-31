package e8;

import a2.p;
import com.fastretailing.data.inventory.entity.Inventory;
import com.fastretailing.data.inventory.entity.StoreInventory;
import e8.n;
import hr.a0;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.s;
import w7.x;
import w7.y;

/* compiled from: InventoryDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class b<INVENTORY, STORE_INVENTORY> implements e8.a<INVENTORY, STORE_INVENTORY> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final n f12569a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final x<INVENTORY, Inventory> f12570b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final x<STORE_INVENTORY, StoreInventory> f12571c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final a8.f f12572d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final y<INVENTORY> f12573e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final y<Pair<String, STORE_INVENTORY>> f12574f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final tr.a<Pair<String, STORE_INVENTORY>> f12575g;

    @NotNull
    public final tr.a<Boolean> h;

    /* compiled from: InventoryDataManagerV1Impl.kt */
    /* loaded from: classes.dex */
    public static final class a<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b<INVENTORY, STORE_INVENTORY> f12576a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f12577b;

        public a(b<INVENTORY, STORE_INVENTORY> bVar, String str) {
            this.f12576a = bVar;
            this.f12577b = str;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Inventory inventories = (Inventory) obj;
            Intrinsics.checkNotNullParameter(inventories, "inventories");
            b<INVENTORY, STORE_INVENTORY> bVar = this.f12576a;
            bVar.f12573e.b(bVar.f12570b.a(inventories), this.f12577b);
            bVar.h.c(Boolean.TRUE);
        }
    }

    /* compiled from: InventoryDataManagerV1Impl.kt */
    /* renamed from: e8.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0176b extends ms.j implements Function0<wq.b> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b<INVENTORY, STORE_INVENTORY> f12578a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f12579b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f12580c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f12581d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean f12582e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0176b(b<INVENTORY, STORE_INVENTORY> bVar, String str, String str2, String str3, boolean z10) {
            super(0);
            this.f12578a = bVar;
            this.f12579b = str;
            this.f12580c = str2;
            this.f12581d = str3;
            this.f12582e = z10;
        }

        @Override // kotlin.jvm.functions.Function0
        public final wq.b invoke() {
            return this.f12578a.b(this.f12579b, this.f12580c, this.f12581d, this.f12582e);
        }
    }

    public b(@NotNull n remote, @NotNull x<INVENTORY, Inventory> inventoryMapper, @NotNull x<STORE_INVENTORY, StoreInventory> storeInventoryMapper, @NotNull a8.f devicesDataManager) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(inventoryMapper, "inventoryMapper");
        Intrinsics.checkNotNullParameter(storeInventoryMapper, "storeInventoryMapper");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        this.f12569a = remote;
        this.f12570b = inventoryMapper;
        this.f12571c = storeInventoryMapper;
        this.f12572d = devicesDataManager;
        this.f12573e = new y<>(0);
        this.f12574f = new y<>(0);
        tr.a<Pair<String, STORE_INVENTORY>> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f12575g = D;
        tr.a<Boolean> D2 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D2, "create(...)");
        this.h = D2;
    }

    @Override // e8.a
    @NotNull
    public final a0 a() {
        tr.a<Pair<String, STORE_INVENTORY>> aVar = this.f12575g;
        return p.g(aVar, aVar, "hide(...)");
    }

    @Override // e8.a
    @NotNull
    public final wq.b b(String str, @NotNull String productId, String str2, boolean z10) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        n nVar = this.f12569a;
        n.a aVar = nVar.f12617a;
        w7.b bVar = nVar.f12618b;
        return s.a(ag.x.d(new ir.f(s.d(aVar.a(bVar.a(), bVar.B0(), productId, bVar.getLocale(), null), nVar.f12619c), new a(this, productId)), "ignoreElement(...)"), this.f12572d, z10, new C0176b(this, str, productId, str2, z10));
    }

    @Override // e8.a
    @NotNull
    public final wq.b c(@NotNull String skuId, String str, @NotNull String productId, @NotNull String priceGroup, @NotNull String storeIds, @NotNull List skuFilters, boolean z10) {
        tr.a aVar;
        Intrinsics.checkNotNullParameter(skuId, "skuId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(priceGroup, "priceGroup");
        Intrinsics.checkNotNullParameter(skuFilters, "skuFilters");
        Intrinsics.checkNotNullParameter(storeIds, "storeIds");
        String str2 = skuId + '-' + storeIds;
        tr.d a10 = this.f12574f.a(str2);
        Pair<String, STORE_INVENTORY> pair = null;
        if (a10 instanceof tr.a) {
            aVar = (tr.a) a10;
        } else {
            aVar = null;
        }
        if (aVar != null) {
            pair = (Pair) aVar.F();
        }
        if (pair == null) {
            n nVar = this.f12569a;
            nVar.getClass();
            Intrinsics.checkNotNullParameter(skuId, "skuId");
            Intrinsics.checkNotNullParameter(storeIds, "storeIds");
            w7.b bVar = nVar.f12618b;
            return s.a(ag.x.d(new ir.f(new ir.n(s.d(nVar.f12617a.b(bVar.a(), bVar.B0(), skuId, storeIds), nVar.f12619c), new c(this, skuId)), new d(this, str2)), "ignoreElement(...)"), this.f12572d, z10, new e(this, skuId, str, productId, priceGroup, skuFilters, storeIds, z10));
        }
        this.f12575g.c(pair);
        dr.f fVar = dr.f.f12276a;
        Intrinsics.c(fVar);
        return fVar;
    }

    @Override // e8.a
    @NotNull
    public final wq.b d(@NotNull String productId, @NotNull String priceGroupSequence, String str) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(priceGroupSequence, "priceGroupSequence");
        dr.f fVar = dr.f.f12276a;
        Intrinsics.checkNotNullExpressionValue(fVar, "complete(...)");
        return fVar;
    }

    @Override // e8.a
    @NotNull
    public final a0 e(@NotNull String productId, String str) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        a0 a0Var = new a0(this.f12573e.a(productId));
        Intrinsics.checkNotNullExpressionValue(a0Var, "hide(...)");
        return a0Var;
    }
}
