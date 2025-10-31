package kj;

import okhttp3.OkHttpClient;
import u8.d;

/* compiled from: ConditionalRemoteModule_ProvideReviewApiV1Factory.java */
/* loaded from: classes2.dex */
public final class f2 implements lp.b<d.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f20985a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f20986b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f20987c;

    public f2(lp.d dVar, lp.d dVar2, com.fastretailing.data.product.entity.local.k kVar) {
        this.f20985a = dVar;
        this.f20986b = dVar2;
        this.f20987c = kVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f20985a.get();
        OkHttpClient okHttpClient = this.f20986b.get();
        String str = this.f20987c.get();
        d.a aVar = (d.a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, d.a.class);
        ac.g.h(aVar);
        return aVar;
    }
}
