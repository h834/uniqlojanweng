package kj;

import g8.c;
import okhttp3.OkHttpClient;

/* compiled from: RemoteModule_ProvideLiveStationBannerApiFactory.java */
/* loaded from: classes2.dex */
public final class z5 implements lp.b<c.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f21412a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f21413b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f21414c;

    public z5(lp.d dVar, lp.d dVar2, com.fastretailing.data.product.entity.local.k kVar) {
        this.f21412a = dVar;
        this.f21413b = dVar2;
        this.f21414c = kVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f21412a.get();
        OkHttpClient okHttpClient = this.f21413b.get();
        String str = this.f21414c.get();
        c.a aVar = (c.a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, c.a.class);
        ac.g.h(aVar);
        return aVar;
    }
}
