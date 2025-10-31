package fo;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xl.t;

/* compiled from: ProductHelper.kt */
/* loaded from: classes2.dex */
public final class k1 {
    public a<s2> A;
    public j2 C;
    public j2 D;
    public a<n2> E;
    public a<w> F;
    public a<i2> G;
    public a<f> H;
    public a<b3> I;
    public wl.i1 O;
    public fn.a P;
    public an.a0 Q;

    /* renamed from: a, reason: collision with root package name */
    public gp.e<gp.h> f14117a;

    /* renamed from: b, reason: collision with root package name */
    public gp.e<gp.h> f14118b;

    /* renamed from: c, reason: collision with root package name */
    public d0 f14119c;

    /* renamed from: d, reason: collision with root package name */
    public h2 f14120d;

    /* renamed from: f, reason: collision with root package name */
    public d2 f14122f;

    /* renamed from: g, reason: collision with root package name */
    public c0 f14123g;

    /* renamed from: p, reason: collision with root package name */
    public e2 f14131p;

    /* renamed from: q, reason: collision with root package name */
    public l2 f14132q;

    /* renamed from: r, reason: collision with root package name */
    public p2 f14133r;

    /* renamed from: s, reason: collision with root package name */
    public a<m0> f14134s;

    /* renamed from: t, reason: collision with root package name */
    public o2 f14135t;
    public f2 u;

    /* renamed from: v, reason: collision with root package name */
    public m2 f14136v;

    /* renamed from: x, reason: collision with root package name */
    public a<g> f14138x;

    /* renamed from: y, reason: collision with root package name */
    public a<k3> f14139y;

    /* renamed from: z, reason: collision with root package name */
    public a<s2> f14140z;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final gp.l f14121e = new gp.l();

    @NotNull
    public final gp.l h = new gp.l();

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final gp.l f14124i = new gp.l();

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final gp.l f14125j = new gp.l();

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final gp.l f14126k = new gp.l();

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public final gp.l f14127l = new gp.l();

    /* renamed from: m, reason: collision with root package name */
    @NotNull
    public final gp.l f14128m = new gp.l();

    /* renamed from: n, reason: collision with root package name */
    @NotNull
    public final gp.l f14129n = new gp.l();

    /* renamed from: o, reason: collision with root package name */
    @NotNull
    public final gp.l f14130o = new gp.l();

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final gp.l f14137w = new gp.l();

    @NotNull
    public final a<j1> B = new a<>(new j1(0, 7));

    @NotNull
    public final gp.l J = new gp.l();

    @NotNull
    public final gp.l K = new gp.l();

    @NotNull
    public final gp.l L = new gp.l();

    @NotNull
    public final gp.l M = new gp.l();

    @NotNull
    public final ArrayList N = new ArrayList();

    /* compiled from: ProductHelper.kt */
    /* loaded from: classes2.dex */
    public static final class a<T extends gp.i<?>> extends gp.l {

        /* renamed from: j, reason: collision with root package name */
        @NotNull
        public final T f14141j;

        public a(hp.a item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.f14141j = item;
        }

        public final void E() {
            T t7 = this.f14141j;
            if (g(t7) != -1) {
                y(t7);
            }
            x();
        }

        public final boolean F() {
            if (g(this.f14141j) != -1) {
                return true;
            }
            return false;
        }

        public final void G(boolean z10) {
            if (z10) {
                H();
            } else {
                E();
            }
        }

        public final void H() {
            T t7 = this.f14141j;
            if (g(t7) == -1) {
                q(t7);
            }
            x();
        }
    }

    public final void a(@NotNull List<? extends t.f> items) {
        Object a0Var;
        Intrinsics.checkNotNullParameter(items, "items");
        ArrayList arrayList = this.N;
        arrayList.clear();
        arrayList.addAll(items);
        List<? extends t.f> list = items;
        ArrayList arrayList2 = new ArrayList(zr.q.i(list));
        for (t.f fVar : list) {
            Object obj = null;
            if (fVar instanceof t.e) {
                t.e eVar = (t.e) fVar;
                wl.i1 i1Var = this.O;
                if (i1Var != null) {
                    a0Var = new b0(eVar, i1Var);
                } else {
                    Intrinsics.k("viewModel");
                    throw null;
                }
            } else if (fVar instanceof t.a) {
                t.a aVar = (t.a) fVar;
                wl.i1 i1Var2 = this.O;
                if (i1Var2 != null) {
                    a0Var = new z(aVar, i1Var2, false, 0);
                } else {
                    Intrinsics.k("viewModel");
                    throw null;
                }
            } else if (fVar instanceof t.b) {
                t.b bVar = (t.b) fVar;
                wl.i1 i1Var3 = this.O;
                if (i1Var3 != null) {
                    a0Var = new a0(bVar, i1Var3, false, 0);
                } else {
                    Intrinsics.k("viewModel");
                    throw null;
                }
            } else {
                continue;
                arrayList2.add(obj);
            }
            obj = a0Var;
            arrayList2.add(obj);
        }
        this.M.D(arrayList2, true);
    }
}
