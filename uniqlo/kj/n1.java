package kj;

import f8.f;
import okhttp3.OkHttpClient;

/* compiled from: ConditionalRemoteModule_ProvideIqRemoteApiFactory.java */
/* loaded from: classes2.dex */
public final class n1 implements lp.b<f.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f21150a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f21151b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f21152c;

    public n1(lp.d dVar, lp.d dVar2, r9.n nVar) {
        this.f21150a = dVar;
        this.f21151b = dVar2;
        this.f21152c = nVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f21150a.get();
        OkHttpClient okHttpClient = this.f21151b.get();
        String str = this.f21152c.get();
        f.a aVar = (f.a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, f.a.class);
        ac.g.h(aVar);
        return aVar;
    }
}
