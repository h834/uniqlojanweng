package kj;

import okhttp3.OkHttpClient;
import s7.k;

/* compiled from: ConditionalRemoteModule_ProvideCmsSpaApiV2Factory.java */
/* loaded from: classes2.dex */
public final class w0 implements lp.b<k.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f21360a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f21361b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f21362c;

    public w0(lp.d dVar, lp.d dVar2, r9.n nVar) {
        this.f21360a = dVar;
        this.f21361b = dVar2;
        this.f21362c = nVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f21360a.get();
        OkHttpClient okHttpClient = this.f21361b.get();
        String str = this.f21362c.get();
        k.a aVar = (k.a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, k.a.class);
        ac.g.h(aVar);
        return aVar;
    }
}
