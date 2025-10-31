package ak;

import ag.x;
import an.o1;
import com.uniqlo.sg.catalogue.R;
import ek.t;
import gk.n;
import gk.o;
import hr.h0;
import hr.p;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wq.o;
import zr.b0;

/* compiled from: CategoryViewModel.kt */
/* loaded from: classes2.dex */
public final class d extends rj.a {
    public static int G;

    @NotNull
    public final tr.b<o1> A;

    @NotNull
    public List<c> B;

    @NotNull
    public final tr.b<t> C;

    @NotNull
    public final tr.b<t> D;

    @NotNull
    public final tr.a<Pair<ek.m, Integer>> E;

    @NotNull
    public final Integer[] F;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final dm.b f1148p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final hj.j f1149q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final o f1150r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final o f1151s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final tr.b<ln.o> f1152t;

    @NotNull
    public final tr.b<Integer> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final tr.b<Pair<em.j, Integer>> f1153v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final tr.b<Boolean> f1154w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final tr.b<d9.h> f1155x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f1156y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f1157z;

    /* compiled from: CategoryViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function1<Boolean, Unit> {
        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            d9.h mVar;
            Boolean it = bool;
            Intrinsics.checkNotNullParameter(it, "it");
            tr.b<d9.h> bVar = d.this.f1155x;
            if (!it.booleanValue()) {
                mVar = new d9.l();
            } else {
                mVar = new d9.m();
            }
            bVar.c(mVar);
            return Unit.f21786a;
        }
    }

    /* compiled from: CategoryViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<n, Unit> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(n nVar) {
            Integer num;
            n it = nVar;
            Intrinsics.checkNotNullParameter(it, "it");
            tr.b<d9.h> bVar = d.this.f1155x;
            o.a aVar = it.h;
            if (aVar != null) {
                num = Integer.valueOf(aVar.getValue());
            } else {
                num = null;
            }
            bVar.c(new d9.k(num));
            return Unit.f21786a;
        }
    }

    /* compiled from: CategoryViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public final int f1160a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f1161b;

        public c(int i10, @NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.f1160a = i10;
            this.f1161b = name;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (this.f1160a == cVar.f1160a && Intrinsics.a(this.f1161b, cVar.f1161b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f1161b.hashCode() + (Integer.hashCode(this.f1160a) * 31);
        }

        @NotNull
        public final String toString() {
            return "Gender(id=" + this.f1160a + ", name=" + this.f1161b + ")";
        }
    }

    /* compiled from: CategoryViewModel.kt */
    /* renamed from: ak.d$d, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0018d extends ms.j implements Function1<Integer, Unit> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f1163b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0018d(int i10) {
            super(1);
            this.f1163b = i10;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Integer num) {
            Integer it = num;
            Intrinsics.checkNotNullParameter(it, "it");
            d.this.f1148p.g(this.f1163b);
            return Unit.f21786a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@NotNull dm.b useCase, @NotNull hj.j firebaseAnalyticsManager, @NotNull wq.o observeOnScheduler, @NotNull wq.o subscribeOnScheduler) {
        super(useCase);
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(firebaseAnalyticsManager, "firebaseAnalyticsManager");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        this.f1148p = useCase;
        this.f1149q = firebaseAnalyticsManager;
        this.f1150r = observeOnScheduler;
        this.f1151s = subscribeOnScheduler;
        this.f1152t = androidx.activity.b.l("create(...)");
        this.u = androidx.activity.b.l("create(...)");
        this.f1153v = androidx.activity.b.l("create(...)");
        this.f1154w = androidx.activity.b.l("create(...)");
        this.f1155x = androidx.activity.b.l("create(...)");
        this.f1156y = androidx.activity.b.l("create(...)");
        this.f1157z = androidx.activity.b.l("create(...)");
        this.A = androidx.activity.b.l("create(...)");
        this.B = b0.f39229a;
        this.C = androidx.activity.b.l("create(...)");
        this.D = androidx.activity.b.l("create(...)");
        tr.a<Pair<ek.m, Integer>> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.E = D;
        this.F = new Integer[]{Integer.valueOf(R.string.text_women), Integer.valueOf(R.string.text_men), Integer.valueOf(R.string.text_kids), Integer.valueOf(R.string.text_baby)};
        h0 r10 = useCase.j4().r(observeOnScheduler);
        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
        or.a.a(or.c.h(r10, null, null, new a(), 3), this.f29715i);
        h0 r11 = s().r(observeOnScheduler);
        Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
        or.a.a(or.c.h(r11, null, null, new b(), 3), this.f29715i);
    }

    public final void x(t tVar) {
        if (tVar != null) {
            String str = tVar.f13204a;
            if (!Intrinsics.a(str, "blank")) {
                String str2 = tVar.f13205b;
                if (!Intrinsics.a(str2, "blank")) {
                    hj.j.t(this.f1149q, "cms", "click_cms_content", x.h(str, "_", str2), null, null, null, null, null, null, null, null, null, null, null, null, null, null, "ua_event", null, 786424);
                }
            }
            if (tVar instanceof ek.h) {
                ek.h hVar = (ek.h) tVar;
                ek.k kVar = hVar.f13078i;
                if (kVar != null) {
                    kVar.f13121c = hVar.f13074c;
                }
                if (kVar != null) {
                    kVar.f13122d = Integer.valueOf(hVar.f13075d);
                }
                if (kVar != null) {
                    kVar.f13123e = hVar.f13076e;
                }
                if (kVar != null) {
                    kVar.f13124f = hVar.f13077f;
                }
                this.D.c(tVar);
                return;
            }
            if (tVar instanceof ek.c) {
                this.C.c(tVar);
                this.A.c(o1.f1589a);
            }
        }
    }

    public final void y(int i10) {
        p k10 = this.f1148p.b().k(0);
        Intrinsics.checkNotNullExpressionValue(k10, "first(...)");
        or.a.a(or.c.d(k10, or.c.f26909b, new C0018d(i10)), this.f29715i);
    }
}
