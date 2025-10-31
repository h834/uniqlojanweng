package kj;

import okhttp3.OkHttpClient;
import z7.w;

/* compiled from: ConditionalRemoteModule_ProvideCouponRemoteV1ApiFactory.java */
/* loaded from: classes2.dex */
public final class b1 implements lp.b<w.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f20893a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f20894b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f20895c;

    public b1(lp.d dVar, lp.d dVar2, com.fastretailing.data.product.entity.local.k kVar) {
        this.f20893a = dVar;
        this.f20894b = dVar2;
        this.f20895c = kVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f20893a.get();
        OkHttpClient okHttpClient = this.f20894b.get();
        String str = this.f20895c.get();
        w.a aVar = (w.a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, w.a.class);
        ac.g.h(aVar);
        return aVar;
    }
}
