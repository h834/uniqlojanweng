package kj;

import okhttp3.OkHttpClient;
import p7.i;

/* compiled from: ConditionalRemoteModule_ProvideBasketApiV1Factory.java */
/* loaded from: classes2.dex */
public final class o0 implements lp.b<i.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f21174a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f21175b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f21176c;

    public o0(lp.d dVar, lp.d dVar2, com.fastretailing.data.product.entity.local.k kVar) {
        this.f21174a = dVar;
        this.f21175b = dVar2;
        this.f21176c = kVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f21174a.get();
        OkHttpClient okHttpClient = this.f21175b.get();
        String str = this.f21176c.get();
        i.a aVar = (i.a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, i.a.class);
        ac.g.h(aVar);
        return aVar;
    }
}
