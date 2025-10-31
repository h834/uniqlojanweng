package wl;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreInfoBannerUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class l2 extends gk.a implements k2 {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final q8.w f34734g;

    @NotNull
    public final s8.a<zm.a> h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final tr.a<xl.l1> f34735i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final tr.a<xl.c> f34736j;

    /* compiled from: StoreInfoBannerUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class a<T> implements yq.e {
        public a() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            zm.a it = (zm.a) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            tr.a<xl.l1> aVar = l2.this.f34735i;
            xl.a aVar2 = (xl.a) new jh.h().d(xl.a.class, it.B);
            Intrinsics.c(aVar2);
            aVar.c(new xl.l1(aVar2, it.C, it.D, it.E, it.F));
        }
    }

    /* compiled from: StoreInfoBannerUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class b<T> implements yq.e {
        public b() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            boolean z10;
            String it = (String) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            l2 l2Var = l2.this;
            if (z10) {
                l2Var.f34736j.c(new xl.c(new ArrayList()));
            } else {
                l2Var.f34736j.c((xl.c) new jh.h().d(xl.c.class, it));
            }
        }
    }

    /* compiled from: StoreInfoBannerUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class c<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f34739a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ l2 f34740b;

        public c(String str, l2 l2Var) {
            this.f34739a = str;
            this.f34740b = l2Var;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            boolean z10;
            String it = (String) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            l2 l2Var = this.f34740b;
            String str = this.f34739a;
            if (z10) {
                String j10 = new jh.h().j(new xl.c(zr.p.c(str)));
                Intrinsics.checkNotNullExpressionValue(j10, "toJson(...)");
                gk.a.G5(l2Var, l2Var.f34734g.I(j10), null, 3);
                return;
            }
            xl.c cVar = (xl.c) new jh.h().d(xl.c.class, it);
            int size = cVar.f35837a.size();
            ArrayList<String> arrayList = cVar.f35837a;
            if (size >= 10) {
                arrayList.remove(0);
            }
            arrayList.add(str);
            String j11 = new jh.h().j(cVar);
            Intrinsics.checkNotNullExpressionValue(j11, "toJson(...)");
            gk.a.G5(l2Var, l2Var.f34734g.I(j11), null, 3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(@NotNull q8.w commonPreferencesDataManager, @NotNull s8.a remoteConfigDataManager, @NotNull an.i1 networkStateObserver, @NotNull wq.o subscribeOnScheduler, @NotNull wq.o observeOnScheduler) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(commonPreferencesDataManager, "commonPreferencesDataManager");
        Intrinsics.checkNotNullParameter(remoteConfigDataManager, "remoteConfigDataManager");
        this.f34734g = commonPreferencesDataManager;
        this.h = remoteConfigDataManager;
        tr.a<xl.l1> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f34735i = D;
        tr.a<xl.c> D2 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D2, "create(...)");
        this.f34736j = D2;
    }

    @Override // wl.k2
    @NotNull
    public final hr.a0 Q2() {
        tr.a<xl.c> aVar = this.f34736j;
        return a2.p.g(aVar, aVar, "hide(...)");
    }

    @Override // wl.k2
    public final void X0(@NotNull String campaignName) {
        Intrinsics.checkNotNullParameter(campaignName, "campaignName");
        ir.k o02 = this.f34734g.o0();
        c cVar = new c(campaignName, this);
        o02.getClass();
        dr.j jVar = new dr.j(new ir.f(o02, cVar));
        Intrinsics.checkNotNullExpressionValue(jVar, "ignoreElement(...)");
        gk.a.G5(this, jVar, null, 3);
    }

    @Override // wl.k2
    public final void b2() {
        ir.k o02 = this.f34734g.o0();
        b bVar = new b();
        o02.getClass();
        dr.j jVar = new dr.j(new ir.f(o02, bVar));
        Intrinsics.checkNotNullExpressionValue(jVar, "ignoreElement(...)");
        gk.a.G5(this, jVar, null, 3);
    }

    @Override // wl.k2
    public final void f3() {
        ir.n x10 = this.h.x();
        zm.a aVar = new zm.a(null, null, null, null, 0, null, -1);
        x10.getClass();
        dr.j jVar = new dr.j(new ir.f(new ir.r(x10, null, aVar), new a()));
        Intrinsics.checkNotNullExpressionValue(jVar, "ignoreElement(...)");
        gk.a.G5(this, jVar, null, 3);
    }

    @Override // wl.k2
    @NotNull
    public final hr.a0 w1() {
        tr.a<xl.l1> aVar = this.f34735i;
        return a2.p.g(aVar, aVar, "hide(...)");
    }
}
