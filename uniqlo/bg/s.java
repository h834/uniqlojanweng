package bg;

import ag.h0;
import ag.j0;
import ag.k0;
import ag.q0;
import ag.r0;
import ag.s0;
import ag.t0;
import ag.u;
import android.app.Application;
import eg.m;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import yb.e0;

/* compiled from: DaggerUniversalComponent.java */
/* loaded from: classes2.dex */
public final class s implements t {
    public wr.a<ag.i> A;
    public wr.a<Executor> B;
    public wr.a<Executor> C;

    /* renamed from: a, reason: collision with root package name */
    public final e0 f6747a;

    /* renamed from: b, reason: collision with root package name */
    public final aj.t f6748b;

    /* renamed from: c, reason: collision with root package name */
    public wr.a<Application> f6749c;

    /* renamed from: d, reason: collision with root package name */
    public wr.a<k0> f6750d;

    /* renamed from: e, reason: collision with root package name */
    public wr.a<String> f6751e;

    /* renamed from: f, reason: collision with root package name */
    public wr.a<mp.b> f6752f;

    /* renamed from: g, reason: collision with root package name */
    public wr.a<bq.p> f6753g;
    public wr.a<bq.p> h;

    /* renamed from: i, reason: collision with root package name */
    public wr.a<bq.p> f6754i;

    /* renamed from: j, reason: collision with root package name */
    public wr.a<s0> f6755j;

    /* renamed from: k, reason: collision with root package name */
    public wr.a<eq.a<String>> f6756k;

    /* renamed from: l, reason: collision with root package name */
    public wr.a<eq.a<String>> f6757l;

    /* renamed from: m, reason: collision with root package name */
    public wr.a<h0> f6758m;

    /* renamed from: n, reason: collision with root package name */
    public wr.a<je.a> f6759n;

    /* renamed from: o, reason: collision with root package name */
    public wr.a<ag.b> f6760o;

    /* renamed from: p, reason: collision with root package name */
    public wr.a<eq.a<String>> f6761p;

    /* renamed from: q, reason: collision with root package name */
    public wr.a<nf.d> f6762q;

    /* renamed from: r, reason: collision with root package name */
    public wr.a<j0> f6763r;

    /* renamed from: s, reason: collision with root package name */
    public cg.f f6764s;

    /* renamed from: t, reason: collision with root package name */
    public wr.a<ag.e> f6765t;
    public wr.a<j0> u;

    /* renamed from: v, reason: collision with root package name */
    public wr.a<ag.t> f6766v;

    /* renamed from: w, reason: collision with root package name */
    public wr.a<eg.l> f6767w;

    /* renamed from: x, reason: collision with root package name */
    public wr.a<j0> f6768x;

    /* renamed from: y, reason: collision with root package name */
    public wr.a<q0> f6769y;

    /* renamed from: z, reason: collision with root package name */
    public wr.a<Executor> f6770z;

    public s(o1.d dVar, rg.b bVar, cg.l lVar, cg.o oVar, cg.r rVar, aj.t tVar, rg.b bVar2, e0 e0Var, aj.t tVar2, cg.j jVar, cg.m mVar) {
        this.f6747a = e0Var;
        this.f6748b = tVar2;
        wr.a<Application> a10 = rf.a.a(new cg.h(lVar, 1));
        this.f6749c = a10;
        this.f6750d = rf.a.a(new u(a10, 1));
        wr.a<String> a11 = rf.a.a(new cg.k(dVar, 2));
        this.f6751e = a11;
        this.f6752f = rf.a.a(new cg.i(dVar, a11, 1));
        this.f6753g = rf.a.a(new cg.h(bVar, 2));
        this.h = rf.a.a(new cg.g(bVar, 1));
        wr.a<bq.p> a12 = rf.a.a(new cg.n(bVar, 2));
        this.f6754i = a12;
        this.f6755j = rf.a.a(new t0(this.f6753g, this.h, a12));
        this.f6756k = rf.a.a(new cg.a(oVar, this.f6749c, 2));
        this.f6757l = rf.a.a(new cg.n(rVar, 1));
        this.f6758m = rf.a.a(new cg.k(rVar, 3));
        wr.a<je.a> a13 = rf.a.a(new cg.k(jVar, 0));
        this.f6759n = a13;
        wr.a<ag.b> a14 = rf.a.a(new cg.b(tVar, a13, 0));
        this.f6760o = a14;
        this.f6761p = rf.a.a(new cg.a(tVar, a14, 0));
        this.f6762q = rf.a.a(new cg.f(jVar, 1));
        wr.a<j0> a15 = rf.a.a(new cg.a(bVar2, this.f6749c, 3));
        this.f6763r = a15;
        cg.f fVar = new cg.f(e0Var, 4);
        this.f6764s = fVar;
        this.f6765t = rf.a.a(new ag.f(a15, this.f6749c, fVar));
        wr.a<j0> a16 = rf.a.a(new cg.b(bVar2, this.f6749c, 1));
        this.u = a16;
        this.f6766v = rf.a.a(new u(a16, 0));
        this.f6767w = rf.a.a(m.a.f12945a);
        wr.a<j0> a17 = rf.a.a(new cg.i(bVar2, this.f6749c, 2));
        this.f6768x = a17;
        this.f6769y = rf.a.a(new r0(a17, this.f6764s));
        wr.a<Executor> a18 = rf.a.a(new cg.n(mVar, 0));
        this.f6770z = a18;
        this.A = rf.a.a(new cg.a(lVar, a18, 1));
        this.B = rf.a.a(new cg.f(mVar, 2));
        this.C = rf.a.a(new cg.k(mVar, 1));
    }

    @Override // bg.t
    public final Application a() {
        return this.f6749c.get();
    }

    @Override // bg.t
    public final h0 b() {
        return this.f6758m.get();
    }

    @Override // bg.t
    public final Executor c() {
        return this.C.get();
    }

    @Override // bg.t
    public final eg.b d() {
        this.f6748b.getClass();
        Long l10 = 1L;
        Long valueOf = Long.valueOf(TimeUnit.DAYS.toMillis(1L));
        String str = "";
        if (l10 == null) {
            str = "".concat(" limit");
        }
        if (valueOf == null) {
            str = a0.f.h(str, " timeToLiveMillis");
        }
        if (str.isEmpty()) {
            return new eg.b("APP_FOREGROUND_ONE_PER_DAY_LIMITER_KEY", l10.longValue(), valueOf.longValue());
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    @Override // bg.t
    public final ag.b e() {
        return this.f6760o.get();
    }

    @Override // bg.t
    public final nf.d f() {
        return this.f6762q.get();
    }

    @Override // bg.t
    public final ag.i g() {
        return this.A.get();
    }

    @Override // bg.t
    public final ag.t h() {
        return this.f6766v.get();
    }

    @Override // bg.t
    public final s0 i() {
        return this.f6755j.get();
    }

    @Override // bg.t
    public final ag.e j() {
        return this.f6765t.get();
    }

    @Override // bg.t
    public final Executor k() {
        return this.B.get();
    }

    @Override // bg.t
    public final k0 l() {
        return this.f6750d.get();
    }

    @Override // bg.t
    public final q0 m() {
        return this.f6769y.get();
    }

    @Override // bg.t
    public final eq.a<String> n() {
        return this.f6756k.get();
    }

    @Override // bg.t
    public final dg.b o() {
        this.f6747a.getClass();
        return new dg.b();
    }

    @Override // bg.t
    public final eq.a<String> p() {
        return this.f6757l.get();
    }

    @Override // bg.t
    public final mp.b q() {
        return this.f6752f.get();
    }

    @Override // bg.t
    public final je.a r() {
        return this.f6759n.get();
    }
}
