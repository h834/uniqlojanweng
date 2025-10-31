package kj;

import okhttp3.OkHttpClient;
import z8.l;

/* compiled from: RemoteModule_ProvideStoreBasketSpaApiFactory.java */
/* loaded from: classes2.dex */
public final class o6 implements lp.b<l.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f21186a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f21187b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f21188c;

    public o6(lp.d dVar, lp.d dVar2, r9.n nVar) {
        this.f21186a = dVar;
        this.f21187b = dVar2;
        this.f21188c = nVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f21186a.get();
        OkHttpClient okHttpClient = this.f21187b.get();
        String str = this.f21188c.get();
        l.a aVar = (l.a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, l.a.class);
        ac.g.h(aVar);
        return aVar;
    }
}
