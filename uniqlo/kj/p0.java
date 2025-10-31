package kj;

import okhttp3.OkHttpClient;
import p7.i;

/* compiled from: ConditionalRemoteModule_ProvideBasketQueueItApiFactory.java */
/* loaded from: classes2.dex */
public final class p0 implements lp.b<i.b> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f21206a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f21207b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f21208c;

    public p0(lp.d dVar, lp.d dVar2, com.fastretailing.data.product.entity.local.k kVar) {
        this.f21206a = dVar;
        this.f21207b = dVar2;
        this.f21208c = kVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f21206a.get();
        OkHttpClient okHttpClient = this.f21207b.get();
        String str = this.f21208c.get();
        i.b bVar = (i.b) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, i.b.class);
        ac.g.h(bVar);
        return bVar;
    }
}
