package pk;

import an.i1;
import an.o1;
import c8.i;
import gk.o;
import hr.a0;
import hr.f0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q8.w;
import xl.q0;
import xl.r;
import xl.t;
import xl.y;
import xl.y0;
import zr.b0;
import zr.q;
import zr.z;

/* compiled from: FavoriteSelectionUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class e extends gk.a implements d {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final r8.a<y, cm.a, tm.a, em.j, em.e, em.f, q0, am.f, xj.a, ul.b, t, r, xl.f> f27553g;

    @NotNull
    public final c8.i<nk.e, nk.a> h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final w f27554i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f27555j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f27556k;

    /* compiled from: FavoriteSelectionUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function0<Unit> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            e.this.r5();
            return Unit.f21786a;
        }
    }

    /* compiled from: FavoriteSelectionUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class b<T, R> implements yq.j {

        /* renamed from: a, reason: collision with root package name */
        public static final b<T, R> f27558a = new b<>();

        @Override // yq.j
        public final Object apply(Object obj) {
            nk.e it = (nk.e) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            return it.a();
        }
    }

    /* compiled from: FavoriteSelectionUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class c<T1, T2, T3, R> implements yq.f {
        public c() {
        }

        @Override // yq.f
        public final Object y(Object obj, Object obj2, Object obj3) {
            Object obj4;
            boolean z10;
            boolean z11;
            boolean z12;
            boolean z13;
            y product = (y) obj;
            List favorites = (List) obj2;
            nk.a favoriteL2Ids = (nk.a) obj3;
            Intrinsics.checkNotNullParameter(product, "product");
            Intrinsics.checkNotNullParameter(favorites, "favorites");
            Intrinsics.checkNotNullParameter(favoriteL2Ids, "favoriteL2Ids");
            List<y0> list = product.f36184m;
            ArrayList arrayList = null;
            if (list != null) {
                List<y0> list2 = list;
                ArrayList arrayList2 = new ArrayList(q.i(list2));
                for (y0 y0Var : list2) {
                    String str = y0Var.f36202c;
                    e.this.getClass();
                    Iterator it = favorites.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj4 = it.next();
                            nk.c cVar = (nk.c) obj4;
                            if (Intrinsics.a(str, cVar.f24489e) && !cVar.B) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (z13) {
                                break;
                            }
                        } else {
                            obj4 = null;
                            break;
                        }
                    }
                    nk.c cVar2 = (nk.c) obj4;
                    if (cVar2 != null) {
                        z10 = cVar2.f24508z;
                    } else {
                        z10 = false;
                    }
                    if (!z10) {
                        List<String> list3 = favoriteL2Ids.f24460a;
                        if (list3 != null) {
                            z12 = z.p(list3, str);
                        } else {
                            z12 = false;
                        }
                        if (!z12) {
                            z11 = false;
                            arrayList2.add(y0.a(y0Var, 0, z11, false, null, null, 8380415));
                        }
                    }
                    z11 = true;
                    arrayList2.add(y0.a(y0Var, 0, z11, false, null, null, 8380415));
                }
                arrayList = arrayList2;
            }
            return y.a(product, arrayList, null, null, false, -4097, 8191);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(@NotNull wq.o subscribeOnScheduler, @NotNull wq.o observeOnScheduler, @NotNull i1 networkStateObserver, @NotNull r8.a<y, cm.a, tm.a, em.j, em.e, em.f, q0, am.f, xj.a, ul.b, t, r, xl.f> productDataManager, @NotNull c8.i<nk.e, nk.a> favoritesDataManager, @NotNull w commonPreferencesDataManager) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(productDataManager, "productDataManager");
        Intrinsics.checkNotNullParameter(favoritesDataManager, "favoritesDataManager");
        Intrinsics.checkNotNullParameter(commonPreferencesDataManager, "commonPreferencesDataManager");
        this.f27553g = productDataManager;
        this.h = favoritesDataManager;
        this.f27554i = commonPreferencesDataManager;
        this.f27555j = androidx.activity.b.l("create(...)");
        this.f27556k = androidx.activity.b.l("create(...)");
    }

    @Override // pk.d
    @NotNull
    public final a0 I1() {
        tr.b<o1> bVar = this.f27555j;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // pk.d
    public final void J1(@NotNull String productId, @NotNull String priceGroupSequence) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(priceGroupSequence, "priceGroupSequence");
        dr.q f10 = this.f27553g.I(productId, priceGroupSequence, this.f27554i.e(), true).f(new l7.q(this, 9));
        Intrinsics.checkNotNullExpressionValue(f10, "doOnComplete(...)");
        gk.a.G5(this, f10, null, 3);
    }

    @Override // pk.d
    @NotNull
    public final wq.j<y> W0() {
        a0 q10 = this.f27553g.q();
        c8.i<nk.e, nk.a> iVar = this.h;
        wq.j<y> B = wq.j.B(q10, new f0(iVar.f0().t(new nk.e(0, 0, b0.f39229a)).j(), b.f27558a), iVar.e0(), new c());
        Intrinsics.checkNotNullExpressionValue(B, "zip(...)");
        return B;
    }

    @Override // pk.d
    @NotNull
    public final a0 r3() {
        tr.b<o1> bVar = this.f27556k;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // pk.d
    public final void r5() {
        dr.q f10 = i.a.a(this.h, 20, 0, true, this.f27554i.e(), 8).f(new l7.b(this, 12));
        Intrinsics.checkNotNullExpressionValue(f10, "doOnComplete(...)");
        F5(f10, o.c.RETRY, new a());
    }
}
