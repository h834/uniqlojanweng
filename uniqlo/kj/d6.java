package kj;

import okhttp3.OkHttpClient;
import w8.h;

/* compiled from: RemoteModule_ProvideNotificationSettingApiFactory.java */
/* loaded from: classes2.dex */
public final class d6 implements lp.b<h.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f20946a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f20947b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f20948c;

    public d6(lp.d dVar, lp.d dVar2, r9.n nVar) {
        this.f20946a = dVar;
        this.f20947b = dVar2;
        this.f20948c = nVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f20946a.get();
        OkHttpClient okHttpClient = this.f20947b.get();
        String str = this.f20948c.get();
        h.a aVar = (h.a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, h.a.class);
        ac.g.h(aVar);
        return aVar;
    }
}
