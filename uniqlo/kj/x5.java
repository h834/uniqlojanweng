package kj;

import h9.c;
import okhttp3.OkHttpClient;

/* compiled from: RemoteModule_ProvideDocomoApiFactory.java */
/* loaded from: classes2.dex */
public final class x5 implements lp.b<c.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f21383a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f21384b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f21385c;

    public x5(lp.d dVar, lp.d dVar2, j9.a aVar) {
        this.f21383a = dVar;
        this.f21384b = dVar2;
        this.f21385c = aVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f21383a.get();
        OkHttpClient okHttpClient = this.f21384b.get();
        String str = this.f21385c.get();
        c.a aVar = (c.a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, c.a.class);
        ac.g.h(aVar);
        return aVar;
    }
}
