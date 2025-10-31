package kj;

import okhttp3.OkHttpClient;
import r8.y0;

/* compiled from: ConditionalRemoteModule_ProvideProductApiV2Factory.java */
/* loaded from: classes2.dex */
public final class b2 implements lp.b<y0.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f20896a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f20897b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f20898c;

    public b2(lp.d dVar, lp.d dVar2, r9.n nVar) {
        this.f20896a = dVar;
        this.f20897b = dVar2;
        this.f20898c = nVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f20896a.get();
        OkHttpClient okHttpClient = this.f20897b.get();
        String str = this.f20898c.get();
        y0.a aVar = (y0.a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, y0.a.class);
        ac.g.h(aVar);
        return aVar;
    }
}
