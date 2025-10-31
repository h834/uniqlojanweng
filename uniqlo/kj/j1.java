package kj;

import e8.n;
import okhttp3.OkHttpClient;

/* compiled from: ConditionalRemoteModule_ProvideInventoryApiV1Factory.java */
/* loaded from: classes2.dex */
public final class j1 implements lp.b<n.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f21065a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f21066b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f21067c;

    public j1(lp.d dVar, lp.d dVar2, com.fastretailing.data.product.entity.local.k kVar) {
        this.f21065a = dVar;
        this.f21066b = dVar2;
        this.f21067c = kVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f21065a.get();
        OkHttpClient okHttpClient = this.f21066b.get();
        String str = this.f21067c.get();
        n.a aVar = (n.a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, n.a.class);
        ac.g.h(aVar);
        return aVar;
    }
}
