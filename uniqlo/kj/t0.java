package kj;

import okhttp3.OkHttpClient;
import s7.j;

/* compiled from: ConditionalRemoteModule_ProvideCmsApiV1Factory.java */
/* loaded from: classes2.dex */
public final class t0 implements lp.b<j.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f21313a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f21314b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f21315c;

    public t0(lp.d dVar, lp.d dVar2, com.fastretailing.data.product.entity.local.k kVar) {
        this.f21313a = dVar;
        this.f21314b = dVar2;
        this.f21315c = kVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f21313a.get();
        OkHttpClient okHttpClient = this.f21314b.get();
        String str = this.f21315c.get();
        j.a aVar = (j.a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, j.a.class);
        ac.g.h(aVar);
        return aVar;
    }
}
