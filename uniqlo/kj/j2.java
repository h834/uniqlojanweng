package kj;

import okhttp3.OkHttpClient;
import v8.b0;

/* compiled from: ConditionalRemoteModule_ProvideSearchApiV1Factory.java */
/* loaded from: classes2.dex */
public final class j2 implements lp.b<b0.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f21068a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f21069b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f21070c;

    public j2(lp.d dVar, lp.d dVar2, com.fastretailing.data.product.entity.local.k kVar) {
        this.f21068a = dVar;
        this.f21069b = dVar2;
        this.f21070c = kVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f21068a.get();
        OkHttpClient okHttpClient = this.f21069b.get();
        String str = this.f21070c.get();
        b0.a aVar = (b0.a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, b0.a.class);
        ac.g.h(aVar);
        return aVar;
    }
}
