package ea;

import na.b;
import na.c;

/* compiled from: TransportRuntime_Factory.java */
/* loaded from: classes.dex */
public final class y implements ga.b<w> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<na.a> f12700a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<na.a> f12701b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<ja.c> f12702c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a<ka.h> f12703d;

    /* renamed from: e, reason: collision with root package name */
    public final wr.a<ka.j> f12704e;

    public y(ja.b bVar, ka.i iVar, ka.k kVar) {
        na.b bVar2 = b.a.f24335a;
        na.c cVar = c.a.f24336a;
        this.f12700a = bVar2;
        this.f12701b = cVar;
        this.f12702c = bVar;
        this.f12703d = iVar;
        this.f12704e = kVar;
    }

    @Override // wr.a
    public final Object get() {
        return new w(this.f12700a.get(), this.f12701b.get(), this.f12702c.get(), this.f12703d.get(), this.f12704e.get());
    }
}
