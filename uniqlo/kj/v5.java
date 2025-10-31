package kj;

import okhttp3.OkHttpClient;
import s7.h;

/* compiled from: RemoteModule_ProvideCmsInfoApiV1Factory.java */
/* loaded from: classes2.dex */
public final class v5 implements lp.b<h.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f21354a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f21355b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f21356c;

    public v5(lp.d dVar, lp.d dVar2, r9.n nVar) {
        this.f21354a = dVar;
        this.f21355b = dVar2;
        this.f21356c = nVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f21354a.get();
        OkHttpClient okHttpClient = this.f21355b.get();
        String str = this.f21356c.get();
        h.a aVar = (h.a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, h.a.class);
        ac.g.h(aVar);
        return aVar;
    }
}
