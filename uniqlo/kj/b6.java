package kj;

import i8.e;
import okhttp3.OkHttpClient;

/* compiled from: RemoteModule_ProvideLoginApiFactory.java */
/* loaded from: classes2.dex */
public final class b6 implements lp.b<e.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f20902a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f20903b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f20904c;

    public b6(lp.d dVar, lp.d dVar2, com.fastretailing.data.product.entity.local.k kVar) {
        this.f20902a = dVar;
        this.f20903b = dVar2;
        this.f20904c = kVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f20902a.get();
        OkHttpClient okHttpClient = this.f20903b.get();
        String str = this.f20904c.get();
        e.a aVar = (e.a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, e.a.class);
        ac.g.h(aVar);
        return aVar;
    }
}
