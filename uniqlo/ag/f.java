package ag;

import android.app.Application;

/* compiled from: CampaignCacheClient_Factory.java */
/* loaded from: classes2.dex */
public final class f implements rf.b<e> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<j0> f874a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<Application> f875b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<dg.a> f876c;

    public f(wr.a aVar, wr.a aVar2, cg.f fVar) {
        this.f874a = aVar;
        this.f875b = aVar2;
        this.f876c = fVar;
    }

    @Override // wr.a
    public final Object get() {
        return new e(this.f874a.get(), this.f875b.get(), this.f876c.get());
    }
}
