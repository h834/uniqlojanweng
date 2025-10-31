package ag;

/* compiled from: Schedulers_Factory.java */
/* loaded from: classes2.dex */
public final class t0 implements rf.b<s0> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<bq.p> f957a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<bq.p> f958b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<bq.p> f959c;

    public t0(wr.a<bq.p> aVar, wr.a<bq.p> aVar2, wr.a<bq.p> aVar3) {
        this.f957a = aVar;
        this.f958b = aVar2;
        this.f959c = aVar3;
    }

    @Override // wr.a
    public final Object get() {
        bq.p pVar = this.f957a.get();
        this.f958b.get();
        return new s0(pVar, this.f959c.get());
    }
}
