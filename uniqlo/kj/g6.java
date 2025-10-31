package kj;

import n8.i;
import okhttp3.OkHttpClient;

/* compiled from: RemoteModule_ProvideOrderStatusApiFactory.java */
/* loaded from: classes2.dex */
public final class g6 implements lp.b<i.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f21010a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f21011b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f21012c;

    public g6(lp.d dVar, lp.d dVar2, com.fastretailing.data.product.entity.local.k kVar) {
        this.f21010a = dVar;
        this.f21011b = dVar2;
        this.f21012c = kVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f21010a.get();
        OkHttpClient okHttpClient = this.f21011b.get();
        String str = this.f21012c.get();
        i.a aVar = (i.a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, i.a.class);
        ac.g.h(aVar);
        return aVar;
    }
}
