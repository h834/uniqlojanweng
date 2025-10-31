package kj;

import okhttp3.OkHttpClient;
import u8.e;

/* compiled from: ConditionalRemoteModule_ProvideReviewWebApiFactory.java */
/* loaded from: classes2.dex */
public final class i2 implements lp.b<e.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f21048a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f21049b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f21050c;

    public i2(lp.d dVar, lp.d dVar2, r9.n nVar) {
        this.f21048a = dVar;
        this.f21049b = dVar2;
        this.f21050c = nVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f21048a.get();
        OkHttpClient okHttpClient = this.f21049b.get();
        String str = this.f21050c.get();
        e.a aVar = (e.a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, e.a.class);
        ac.g.h(aVar);
        return aVar;
    }
}
