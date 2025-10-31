package ja;

import java.util.concurrent.Executor;
import ka.l;

/* compiled from: DefaultScheduler_Factory.java */
/* loaded from: classes.dex */
public final class b implements ga.b<a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<Executor> f17878a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<fa.e> f17879b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<l> f17880c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a<la.d> f17881d;

    /* renamed from: e, reason: collision with root package name */
    public final wr.a<ma.a> f17882e;

    public b(wr.a aVar, wr.a aVar2, e eVar, wr.a aVar3, wr.a aVar4) {
        this.f17878a = aVar;
        this.f17879b = aVar2;
        this.f17880c = eVar;
        this.f17881d = aVar3;
        this.f17882e = aVar4;
    }

    @Override // wr.a
    public final Object get() {
        return new a(this.f17878a.get(), this.f17879b.get(), this.f17880c.get(), this.f17881d.get(), this.f17882e.get());
    }
}
