package qf;

import ag.h0;
import java.util.concurrent.Executor;

/* compiled from: FirebaseInAppMessaging_Factory.java */
/* loaded from: classes2.dex */
public final class q implements rf.b<o> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<ag.z> f28473a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<h0> f28474b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<ag.h> f28475c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a<gg.c> f28476d;

    /* renamed from: e, reason: collision with root package name */
    public final wr.a<ag.j> f28477e;

    /* renamed from: f, reason: collision with root package name */
    public final wr.a<ag.i> f28478f;

    /* renamed from: g, reason: collision with root package name */
    public final wr.a<Executor> f28479g;

    public q(wr.a aVar, wr.a aVar2, wr.a aVar3, wr.a aVar4, ag.k kVar, wr.a aVar5, bg.m mVar) {
        this.f28473a = aVar;
        this.f28474b = aVar2;
        this.f28475c = aVar3;
        this.f28476d = aVar4;
        this.f28477e = kVar;
        this.f28478f = aVar5;
        this.f28479g = mVar;
    }

    @Override // wr.a
    public final Object get() {
        ag.z zVar = this.f28473a.get();
        this.f28474b.get();
        this.f28475c.get();
        return new o(zVar, this.f28476d.get(), this.f28477e.get(), this.f28478f.get(), this.f28479g.get());
    }
}
