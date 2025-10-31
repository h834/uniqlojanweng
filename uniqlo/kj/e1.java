package kj;

import okhttp3.OkHttpClient;
import z7.x;

/* compiled from: ConditionalRemoteModule_ProvideCouponRemoteV2SpaApiFactory.java */
/* loaded from: classes2.dex */
public final class e1 implements lp.b<x.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f20958a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f20959b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f20960c;

    public e1(lp.d dVar, lp.d dVar2, r9.n nVar) {
        this.f20958a = dVar;
        this.f20959b = dVar2;
        this.f20960c = nVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f20958a.get();
        OkHttpClient okHttpClient = this.f20959b.get();
        String str = this.f20960c.get();
        x.a aVar = (x.a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, x.a.class);
        ac.g.h(aVar);
        return aVar;
    }
}
