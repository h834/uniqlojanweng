package kj;

import m8.f;
import okhttp3.OkHttpClient;

/* compiled from: ConditionalRemoteModule_ProvidePhAccountWebApiV2Factory.java */
/* loaded from: classes2.dex */
public final class z1 implements lp.b<f.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f21406a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f21407b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f21408c;

    public z1(lp.d dVar, lp.d dVar2, r9.n nVar) {
        this.f21406a = dVar;
        this.f21407b = dVar2;
        this.f21408c = nVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f21406a.get();
        OkHttpClient okHttpClient = this.f21407b.get();
        String str = this.f21408c.get();
        f.a aVar = (f.a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, f.a.class);
        ac.g.h(aVar);
        return aVar;
    }
}
