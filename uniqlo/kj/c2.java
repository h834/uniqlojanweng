package kj;

import okhttp3.OkHttpClient;
import r8.x0;

/* compiled from: ConditionalRemoteModule_ProvideProductQueueItApiFactory.java */
/* loaded from: classes2.dex */
public final class c2 implements lp.b<x0.b> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f20916a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f20917b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f20918c;

    public c2(lp.d dVar, lp.d dVar2, com.fastretailing.data.product.entity.local.k kVar) {
        this.f20916a = dVar;
        this.f20917b = dVar2;
        this.f20918c = kVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f20916a.get();
        OkHttpClient okHttpClient = this.f20917b.get();
        String str = this.f20918c.get();
        x0.b bVar = (x0.b) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, x0.b.class);
        ac.g.h(bVar);
        return bVar;
    }
}
