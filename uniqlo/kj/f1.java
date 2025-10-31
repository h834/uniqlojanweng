package kj;

import a8.w;
import okhttp3.OkHttpClient;

/* compiled from: ConditionalRemoteModule_ProvideDevicesRemoteV1ApiFactory.java */
/* loaded from: classes2.dex */
public final class f1 implements lp.b<w.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f20982a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f20983b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f20984c;

    public f1(lp.d dVar, lp.d dVar2, com.fastretailing.data.product.entity.local.k kVar) {
        this.f20982a = dVar;
        this.f20983b = dVar2;
        this.f20984c = kVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f20982a.get();
        OkHttpClient okHttpClient = this.f20983b.get();
        String str = this.f20984c.get();
        w.a aVar = (w.a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, w.a.class);
        ac.g.h(aVar);
        return aVar;
    }
}
