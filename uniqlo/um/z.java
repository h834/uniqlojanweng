package um;

import an.a0;
import an.o1;
import ar.a;
import com.uniqlo.ja.catalogue.screen.storelist.StoreListUseCaseImpl;
import gk.b0;
import gk.o;
import hr.j0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.o0;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreSelectionViewModel.kt */
/* loaded from: classes2.dex */
public final class z extends rj.a {

    @NotNull
    public final tr.b<d9.h> A;

    @NotNull
    public final tr.a<List<qm.g>> B;

    @NotNull
    public final tr.a<List<qm.g>> C;

    @NotNull
    public final tr.a<o1> D;

    @NotNull
    public final tr.a<o1> E;

    @NotNull
    public final h1.n F;

    @NotNull
    public final h1.o<String> G;

    @NotNull
    public final h1.n H;

    @NotNull
    public final h1.n I;

    @NotNull
    public final h1.n J;
    public boolean K;

    @NotNull
    public final tr.b<Pair<Integer, qm.g>> L;

    @NotNull
    public final h1.n M;

    @NotNull
    public String N;
    public String O;
    public List<String> P;
    public Pair<Double, Double> Q;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final um.a f32753p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final com.uniqlo.ja.catalogue.screen.storelist.a f32754q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final a0 f32755r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final hj.j f32756s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final wq.o f32757t;

    @NotNull
    public final wq.o u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f32758v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f32759w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f32760x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f32761y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public final h1.n f32762z;

    /* compiled from: StoreSelectionViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class a<T, R> implements yq.j {

        /* renamed from: a, reason: collision with root package name */
        public static final a<T, R> f32763a = new a<>();

        @Override // yq.j
        public final Object apply(Object obj) {
            Throwable throwable = (Throwable) obj;
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            return new hr.r(new a.l(new StoreListUseCaseImpl.StoreFetchException(throwable, o.a.LOCATION)));
        }
    }

    /* compiled from: StoreSelectionViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<Pair<? extends Double, ? extends Double>, Unit> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f32765b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z10) {
            super(1);
            this.f32765b = z10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends Double, ? extends Double> pair) {
            String str;
            String str2;
            String str3;
            String str4;
            Pair<? extends Double, ? extends Double> latLon = pair;
            Intrinsics.checkNotNullParameter(latLon, "latLon");
            z zVar = z.this;
            String str5 = null;
            if (zVar.K) {
                String str6 = zVar.O;
                if (str6 != null) {
                    um.a aVar = zVar.f32753p;
                    if (o0.f(zVar.N)) {
                        str3 = zVar.N;
                    } else {
                        str3 = null;
                    }
                    Double d5 = (Double) latLon.f21784a;
                    if (d5 != null) {
                        str4 = d5.toString();
                    } else {
                        str4 = null;
                    }
                    Double d10 = (Double) latLon.f21785b;
                    if (d10 != null) {
                        str5 = d10.toString();
                    }
                    aVar.f1(str6, null, str3, str4, str5, null, null, null, "1,2", Boolean.valueOf(zVar.J.f15069b), null, this.f32765b);
                }
            } else {
                um.a aVar2 = zVar.f32753p;
                Double d11 = (Double) latLon.f21784a;
                if (d11 != null) {
                    str = d11.toString();
                } else {
                    str = null;
                }
                Double d12 = (Double) latLon.f21785b;
                if (d12 != null) {
                    str2 = d12.toString();
                } else {
                    str2 = null;
                }
                if (o0.f(zVar.N)) {
                    str5 = zVar.N;
                }
                aVar2.R4(null, null, str, str2, str5, null, this.f32765b);
            }
            return Unit.f21786a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(@NotNull um.a storeSelectionUseCase, @NotNull com.uniqlo.ja.catalogue.screen.storelist.a storeListUseCase, @NotNull a0 featureFlagsConfiguration, @NotNull hj.j firebaseAnalyticsManager, @NotNull wq.o observeOnScheduler, @NotNull wq.o subscribeOnScheduler) {
        super(storeSelectionUseCase);
        Intrinsics.checkNotNullParameter(storeSelectionUseCase, "storeSelectionUseCase");
        Intrinsics.checkNotNullParameter(storeListUseCase, "storeListUseCase");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        Intrinsics.checkNotNullParameter(firebaseAnalyticsManager, "firebaseAnalyticsManager");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        this.f32753p = storeSelectionUseCase;
        this.f32754q = storeListUseCase;
        this.f32755r = featureFlagsConfiguration;
        this.f32756s = firebaseAnalyticsManager;
        this.f32757t = observeOnScheduler;
        this.u = subscribeOnScheduler;
        this.f32758v = androidx.activity.b.l("create(...)");
        this.f32759w = androidx.activity.b.l("create(...)");
        this.f32760x = androidx.activity.b.l("create(...)");
        this.f32761y = androidx.activity.b.l("create(...)");
        this.f32762z = new h1.n(false);
        this.A = androidx.activity.b.l("create(...)");
        tr.a<List<qm.g>> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.B = D;
        tr.a<List<qm.g>> D2 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D2, "create(...)");
        this.C = D2;
        tr.a<o1> D3 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D3, "create(...)");
        this.D = D3;
        tr.a<o1> D4 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D4, "create(...)");
        this.E = D4;
        this.F = new h1.n(false);
        this.G = new h1.o<>("");
        this.H = new h1.n(false);
        this.I = new h1.n(false);
        this.J = new h1.n(false);
        this.L = androidx.activity.b.l("create(...)");
        this.M = new h1.n(false);
        this.N = "";
    }

    public final void A(boolean z10) {
        hr.o oVar = new hr.o(new j0(this.f32754q.g5().x(this.u), a.f32763a));
        Intrinsics.checkNotNullExpressionValue(oVar, "firstElement(...)");
        or.a.a(or.c.i(oVar, new b(z10)), this.f29715i);
    }

    @Override // rj.a, androidx.lifecycle.p0
    public final void r() {
        this.f29715i.d();
        super.r();
    }

    @NotNull
    public final qm.g x() {
        um.a aVar = this.f32753p;
        return new qm.g(aVar.P().f36721b, null, null, null, null, null, null, null, false, null, aVar.P().f36720a, null);
    }

    public final void y(@NotNull qm.g item) {
        List<qm.g> F;
        Intrinsics.checkNotNullParameter(item, "item");
        List<qm.g> F2 = this.B.F();
        if (F2 != null) {
            int indexOf = F2.indexOf(item);
            if (indexOf == -1 && (F = this.C.F()) != null) {
                indexOf = F.indexOf(item);
            }
            this.L.c(new Pair<>(Integer.valueOf(indexOf), item));
        }
    }

    @NotNull
    public final List<qm.g> z(List<qm.h> list) {
        gk.m mVar;
        gk.x xVar;
        boolean z10;
        Boolean bool;
        z zVar = this;
        ArrayList arrayList = new ArrayList(zr.q.i(list));
        for (qm.h hVar : list) {
            String str = hVar.f28596s;
            b0 b0Var = hVar.f28580b;
            List<gk.q> list2 = hVar.f28581c;
            String str2 = hVar.f28584f;
            String str3 = hVar.f28587j;
            if (zVar.f32755r.E()) {
                mVar = gk.m.KM;
            } else {
                mVar = gk.m.MILE;
            }
            Integer valueOf = Integer.valueOf(mVar.getFormat());
            boolean z11 = zVar.K;
            gk.x xVar2 = hVar.f28589l;
            if (z11) {
                xVar = xVar2;
            } else {
                xVar = null;
            }
            Boolean bool2 = hVar.f28590m;
            if (zVar.H.f15069b && zVar.Q != null && o0.f(hVar.f28587j)) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z12 = z10;
            if (xVar2 != null) {
                bool = Boolean.valueOf(xVar2.isAvailable());
            } else {
                bool = null;
            }
            arrayList.add(new qm.g(str, b0Var, list2, str2, str3, valueOf, xVar, bool2, z12, bool, hVar.f28595r, hVar.f28594q));
            zVar = this;
        }
        return arrayList;
    }
}
