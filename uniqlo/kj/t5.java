package kj;

import okhttp3.OkHttpClient;
import r7.c;

/* compiled from: RemoteModule_ProvideCertonaApiFactory.java */
/* loaded from: classes2.dex */
public final class t5 implements lp.b<c.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f21322a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f21323b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f21324c;

    public t5(lp.d dVar, lp.d dVar2, r9.n nVar) {
        this.f21322a = dVar;
        this.f21323b = dVar2;
        this.f21324c = nVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f21322a.get();
        OkHttpClient okHttpClient = this.f21323b.get();
        String str = this.f21324c.get();
        c.a aVar = (c.a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, c.a.class);
        ac.g.h(aVar);
        return aVar;
    }
}
