package kj;

import okhttp3.OkHttpClient;
import r8.x0;

/* compiled from: ConditionalRemoteModule_ProvideProductApiV1Factory.java */
/* loaded from: classes2.dex */
public final class a2 implements lp.b<x0.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f20875a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f20876b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f20877c;

    public a2(lp.d dVar, lp.d dVar2, com.fastretailing.data.product.entity.local.k kVar) {
        this.f20875a = dVar;
        this.f20876b = dVar2;
        this.f20877c = kVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f20875a.get();
        OkHttpClient okHttpClient = this.f20876b.get();
        String str = this.f20877c.get();
        x0.a aVar = (x0.a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, x0.a.class);
        ac.g.h(aVar);
        return aVar;
    }
}
