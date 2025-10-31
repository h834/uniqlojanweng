package la;

import la.h;
import na.b;
import na.c;

/* compiled from: SQLiteEventStore_Factory.java */
/* loaded from: classes.dex */
public final class q implements ga.b<p> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<na.a> f22388a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<na.a> f22389b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<e> f22390c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a<w> f22391d;

    /* renamed from: e, reason: collision with root package name */
    public final wr.a<String> f22392e;

    public q(wr.a aVar, wr.a aVar2) {
        na.b bVar = b.a.f24335a;
        na.c cVar = c.a.f24336a;
        h hVar = h.a.f22361a;
        this.f22388a = bVar;
        this.f22389b = cVar;
        this.f22390c = hVar;
        this.f22391d = aVar;
        this.f22392e = aVar2;
    }

    @Override // wr.a
    public final Object get() {
        na.a aVar = this.f22388a.get();
        na.a aVar2 = this.f22389b.get();
        e eVar = this.f22390c.get();
        return new p(aVar, aVar2, eVar, this.f22391d.get(), this.f22392e);
    }
}
