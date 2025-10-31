package ag;

import ag.n0;
import hq.a;

/* compiled from: RateLimiterClient.java */
/* loaded from: classes2.dex */
public final class q0 {

    /* renamed from: d, reason: collision with root package name */
    public static final o0 f942d = o0.H();

    /* renamed from: a, reason: collision with root package name */
    public final j0 f943a;

    /* renamed from: b, reason: collision with root package name */
    public final dg.a f944b;

    /* renamed from: c, reason: collision with root package name */
    public bq.i<o0> f945c = bq.i.c();

    public q0(j0 j0Var, dg.a aVar) {
        this.f943a = j0Var;
        this.f944b = aVar;
    }

    public final bq.i<o0> a() {
        bq.i<o0> iVar = this.f945c;
        mq.i a10 = this.f943a.a(o0.K());
        a1.e eVar = new a1.e(this, 2);
        a.c cVar = hq.a.f16138d;
        return new mq.q(iVar.h(new mq.q(a10, eVar, cVar)), cVar, new a1.b(this, 1));
    }

    public final n0 b() {
        n0.a M = n0.M();
        M.s();
        n0.G((n0) M.f10483b, 0L);
        long a10 = this.f944b.a();
        M.s();
        n0.I((n0) M.f10483b, a10);
        return M.q();
    }
}
