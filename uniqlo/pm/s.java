package pm;

import an.o1;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.b;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreListFilterViewModel.kt */
/* loaded from: classes2.dex */
public final class s extends rj.a implements b.a {

    @NotNull
    public final tr.b<r> A;

    @NotNull
    public final tr.b<q> B;

    @NotNull
    public final tr.b<o1> C;

    @NotNull
    public final tr.b<o1> D;

    @NotNull
    public final h1.n E;

    @NotNull
    public final h1.n F;

    @NotNull
    public final h1.n G;

    @NotNull
    public final h1.n H;

    @NotNull
    public final h1.q I;

    @NotNull
    public final h1.o<String> J;

    @NotNull
    public final WeakHashMap<r, o> K;
    public q L;

    @NotNull
    public String M;

    @NotNull
    public String N;

    @NotNull
    public String O;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final com.uniqlo.ja.catalogue.screen.storelist.a f27714p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final an.a0 f27715q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final wq.o f27716r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final wq.o f27717s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final tr.a<List<gk.y>> f27718t;

    @NotNull
    public final h1.l<gk.z> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final h1.l<gk.a0> f27719v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final h1.o<gk.y> f27720w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final h1.o<gk.b0> f27721x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final h1.n f27722y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public final tr.b<r> f27723z;

    /* compiled from: StoreListFilterViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function1<gk.z, CharSequence> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f27724a = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final CharSequence invoke(gk.z zVar) {
            return String.valueOf(zVar.getRawValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(@NotNull com.uniqlo.ja.catalogue.screen.storelist.a useCase, @NotNull an.a0 featureFlagsConfiguration, @NotNull wq.o observeOnScheduler, @NotNull wq.o subscribeOnScheduler) {
        super(useCase);
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        this.f27714p = useCase;
        this.f27715q = featureFlagsConfiguration;
        this.f27716r = observeOnScheduler;
        this.f27717s = subscribeOnScheduler;
        tr.a<List<gk.y>> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f27718t = D;
        this.u = new h1.l<>();
        this.f27719v = new h1.l<>();
        this.f27720w = new h1.o<>();
        this.f27721x = new h1.o<>();
        this.f27722y = new h1.n(false);
        this.f27723z = androidx.activity.b.l("create(...)");
        this.A = androidx.activity.b.l("create(...)");
        this.B = androidx.activity.b.l("create(...)");
        this.C = androidx.activity.b.l("create(...)");
        this.D = androidx.activity.b.l("create(...)");
        this.E = new h1.n(false);
        this.F = new h1.n(false);
        this.G = new h1.n(false);
        this.H = new h1.n(false);
        this.I = new h1.q(0);
        this.J = new h1.o<>("");
        this.K = new WeakHashMap<>();
        this.M = "";
        this.N = "";
        this.O = "";
    }

    @Override // lj.b.a
    public final void e() {
        x();
        this.C.c(o1.f1589a);
    }

    @Override // rj.a, androidx.lifecycle.p0
    public final void r() {
        this.f29715i.d();
        super.r();
    }

    public final void x() {
        String str;
        gk.b0 b0Var;
        boolean z10;
        Integer valueOf;
        String str2;
        gk.y yVar;
        String num;
        String str3 = this.N;
        String obj = kotlin.text.r.S(this.M).toString();
        h1.o<gk.y> oVar = this.f27720w;
        gk.y yVar2 = oVar.f15070b;
        h1.o<gk.b0> oVar2 = this.f27721x;
        gk.b0 b0Var2 = oVar2.f15070b;
        List M = zr.z.M(this.u);
        h1.l<gk.a0> lVar = this.f27719v;
        q qVar = new q(str3, obj, yVar2, b0Var2, M, zr.z.M(lVar));
        if (Intrinsics.a(this.L, qVar)) {
            return;
        }
        this.L = qVar;
        String i10 = lj.o0.i(kotlin.text.r.S(this.M).toString());
        if (!Intrinsics.a(oVar.f15070b, gk.y.f14869d) && (yVar = oVar.f15070b) != null && (num = Integer.valueOf(yVar.f14871a).toString()) != null) {
            str = lj.o0.i(num);
        } else {
            str = null;
        }
        gk.b0 b0Var3 = oVar2.f15070b;
        if (b0Var3 == gk.b0.NORMAL) {
            b0Var = null;
        } else {
            b0Var = b0Var3;
        }
        String i11 = lj.o0.i(zr.z.z(this.u, ",", null, null, a.f27724a, 30));
        if (lVar.isEmpty()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(gk.a0.TRUE.getRawValue());
        }
        com.uniqlo.ja.catalogue.screen.storelist.a aVar = this.f27714p;
        String str4 = this.N;
        if (this.f27715q.a0()) {
            str2 = this.O;
        } else {
            str2 = null;
        }
        aVar.m5("key_search_stores_filter", str4, str2, i10, str, b0Var, i11, valueOf);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.a(r0, gk.y.f14869d) != false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y() {
        boolean z10;
        boolean z11 = true;
        if (!(!this.u.isEmpty())) {
            if (this.M.length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10 && !(!this.f27719v.isEmpty())) {
                gk.y yVar = this.f27720w.f15070b;
                if (yVar != null) {
                    gk.y yVar2 = gk.y.f14869d;
                }
                gk.b0 b0Var = this.f27721x.f15070b;
                if (b0Var == null || b0Var == gk.b0.NORMAL) {
                    z11 = false;
                }
            }
        }
        this.G.s(z11);
    }
}
