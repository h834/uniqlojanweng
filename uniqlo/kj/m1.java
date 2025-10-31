package kj;

import e8.o;
import okhttp3.OkHttpClient;

/* compiled from: ConditionalRemoteModule_ProvideInventorySpaApiV2Factory.java */
/* loaded from: classes2.dex */
public final class m1 implements lp.b<o.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f21131a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f21132b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f21133c;

    public m1(lp.d dVar, lp.d dVar2, r9.n nVar) {
        this.f21131a = dVar;
        this.f21132b = dVar2;
        this.f21133c = nVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f21131a.get();
        OkHttpClient okHttpClient = this.f21132b.get();
        String str = this.f21133c.get();
        o.a aVar = (o.a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, o.a.class);
        ac.g.h(aVar);
        return aVar;
    }
}
