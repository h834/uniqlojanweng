package ka;

import java.util.concurrent.Executor;

/* compiled from: WorkInitializer_Factory.java */
/* loaded from: classes.dex */
public final class k implements ga.b<j> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<Executor> f20787a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<la.d> f20788b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<l> f20789c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a<ma.a> f20790d;

    public k(wr.a aVar, wr.a aVar2, ja.e eVar, wr.a aVar3) {
        this.f20787a = aVar;
        this.f20788b = aVar2;
        this.f20789c = eVar;
        this.f20790d = aVar3;
    }

    @Override // wr.a
    public final Object get() {
        return new j(this.f20787a.get(), this.f20788b.get(), this.f20789c.get(), this.f20790d.get());
    }
}
