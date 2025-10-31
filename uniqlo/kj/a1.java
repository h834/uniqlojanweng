package kj;

import okhttp3.OkHttpClient;
import v7.b;

/* compiled from: ConditionalRemoteModule_ProvideCollectionSpaApiV2Factory.java */
/* loaded from: classes2.dex */
public final class a1 implements lp.b<b.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f20872a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f20873b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f20874c;

    public a1(lp.d dVar, lp.d dVar2, r9.n nVar) {
        this.f20872a = dVar;
        this.f20873b = dVar2;
        this.f20874c = nVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f20872a.get();
        OkHttpClient okHttpClient = this.f20873b.get();
        String str = this.f20874c.get();
        b.a aVar = (b.a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, b.a.class);
        ac.g.h(aVar);
        return aVar;
    }
}
