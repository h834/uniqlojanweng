package kj;

import okhttp3.OkHttpClient;
import q7.d;

/* compiled from: RemoteModule_ProvideBodygramApiFactory.java */
/* loaded from: classes2.dex */
public final class r5 implements lp.b<d.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f21285a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f21286b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f21287c;

    public r5(lp.d dVar, lp.d dVar2, o9.w wVar) {
        this.f21285a = dVar;
        this.f21286b = dVar2;
        this.f21287c = wVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f21285a.get();
        OkHttpClient okHttpClient = this.f21286b.get();
        String str = this.f21287c.get();
        d.a aVar = (d.a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, d.a.class);
        ac.g.h(aVar);
        return aVar;
    }
}
