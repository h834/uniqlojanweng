package cg;

import ag.u0;

/* compiled from: ApiClientModule_ProvidesDataCollectionHelperFactory.java */
/* loaded from: classes2.dex */
public final class e implements rf.b<ag.h> {

    /* renamed from: a, reason: collision with root package name */
    public final c f7397a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<u0> f7398b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<nf.d> f7399c;

    public e(c cVar, h hVar, bg.j jVar) {
        this.f7397a = cVar;
        this.f7398b = hVar;
        this.f7399c = jVar;
    }

    @Override // wr.a
    public final Object get() {
        return new ag.h(this.f7397a.f7390a, this.f7398b.get(), this.f7399c.get());
    }
}
