package kj;

import okhttp3.OkHttpClient;
import x8.n;

/* compiled from: ConditionalRemoteModule_ProvideStoreRemoteV1ApiFactory.java */
/* loaded from: classes2.dex */
public final class n2 implements lp.b<n.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f21153a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f21154b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f21155c;

    public n2(lp.d dVar, lp.d dVar2, com.fastretailing.data.product.entity.local.k kVar) {
        this.f21153a = dVar;
        this.f21154b = dVar2;
        this.f21155c = kVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f21153a.get();
        OkHttpClient okHttpClient = this.f21154b.get();
        String str = this.f21155c.get();
        n.a aVar = (n.a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, n.a.class);
        ac.g.h(aVar);
        return aVar;
    }
}
