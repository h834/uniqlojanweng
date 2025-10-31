package jk;

import an.a0;
import an.c2;
import an.o1;
import java.util.Iterator;
import java.util.List;
import kk.a;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CouponListViewModel.kt */
/* loaded from: classes2.dex */
public final class w extends rj.a {

    @NotNull
    public final h1.n A;
    public final boolean B;

    @NotNull
    public final tr.b<d9.h> C;

    @NotNull
    public final h1.n D;
    public String E;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final e f20382p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final hj.j f20383q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final q8.a f20384r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final wq.o f20385s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final wq.o f20386t;

    @NotNull
    public final tr.b<Boolean> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final tr.a<Boolean> f20387v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final tr.a<c> f20388w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final tr.b<Pair<String, a.b>> f20389x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f20390y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public final tr.b<Pair<Integer, a.b>> f20391z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(@NotNull e useCase, @NotNull hj.j firebaseAnalyticsManager, @NotNull a0 featureFlagsConfiguration, @NotNull q8.a accountPreferences, @NotNull wq.o observeOnScheduler, @NotNull wq.o subscribeOnScheduler) {
        super(useCase);
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(firebaseAnalyticsManager, "firebaseAnalyticsManager");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        Intrinsics.checkNotNullParameter(accountPreferences, "accountPreferences");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        this.f20382p = useCase;
        this.f20383q = firebaseAnalyticsManager;
        this.f20384r = accountPreferences;
        this.f20385s = observeOnScheduler;
        this.f20386t = subscribeOnScheduler;
        this.u = androidx.activity.b.l("create(...)");
        tr.a<Boolean> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f20387v = D;
        tr.a<c> D2 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D2, "create(...)");
        this.f20388w = D2;
        this.f20389x = androidx.activity.b.l("create(...)");
        this.f20390y = androidx.activity.b.l("create(...)");
        this.f20391z = androidx.activity.b.l("create(...)");
        this.A = new h1.n(false);
        this.B = featureFlagsConfiguration instanceof c2;
        this.C = androidx.activity.b.l("create(...)");
        this.D = new h1.n(true);
    }

    public static void x(List list, List list2) {
        Object obj;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a.b bVar = (a.b) it.next();
            Iterator it2 = list2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    obj = it2.next();
                    if (Intrinsics.a(bVar.f21419b, ((a.b) obj).f21419b)) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            a.b bVar2 = (a.b) obj;
            if (bVar2 != null) {
                bVar.f21428l = bVar2.f21428l;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0071, code lost:
    
        if (r4 < r10) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0059, code lost:
    
        if (r4 < r8) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(@NotNull a.b item) {
        int i10;
        int size;
        int size2;
        a.b bVar;
        Intrinsics.checkNotNullParameter(item, "item");
        tr.a<c> aVar = this.f20388w;
        c F = aVar.F();
        if (F != null) {
            i10 = F.a(item);
        } else {
            i10 = -1;
        }
        item.f21428l = true;
        c F2 = aVar.F();
        if (F2 != null) {
            List<a.b> list = F2.f20336a;
            if (list.isEmpty()) {
                size = 2;
            } else {
                size = list.size() + 1;
            }
            List<a.b> list2 = F2.f20337b;
            if (list2.isEmpty()) {
                size2 = size + 1;
            } else {
                size2 = list2.size() + size;
            }
            int i11 = size2 + 1;
            if (!list.isEmpty() && i10 != 0) {
                if (i10 < size) {
                    bVar = list.get(i10 - 1);
                    if (bVar != null) {
                        bVar.f21428l = true;
                    }
                }
            }
            if (!list2.isEmpty() && i10 != size) {
                if (i10 < i11) {
                    bVar = list2.get((i10 - size) - 1);
                    if (bVar != null) {
                    }
                }
            }
            List<a.b> list3 = F2.f20338c;
            if (!list3.isEmpty() && i10 != i11) {
                bVar = list3.get((i10 - i11) - 1);
                if (bVar != null) {
                }
            }
            bVar = null;
            if (bVar != null) {
            }
        }
        this.f20391z.c(new Pair<>(Integer.valueOf(i10), item));
        Intrinsics.checkNotNullParameter(item, "item");
        if (!item.f21427k) {
            xq.b m4 = this.f20382p.p0(item.f21419b).m();
            Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
            or.a.a(m4, this.f29715i);
        }
        hj.j.t(this.f20383q, "coupon", "click_coupon", item.f21418a, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
    }
}
