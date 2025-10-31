package kj;

import l7.g0;
import okhttp3.OkHttpClient;

/* compiled from: ConditionalRemoteModule_ProvideAccountRemoteV2SpaApiFactory.java */
/* loaded from: classes2.dex */
public final class n0 implements lp.b<g0.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f21147a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f21148b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f21149c;

    public n0(lp.d dVar, lp.d dVar2, r9.n nVar) {
        this.f21147a = dVar;
        this.f21148b = dVar2;
        this.f21149c = nVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f21147a.get();
        OkHttpClient okHttpClient = this.f21148b.get();
        String str = this.f21149c.get();
        g0.a aVar = (g0.a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, g0.a.class);
        ac.g.h(aVar);
        return aVar;
    }
}
