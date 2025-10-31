package kj;

import okhttp3.OkHttpClient;
import p7.j;

/* compiled from: ConditionalRemoteModule_ProvideBasketWebApiFactory.java */
/* loaded from: classes2.dex */
public final class s0 implements lp.b<j.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f21290a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f21291b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f21292c;

    public s0(lp.d dVar, lp.d dVar2, r9.n nVar) {
        this.f21290a = dVar;
        this.f21291b = dVar2;
        this.f21292c = nVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f21290a.get();
        OkHttpClient okHttpClient = this.f21291b.get();
        String str = this.f21292c.get();
        j.a aVar = (j.a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, j.a.class);
        ac.g.h(aVar);
        return aVar;
    }
}
