package mk;

import an.o1;
import com.fastretailing.data.collection.entity.RegistrationItem;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.b0;

/* compiled from: FavoriteProductListViewModel.kt */
/* loaded from: classes2.dex */
public final class v extends rj.a {
    public boolean A;

    @NotNull
    public final LinkedHashSet B;

    @NotNull
    public final tr.b<o1> C;

    @NotNull
    public final ArrayList<nk.b> D;

    @NotNull
    public final tr.b<Pair<Integer, nk.b>> E;

    @NotNull
    public final tr.b<o1> F;

    @NotNull
    public final tr.a<List<nk.b>> G;

    @NotNull
    public final h1.o<Boolean> H;

    @NotNull
    public final tr.b<o1> I;

    @NotNull
    public final tr.b<Pair<Boolean, xl.b>> J;

    @NotNull
    public final h1.n K;

    @NotNull
    public final h1.q L;

    @NotNull
    public final tr.b<o1> M;

    @NotNull
    public final tr.b<RegistrationItem> N;

    @NotNull
    public final tr.b<d9.h> O;

    @NotNull
    public final h1.q P;

    @NotNull
    public final h1.n Q;

    @NotNull
    public final h1.n R;
    public final boolean S;
    public final boolean T;
    public final boolean U;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final c f23280p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final yj.c f23281q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final il.a f23282r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final hj.a f23283s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final hj.j f23284t;

    @NotNull
    public final hj.d u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final wq.o f23285v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final wq.o f23286w;

    /* renamed from: x, reason: collision with root package name */
    public tj.a f23287x;

    /* renamed from: y, reason: collision with root package name */
    public Runnable f23288y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f23289z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(@NotNull c favoriteListUseCase, @NotNull yj.c cartUseCase, @NotNull il.a membershipUseCase, @NotNull hj.a analyticsManager, @NotNull hj.j firebaseAnalyticsManager, @NotNull hj.d certonaDataCollectionManager, @NotNull an.a0 featureFlagsConfiguration, @NotNull wq.o subscribeOnScheduler, @NotNull wq.o computationScheduler) {
        super(favoriteListUseCase);
        Intrinsics.checkNotNullParameter(favoriteListUseCase, "favoriteListUseCase");
        Intrinsics.checkNotNullParameter(cartUseCase, "cartUseCase");
        Intrinsics.checkNotNullParameter(membershipUseCase, "membershipUseCase");
        Intrinsics.checkNotNullParameter(analyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(firebaseAnalyticsManager, "firebaseAnalyticsManager");
        Intrinsics.checkNotNullParameter(certonaDataCollectionManager, "certonaDataCollectionManager");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(computationScheduler, "computationScheduler");
        this.f23280p = favoriteListUseCase;
        this.f23281q = cartUseCase;
        this.f23282r = membershipUseCase;
        this.f23283s = analyticsManager;
        this.f23284t = firebaseAnalyticsManager;
        this.u = certonaDataCollectionManager;
        this.f23285v = subscribeOnScheduler;
        this.f23286w = computationScheduler;
        this.B = new LinkedHashSet();
        this.C = androidx.activity.b.l("create(...)");
        this.D = new ArrayList<>();
        this.E = androidx.activity.b.l("create(...)");
        this.F = androidx.activity.b.l("create(...)");
        tr.a<List<nk.b>> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.G = D;
        this.H = new h1.o<>();
        this.I = androidx.activity.b.l("create(...)");
        this.J = androidx.activity.b.l("create(...)");
        this.K = new h1.n(false);
        this.L = new h1.q();
        this.M = androidx.activity.b.l("create(...)");
        this.N = androidx.activity.b.l("create(...)");
        this.O = androidx.activity.b.l("create(...)");
        this.P = new h1.q(0);
        this.Q = new h1.n(true);
        this.R = new h1.n();
        featureFlagsConfiguration.I0();
        this.S = false;
        this.T = featureFlagsConfiguration.x0();
        this.U = featureFlagsConfiguration.g0();
    }

    public static void y(v vVar, boolean z10, ArrayList arrayList, int i10) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        List list = arrayList;
        if ((i10 & 2) != 0) {
            list = b0.f39229a;
        }
        vVar.x(list, z10);
    }

    public final void A(nk.b bVar) {
        Boolean bool;
        String str;
        String str2;
        if (bVar != null) {
            hj.a.b(this.f23283s, "Products", "Click_BackInStock", null, 0L, bVar.f24465e, null, null, null, null, null, null, null, null, null, 131004);
            hj.j.t(this.f23284t, "wishlist", "back_in_stock_notification", bVar.f24465e, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
        }
        tj.a aVar = this.f23287x;
        String str3 = null;
        if (aVar != null) {
            bool = Boolean.valueOf(aVar.f31711c);
        } else {
            bool = null;
        }
        if (Intrinsics.a(bool, Boolean.TRUE)) {
            if (bVar != null) {
                str = bVar.f24465e;
            } else {
                str = null;
            }
            if (str != null) {
                tj.a aVar2 = this.f23287x;
                if (aVar2 != null) {
                    str2 = aVar2.f31710b;
                } else {
                    str2 = null;
                }
                if (str2 != null) {
                    if (bVar != null) {
                        str3 = bVar.f24461a;
                    }
                    if (str3 == null) {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                    return;
                }
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        this.M.c(o1.f1589a);
        this.f23288y = new s1.b(12, this, bVar);
    }

    public final void x(@NotNull List deleteIds, boolean z10) {
        Intrinsics.checkNotNullParameter(deleteIds, "deleteIds");
        this.A = false;
        this.f23280p.a5(deleteIds, z10);
        Unit unit = Unit.f21786a;
        if (!deleteIds.isEmpty()) {
            this.B.clear();
        }
    }

    @NotNull
    public final ArrayList z() {
        LinkedHashSet<nk.b> linkedHashSet = this.B;
        ArrayList arrayList = new ArrayList(zr.q.i(linkedHashSet));
        for (nk.b bVar : linkedHashSet) {
            arrayList.add(new gk.k(bVar.f24463c, bVar.f24471l, bVar.f24474o, bVar.f24478s, bVar.f24465e));
        }
        return arrayList;
    }
}
