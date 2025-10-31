package tl;

import an.i1;
import android.os.Bundle;
import ar.a;
import com.fastretailing.data.personalcheckout.DuplicateItemException;
import com.fastretailing.data.personalcheckout.OverMaxSizeException;
import com.fastretailing.data.preferences.entity.StoreMode;
import gk.o;
import hj.j;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import l7.h0;
import org.jetbrains.annotations.NotNull;
import xl.q0;

/* compiled from: StoreModeUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class d extends gk.a implements c {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final q8.w f31725g;

    @NotNull
    public final r8.a<xl.y, cm.a, tm.a, em.j, em.e, em.f, q0, am.f, xj.a, ul.b, xl.t, xl.r, xl.f> h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final hj.j f31726i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final p8.b f31727j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final s8.a<zm.a> f31728k;

    /* renamed from: l, reason: collision with root package name */
    public StoreMode f31729l;

    /* compiled from: StoreModeUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class a<T> implements yq.e {
        public a() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            StoreMode it = (StoreMode) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            d.this.f31729l = it;
        }
    }

    /* compiled from: StoreModeUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class b<T> implements yq.e {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f31732b;

        /* compiled from: StoreModeUseCaseImpl.kt */
        /* loaded from: classes2.dex */
        public /* synthetic */ class a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f31733a;

            static {
                int[] iArr = new int[o.a.values().length];
                try {
                    iArr[o.a.SCAN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[o.a.DUPLICATE_SCAN.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[o.a.OVER_MAX_SCAN.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f31733a = iArr;
            }
        }

        public b(String str) {
            this.f31732b = str;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            o.a b9;
            o.c cVar;
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            o.a aVar = o.a.DEFAULT;
            d dVar = d.this;
            dVar.getClass();
            if (it instanceof DuplicateItemException) {
                b9 = o.a.DUPLICATE_SCAN;
            } else if (it instanceof OverMaxSizeException) {
                b9 = o.a.OVER_MAX_SCAN;
            } else {
                b9 = gk.p.b(it, aVar);
            }
            o.a aVar2 = b9;
            int i10 = a.f31733a[aVar2.ordinal()];
            if (i10 != 1 && i10 != 2 && i10 != 3) {
                cVar = o.c.RETRY;
            } else {
                cVar = o.c.UNDEFINED;
            }
            dVar.C5(new gk.o(it, null, aVar2, new g(dVar, this.f31732b), cVar, 2));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@NotNull wq.o subscribeOnScheduler, @NotNull wq.o observeOnScheduler, @NotNull i1 networkStateObserver, @NotNull q8.w commonPreferencesDataManager, @NotNull r8.a<xl.y, cm.a, tm.a, em.j, em.e, em.f, q0, am.f, xj.a, ul.b, xl.t, xl.r, xl.f> productDataManager, @NotNull hj.j firebaseAnalyticsManager, @NotNull p8.b personalCheckoutDataManager, @NotNull s8.a<zm.a> remoteConfigDataManager) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(commonPreferencesDataManager, "commonPreferencesDataManager");
        Intrinsics.checkNotNullParameter(productDataManager, "productDataManager");
        Intrinsics.checkNotNullParameter(firebaseAnalyticsManager, "firebaseAnalyticsManager");
        Intrinsics.checkNotNullParameter(personalCheckoutDataManager, "personalCheckoutDataManager");
        Intrinsics.checkNotNullParameter(remoteConfigDataManager, "remoteConfigDataManager");
        this.f31725g = commonPreferencesDataManager;
        this.h = productDataManager;
        this.f31726i = firebaseAnalyticsManager;
        this.f31727j = personalCheckoutDataManager;
        this.f31728k = remoteConfigDataManager;
        ir.k m02 = commonPreferencesDataManager.m0();
        a aVar = new a();
        m02.getClass();
        xq.b i10 = new ir.f(m02, aVar).i();
        Intrinsics.checkNotNullExpressionValue(i10, "subscribe(...)");
        or.a.a(i10, this.f14805f);
    }

    @Override // tl.c
    @NotNull
    public final ir.n A1() {
        ir.n x10 = this.f31728k.x();
        zm.a aVar = new zm.a(null, null, null, null, 0, null, -1);
        x10.getClass();
        ir.n nVar = new ir.n(new ir.r(x10, null, aVar), h.f31738a);
        Intrinsics.checkNotNullExpressionValue(nVar, "map(...)");
        return nVar;
    }

    @Override // tl.c
    @NotNull
    public final wq.j<List<ul.b>> E1() {
        r8.a<xl.y, cm.a, tm.a, em.j, em.e, em.f, q0, am.f, xj.a, ul.b, xl.t, xl.r, xl.f> aVar = this.h;
        xq.b m4 = aVar.c().m();
        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
        or.a.a(m4, this.f14805f);
        return aVar.r();
    }

    public final void I5(List<j.a> itemList, double d5, j.b updateType) {
        String str;
        String str2;
        StoreMode storeMode = this.f31729l;
        if (storeMode != null) {
            String storeId = storeMode.getStoreId();
            hj.j jVar = this.f31726i;
            jVar.getClass();
            Intrinsics.checkNotNullParameter(itemList, "itemList");
            Intrinsics.checkNotNullParameter(storeId, "storeId");
            Intrinsics.checkNotNullParameter(updateType, "updateType");
            List<j.a> list = itemList;
            ArrayList arrayList = new ArrayList(zr.q.i(list));
            for (j.a aVar : list) {
                arrayList.add(r0.d.a(new Pair("item_id", aVar.f15953a), new Pair("item_name", aVar.f15954b), new Pair("price", Double.valueOf(aVar.f15955c)), new Pair("quantity", Integer.valueOf(aVar.f15956d))));
            }
            int i10 = j.c.f15961e[updateType.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        str = "removed_all_items_from_pco_scanned_list";
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    str = "removed_items_from_pco_scanned_list";
                }
            } else {
                str = "scan_epc";
            }
            Bundle a10 = r0.d.a(new Pair("currency", jVar.f15951c.D()), new Pair("value", Double.valueOf(d5)), new Pair("items", arrayList), new Pair("ua_event_category", "personal_check_out"), new Pair("ua_event_action", str), new Pair("store_id", storeId));
            if (updateType == j.b.ADD) {
                str2 = "add_to_cart";
            } else {
                str2 = "remove_from_cart";
            }
            jVar.d(a10, str2);
            return;
        }
        Intrinsics.k("storeMode");
        throw null;
    }

    @Override // tl.c
    @NotNull
    public final ir.i N1() {
        ir.k zipWith = this.f31725g.m0();
        hr.p other = this.h.r().l();
        Intrinsics.checkNotNullExpressionValue(other, "firstOrError(...)");
        Intrinsics.checkNotNullParameter(zipWith, "$this$zipWith");
        Intrinsics.checkNotNullParameter(other, "other");
        aj.t tVar = aj.t.u;
        zipWith.getClass();
        wq.p m4 = wq.p.m(zipWith, other, tVar);
        Intrinsics.checkNotNullExpressionValue(m4, "zipWith(other, BiFunction { t, u -> Pair(t, u) })");
        ir.i iVar = new ir.i(new ir.n(m4, e.f31734a), new f(this));
        Intrinsics.checkNotNullExpressionValue(iVar, "flatMapCompletable(...)");
        return iVar;
    }

    @Override // tl.c
    @NotNull
    public final hr.l N2() {
        wq.j<ul.b> l10 = this.h.l();
        i iVar = new i(this);
        a.i iVar2 = ar.a.f6229d;
        a.h hVar = ar.a.f6228c;
        l10.getClass();
        hr.l lVar = new hr.l(l10, iVar, iVar2, hVar);
        Intrinsics.checkNotNullExpressionValue(lVar, "doOnNext(...)");
        return lVar;
    }

    @Override // tl.c
    public final void P2(@NotNull tl.a item) {
        Intrinsics.checkNotNullParameter(item, "item");
        String str = item.f31716b;
        if (str == null) {
            str = "";
        }
        xq.b m4 = this.h.K(str).f(new l7.c(5, item, this)).m();
        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
        or.a.a(m4, this.f14805f);
    }

    @Override // tl.c
    @NotNull
    public final StoreMode W4(@NotNull String storeId, @NotNull String storeName) {
        Intrinsics.checkNotNullParameter(storeId, "storeId");
        Intrinsics.checkNotNullParameter(storeName, "storeName");
        long currentTimeMillis = System.currentTimeMillis();
        gk.a.G5(this, this.f31725g.G0(currentTimeMillis, storeId, storeName), null, 3);
        StoreMode storeMode = new StoreMode(storeId, storeName, currentTimeMillis);
        this.f31729l = storeMode;
        return storeMode;
    }

    @Override // tl.c
    public final void a1(@NotNull List<tl.a> updatedList, boolean z10) {
        Intrinsics.checkNotNullParameter(updatedList, "updatedList");
        xq.b m4 = this.h.C().f(new h0(1, updatedList, this, z10)).m();
        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
        or.a.a(m4, this.f14805f);
    }

    @Override // tl.c
    public final void e3(@NotNull String epc) {
        Intrinsics.checkNotNullParameter(epc, "epc");
        xq.b m4 = this.h.m(epc, true).k(this.f14801b).o(this.f14800a).g(new b(epc)).l().m();
        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
        or.a.a(m4, this.f14805f);
    }

    @Override // tl.c
    @NotNull
    public final wq.p<StoreMode> m0() {
        StoreMode storeMode = this.f31729l;
        if (storeMode != null) {
            if (storeMode.getStartTime() == 0) {
                return this.f31725g.m0();
            }
            StoreMode storeMode2 = this.f31729l;
            if (storeMode2 != null) {
                return wq.p.f(storeMode2);
            }
            Intrinsics.k("storeMode");
            throw null;
        }
        Intrinsics.k("storeMode");
        throw null;
    }

    @Override // tl.c
    public final void n3() {
        dr.q f10 = this.f31725g.G0(0L, "", "").f(new o7.b(this, 11));
        Intrinsics.checkNotNullExpressionValue(f10, "doOnComplete(...)");
        gk.a.G5(this, f10, null, 3);
    }
}
