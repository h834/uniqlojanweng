package kj;

import h9.t0;
import okhttp3.OkHttpClient;

/* compiled from: RemoteModule_ProvidePaymentSPAApiFactory.java */
/* loaded from: classes2.dex */
public final class i6 implements lp.b<t0.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f21054a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f21055b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f21056c;

    public i6(lp.d dVar, lp.d dVar2, r9.n nVar) {
        this.f21054a = dVar;
        this.f21055b = dVar2;
        this.f21056c = nVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f21054a.get();
        OkHttpClient okHttpClient = this.f21055b.get();
        String str = this.f21056c.get();
        t0.a aVar = (t0.a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, t0.a.class);
        ac.g.h(aVar);
        return aVar;
    }
}
