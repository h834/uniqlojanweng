package kj;

import okhttp3.OkHttpClient;
import z8.a;

/* compiled from: RemoteModule_ProvideStoreBasketCountApiFactory.java */
/* loaded from: classes2.dex */
public final class l6 implements lp.b<a.InterfaceC0545a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f21118a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f21119b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f21120c;

    public l6(lp.d dVar, lp.d dVar2, com.fastretailing.data.product.entity.local.k kVar) {
        this.f21118a = dVar;
        this.f21119b = dVar2;
        this.f21120c = kVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f21118a.get();
        OkHttpClient okHttpClient = this.f21119b.get();
        String str = this.f21120c.get();
        a.InterfaceC0545a interfaceC0545a = (a.InterfaceC0545a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, a.InterfaceC0545a.class);
        ac.g.h(interfaceC0545a);
        return interfaceC0545a;
    }
}
