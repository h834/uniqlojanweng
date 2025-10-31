package cg;

import ag.g0;
import java.util.concurrent.Executor;

/* compiled from: TransportClientModule_ProvidesMetricsLoggerClientFactory.java */
/* loaded from: classes2.dex */
public final class s implements rf.b<g0> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<fe.f> f7424a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<ba.i> f7425b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<je.a> f7426c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a<gg.c> f7427d;

    /* renamed from: e, reason: collision with root package name */
    public final wr.a<dg.a> f7428e;

    /* renamed from: f, reason: collision with root package name */
    public final wr.a<ag.i> f7429f;

    /* renamed from: g, reason: collision with root package name */
    public final wr.a<Executor> f7430g;

    public s(wr.a aVar, rf.c cVar, bg.a aVar2, wr.a aVar3, wr.a aVar4, bg.i iVar, wr.a aVar5) {
        this.f7424a = aVar;
        this.f7425b = cVar;
        this.f7426c = aVar2;
        this.f7427d = aVar3;
        this.f7428e = aVar4;
        this.f7429f = iVar;
        this.f7430g = aVar5;
    }

    @Override // wr.a
    public final Object get() {
        fe.f fVar = this.f7424a.get();
        ba.i iVar = this.f7425b.get();
        return new g0(new a1.g(iVar.b(new a2.b(18)), 12), this.f7426c.get(), fVar, this.f7427d.get(), this.f7428e.get(), this.f7429f.get(), this.f7430g.get());
    }
}
