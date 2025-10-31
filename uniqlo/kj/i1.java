package kj;

import a8.x;
import okhttp3.OkHttpClient;

/* compiled from: ConditionalRemoteModule_ProvideDevicesRemoteV2SpaApiFactory.java */
/* loaded from: classes2.dex */
public final class i1 implements lp.b<x.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f21045a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f21046b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f21047c;

    public i1(lp.d dVar, lp.d dVar2, r9.n nVar) {
        this.f21045a = dVar;
        this.f21046b = dVar2;
        this.f21047c = nVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f21045a.get();
        OkHttpClient okHttpClient = this.f21046b.get();
        String str = this.f21047c.get();
        x.a aVar = (x.a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, x.a.class);
        ac.g.h(aVar);
        return aVar;
    }
}
