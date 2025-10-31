package kj;

import okhttp3.OkHttpClient;
import v7.a;

/* compiled from: ConditionalRemoteModule_ProvideCollectionApiV1Factory.java */
/* loaded from: classes2.dex */
public final class x0 implements lp.b<a.InterfaceC0471a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f21374a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f21375b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f21376c;

    public x0(lp.d dVar, lp.d dVar2, com.fastretailing.data.product.entity.local.k kVar) {
        this.f21374a = dVar;
        this.f21375b = dVar2;
        this.f21376c = kVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f21374a.get();
        OkHttpClient okHttpClient = this.f21375b.get();
        String str = this.f21376c.get();
        a.InterfaceC0471a interfaceC0471a = (a.InterfaceC0471a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, a.InterfaceC0471a.class);
        ac.g.h(interfaceC0471a);
        return interfaceC0471a;
    }
}
