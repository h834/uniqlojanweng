package kj;

import l7.f0;
import okhttp3.OkHttpClient;

/* compiled from: ConditionalRemoteModule_ProvideAccountRemoteV1ApiFactory.java */
/* loaded from: classes2.dex */
public final class k0 implements lp.b<f0.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f21084a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f21085b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f21086c;

    public k0(lp.d dVar, lp.d dVar2, com.fastretailing.data.product.entity.local.k kVar) {
        this.f21084a = dVar;
        this.f21085b = dVar2;
        this.f21086c = kVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f21084a.get();
        OkHttpClient okHttpClient = this.f21085b.get();
        String str = this.f21086c.get();
        f0.a aVar = (f0.a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, f0.a.class);
        ac.g.h(aVar);
        return aVar;
    }
}
