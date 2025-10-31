package wj;

import an.a0;
import an.o1;
import gk.o;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.b0;

/* compiled from: BarcodeReaderViewModel.kt */
/* loaded from: classes2.dex */
public final class y extends rj.a {

    @NotNull
    public final tr.a<List<a>> A;

    @NotNull
    public final tr.b<Pair<Integer, a>> B;

    @NotNull
    public final tr.b<o1> C;

    @NotNull
    public final tr.b<d9.h> D;

    @NotNull
    public final tr.b<o1> E;

    @NotNull
    public final tr.b<o1> F;

    @NotNull
    public final tr.b<xl.b> G;

    @NotNull
    public final tr.b<Pair<String, String>> H;

    @NotNull
    public final tr.b<o1> I;

    @NotNull
    public final tr.b<o.a> J;

    @NotNull
    public final tr.b<Pair<String, String>> K;

    @NotNull
    public final tr.b<Pair<String, String>> L;

    @NotNull
    public final tr.b<o1> M;

    @NotNull
    public final tr.b<String> N;

    @NotNull
    public final tr.b<a> O;

    @NotNull
    public final h1.n P;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final mk.c f34350p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final f f34351q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final nm.b f34352r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final tl.c f34353s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final hj.a f34354t;

    @NotNull
    public final hj.d u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final hj.b f34355v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final hj.j f34356w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final a0 f34357x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final wq.o f34358y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public final wq.o f34359z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(@NotNull mk.c favoriteListUseCase, @NotNull f barcodeReaderUseCase, @NotNull nm.b storeDetailUseCase, @NotNull tl.c storeModeUseCase, @NotNull hj.a analyticsManager, @NotNull hj.d certonaDataCollectionManager, @NotNull hj.b appsFlyerManager, @NotNull hj.j firebaseAnalyticsManager, @NotNull a0 featureFlagsConfiguration, @NotNull wq.o observeOnScheduler, @NotNull wq.o subscribeOnScheduler) {
        super(barcodeReaderUseCase);
        Intrinsics.checkNotNullParameter(favoriteListUseCase, "favoriteListUseCase");
        Intrinsics.checkNotNullParameter(barcodeReaderUseCase, "barcodeReaderUseCase");
        Intrinsics.checkNotNullParameter(storeDetailUseCase, "storeDetailUseCase");
        Intrinsics.checkNotNullParameter(storeModeUseCase, "storeModeUseCase");
        Intrinsics.checkNotNullParameter(analyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(certonaDataCollectionManager, "certonaDataCollectionManager");
        Intrinsics.checkNotNullParameter(appsFlyerManager, "appsFlyerManager");
        Intrinsics.checkNotNullParameter(firebaseAnalyticsManager, "firebaseAnalyticsManager");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        this.f34350p = favoriteListUseCase;
        this.f34351q = barcodeReaderUseCase;
        this.f34352r = storeDetailUseCase;
        this.f34353s = storeModeUseCase;
        this.f34354t = analyticsManager;
        this.u = certonaDataCollectionManager;
        this.f34355v = appsFlyerManager;
        this.f34356w = firebaseAnalyticsManager;
        this.f34357x = featureFlagsConfiguration;
        this.f34358y = observeOnScheduler;
        this.f34359z = subscribeOnScheduler;
        tr.a<List<a>> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.A = D;
        this.B = androidx.activity.b.l("create(...)");
        this.C = androidx.activity.b.l("create(...)");
        this.D = androidx.activity.b.l("create(...)");
        this.E = androidx.activity.b.l("create(...)");
        this.F = androidx.activity.b.l("create(...)");
        this.G = androidx.activity.b.l("create(...)");
        this.H = androidx.activity.b.l("create(...)");
        this.I = androidx.activity.b.l("create(...)");
        this.J = androidx.activity.b.l("create(...)");
        this.K = androidx.activity.b.l("create(...)");
        this.L = androidx.activity.b.l("create(...)");
        this.M = androidx.activity.b.l("create(...)");
        this.N = androidx.activity.b.l("create(...)");
        this.O = androidx.activity.b.l("create(...)");
        this.P = new h1.n(true);
    }

    public static final void x(y yVar, String str) {
        hj.j.t(yVar.f34356w, "scan_product", "scan_by_camera", str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
    }

    public static final a y(y yVar, xj.a aVar, List list) {
        boolean z10;
        yVar.getClass();
        x xVar = new x(yVar);
        String str = aVar.f35749a;
        String str2 = aVar.f35750b;
        String str3 = aVar.f35751c;
        String str4 = aVar.f35752d;
        String str5 = aVar.h;
        if (str5 == null) {
            str5 = "";
        }
        String str6 = aVar.f35756i;
        if (str6 == null) {
            str6 = "";
        }
        String str7 = aVar.f35757j;
        if (str7 == null) {
            str7 = "";
        }
        List list2 = list;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (((Boolean) xVar.invoke(aVar, (nk.c) it.next())).booleanValue()) {
                    z10 = true;
                    break;
                }
            }
        }
        z10 = false;
        boolean z11 = z10;
        List list3 = aVar.f35758k;
        if (list3 == null) {
            list3 = b0.f39229a;
        }
        List list4 = list3;
        List list5 = aVar.f35759l;
        if (list5 == null) {
            list5 = b0.f39229a;
        }
        List list6 = list5;
        List list7 = aVar.f35760m;
        if (list7 == null) {
            list7 = b0.f39229a;
        }
        return new a(str, str2, str3, str4, str5, str6, str7, z11, list4, list6, list7, aVar.f35761n, aVar.f35762o);
    }

    @Override // rj.a, androidx.lifecycle.p0
    public final void r() {
        this.f34350p.dispose();
        super.r();
    }
}
