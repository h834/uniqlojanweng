package kj;

import okhttp3.OkHttpClient;
import x8.p;

/* compiled from: ConditionalRemoteModule_ProvideStoreRemoteV2WebApiFactory.java */
/* loaded from: classes2.dex */
public final class q2 implements lp.b<p.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f21255a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f21256b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f21257c;

    public q2(lp.d dVar, lp.d dVar2, r9.n nVar) {
        this.f21255a = dVar;
        this.f21256b = dVar2;
        this.f21257c = nVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f21255a.get();
        OkHttpClient okHttpClient = this.f21256b.get();
        String str = this.f21257c.get();
        p.a aVar = (p.a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, p.a.class);
        ac.g.h(aVar);
        return aVar;
    }
}
