package kj;

import j8.i;
import okhttp3.OkHttpClient;

/* compiled from: ConditionalRemoteModule_ProvideMappingRemoteV1ApiFactory.java */
/* loaded from: classes2.dex */
public final class p1 implements lp.b<i.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f21209a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f21210b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f21211c;

    public p1(lp.d dVar, lp.d dVar2, com.fastretailing.data.product.entity.local.k kVar) {
        this.f21209a = dVar;
        this.f21210b = dVar2;
        this.f21211c = kVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f21209a.get();
        OkHttpClient okHttpClient = this.f21210b.get();
        String str = this.f21211c.get();
        i.a aVar = (i.a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, i.a.class);
        ac.g.h(aVar);
        return aVar;
    }
}
