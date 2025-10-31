package kj;

import k8.n;
import okhttp3.OkHttpClient;

/* compiled from: ConditionalRemoteModule_ProvideMessageV2WebApiFactory.java */
/* loaded from: classes2.dex */
public final class v1 implements lp.b<n.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f21346a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f21347b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f21348c;

    public v1(lp.d dVar, lp.d dVar2, r9.n nVar) {
        this.f21346a = dVar;
        this.f21347b = dVar2;
        this.f21348c = nVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f21346a.get();
        OkHttpClient okHttpClient = this.f21347b.get();
        String str = this.f21348c.get();
        n.a aVar = (n.a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, n.a.class);
        ac.g.h(aVar);
        return aVar;
    }
}
