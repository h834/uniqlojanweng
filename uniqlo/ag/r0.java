package ag;

/* compiled from: RateLimiterClient_Factory.java */
/* loaded from: classes2.dex */
public final class r0 implements rf.b<q0> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<j0> f947a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<dg.a> f948b;

    public r0(wr.a<j0> aVar, wr.a<dg.a> aVar2) {
        this.f947a = aVar;
        this.f948b = aVar2;
    }

    @Override // wr.a
    public final Object get() {
        return new q0(this.f947a.get(), this.f948b.get());
    }
}
