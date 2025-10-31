package kj;

import m8.e;
import okhttp3.OkHttpClient;

/* compiled from: ConditionalRemoteModule_ProvidePhAccountApiV1Factory.java */
/* loaded from: classes2.dex */
public final class w1 implements lp.b<e.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f21363a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f21364b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f21365c;

    public w1(lp.d dVar, lp.d dVar2, com.fastretailing.data.product.entity.local.k kVar) {
        this.f21363a = dVar;
        this.f21364b = dVar2;
        this.f21365c = kVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f21363a.get();
        OkHttpClient okHttpClient = this.f21364b.get();
        String str = this.f21365c.get();
        e.a aVar = (e.a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, e.a.class);
        ac.g.h(aVar);
        return aVar;
    }
}
