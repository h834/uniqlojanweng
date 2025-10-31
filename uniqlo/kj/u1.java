package kj;

import k8.m;
import okhttp3.OkHttpClient;

/* compiled from: ConditionalRemoteModule_ProvideMessageV1ApiFactory.java */
/* loaded from: classes2.dex */
public final class u1 implements lp.b<m.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f21330a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f21331b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f21332c;

    public u1(lp.d dVar, lp.d dVar2, com.fastretailing.data.product.entity.local.k kVar) {
        this.f21330a = dVar;
        this.f21331b = dVar2;
        this.f21332c = kVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f21330a.get();
        OkHttpClient okHttpClient = this.f21331b.get();
        String str = this.f21332c.get();
        m.a aVar = (m.a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, m.a.class);
        ac.g.h(aVar);
        return aVar;
    }
}
