package z8;

import a2.p;
import com.fastretailing.data.storebasket.entity.BasketProductCount;
import com.fastretailing.data.storebasket.entity.L2StoreBasket;
import com.fastretailing.data.storebasket.entity.L2StoreBasketItem;
import com.fastretailing.data.storebasket.entity.L2StoreBaskets;
import dr.r;
import hr.a0;
import ir.s;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.x;
import z8.l;

/* compiled from: StoreBasketDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class k<T, BasketProductCountT, L2StoreBasketResultT, L2StoreBasketListResultT> implements b<T, BasketProductCountT, L2StoreBasketResultT, L2StoreBasketListResultT> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final l f38166a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final a f38167b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final a8.f f38168c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final x<BasketProductCountT, BasketProductCount> f38169d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final x<L2StoreBasketResultT, L2StoreBasket> f38170e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final x<L2StoreBasketListResultT, L2StoreBaskets> f38171f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final tr.a<L2StoreBasketResultT> f38172g;

    @NotNull
    public final tr.b<L2StoreBasketListResultT> h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final tr.b<BasketProductCountT> f38173i;

    public k(@NotNull l remote, @NotNull a storeBasketCount, @NotNull a8.f devicesDataManager, @NotNull x<BasketProductCountT, BasketProductCount> basketProductCountMapper, @NotNull x<L2StoreBasketResultT, L2StoreBasket> l2StoreBasketResultMapper, @NotNull x<L2StoreBasketListResultT, L2StoreBaskets> l2StoreBasketsMapper) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(storeBasketCount, "storeBasketCount");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        Intrinsics.checkNotNullParameter(basketProductCountMapper, "basketProductCountMapper");
        Intrinsics.checkNotNullParameter(l2StoreBasketResultMapper, "l2StoreBasketResultMapper");
        Intrinsics.checkNotNullParameter(l2StoreBasketsMapper, "l2StoreBasketsMapper");
        this.f38166a = remote;
        this.f38167b = storeBasketCount;
        this.f38168c = devicesDataManager;
        this.f38169d = basketProductCountMapper;
        this.f38170e = l2StoreBasketResultMapper;
        this.f38171f = l2StoreBasketsMapper;
        Intrinsics.checkNotNullExpressionValue(tr.a.D(), "create(...)");
        tr.a<L2StoreBasketResultT> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f38172g = D;
        this.h = androidx.activity.b.l("create(...)");
        this.f38173i = androidx.activity.b.l("create(...)");
    }

    @Override // z8.b
    @NotNull
    public final s a(String str) {
        a aVar = this.f38167b;
        w7.b bVar = aVar.f38143b;
        ir.h hVar = new ir.h(w7.s.f(aVar.f38142a.a(bVar.a(), bVar.B0(), str), aVar.f38144c), new i(this));
        Intrinsics.checkNotNullExpressionValue(hVar, "flatMap(...)");
        return w7.s.b(hVar, this.f38168c, false, new j(this, str));
    }

    @Override // z8.b
    @NotNull
    public final a0 a0() {
        tr.a<L2StoreBasketResultT> aVar = this.f38172g;
        return p.g(aVar, aVar, "hide(...)");
    }

    @Override // z8.b
    @NotNull
    public final r b(@NotNull String l2Id, @NotNull String priceGroup, @NotNull String communicationCode, String str, String str2, String str3, String str4, @NotNull String storeId, @NotNull String basketId, int i10, boolean z10, boolean z11, String str5) {
        wq.p<st.d<L2StoreBasket>> a10;
        Intrinsics.checkNotNullParameter(l2Id, "l2Id");
        Intrinsics.checkNotNullParameter(priceGroup, "priceGroup");
        Intrinsics.checkNotNullParameter(communicationCode, "communicationCode");
        Intrinsics.checkNotNullParameter(storeId, "g1ImsStoreId6");
        Intrinsics.checkNotNullParameter(basketId, "basketId");
        l lVar = this.f38166a;
        lVar.getClass();
        Intrinsics.checkNotNullParameter(l2Id, "l2Id");
        Intrinsics.checkNotNullParameter(priceGroup, "priceGroup");
        Intrinsics.checkNotNullParameter(communicationCode, "communicationCode");
        Intrinsics.checkNotNullParameter(storeId, "storeId");
        Intrinsics.checkNotNullParameter(basketId, "basketId");
        L2StoreBasketItem l2StoreBasketItem = new L2StoreBasketItem(l2Id, priceGroup, communicationCode, i10, str, str2, str3, str4, storeId, basketId);
        l.a aVar = lVar.f38174a;
        w7.b bVar = lVar.f38175b;
        if (z11) {
            a10 = aVar.b(str5, bVar.getLocale(), bVar.B0(), l2StoreBasketItem);
        } else {
            a10 = aVar.a(str5, bVar.getLocale(), bVar.B0(), l2StoreBasketItem);
        }
        return w7.s.a(ag.x.d(new ir.f(w7.s.d(a10, lVar.f38176c), new c(this)), "ignoreElement(...)"), this.f38168c, z10, new d(this, l2Id, priceGroup, communicationCode, str, str2, str3, str4, storeId, basketId, i10, z10, z11, str5));
    }

    @Override // z8.b
    @NotNull
    public final a0 c() {
        tr.b<L2StoreBasketListResultT> bVar = this.h;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // z8.b
    @NotNull
    public final a0 d() {
        tr.b<BasketProductCountT> bVar = this.f38173i;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // z8.b
    @NotNull
    public final r s0() {
        l lVar = this.f38166a;
        w7.b bVar = lVar.f38175b;
        return w7.s.a(ag.x.d(new ir.f(w7.s.f(lVar.f38174a.c(bVar.getLocale(), bVar.B0()), lVar.f38176c), new e(this)), "ignoreElement(...)"), this.f38168c, false, new f(this));
    }

    @Override // z8.b
    @NotNull
    public final r y0() {
        a aVar = this.f38167b;
        w7.b bVar = aVar.f38143b;
        return w7.s.a(ag.x.d(new ir.f(w7.s.f(aVar.f38142a.a(bVar.a(), bVar.B0(), null), aVar.f38144c), new g(this)), "ignoreElement(...)"), this.f38168c, false, new h(this));
    }
}
