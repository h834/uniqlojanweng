package kj;

import n7.c;
import okhttp3.OkHttpClient;

/* compiled from: RemoteModule_ProvideAffiliateRemoteApiFactory.java */
/* loaded from: classes2.dex */
public final class p5 implements lp.b<c.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f21216a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f21217b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f21218c;

    public p5(lp.d dVar, lp.d dVar2, com.fastretailing.data.product.entity.local.k kVar) {
        this.f21216a = dVar;
        this.f21217b = dVar2;
        this.f21218c = kVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f21216a.get();
        OkHttpClient okHttpClient = this.f21217b.get();
        String str = this.f21218c.get();
        c.a aVar = (c.a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, c.a.class);
        ac.g.h(aVar);
        return aVar;
    }
}
