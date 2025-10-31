package kj;

import okhttp3.OkHttpClient;
import v8.c0;

/* compiled from: ConditionalRemoteModule_ProvideSearchWebApiFactory.java */
/* loaded from: classes2.dex */
public final class m2 implements lp.b<c0.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f21134a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f21135b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f21136c;

    public m2(lp.d dVar, lp.d dVar2, r9.n nVar) {
        this.f21134a = dVar;
        this.f21135b = dVar2;
        this.f21136c = nVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f21134a.get();
        OkHttpClient okHttpClient = this.f21135b.get();
        String str = this.f21136c.get();
        c0.a aVar = (c0.a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, c0.a.class);
        ac.g.h(aVar);
        return aVar;
    }
}
