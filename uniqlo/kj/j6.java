package kj;

import okhttp3.OkHttpClient;
import p8.a;

/* compiled from: RemoteModule_ProvidePersonalCheckOutRemoteApiFactory.java */
/* loaded from: classes2.dex */
public final class j6 implements lp.b<a.InterfaceC0364a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p6> f21074a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<OkHttpClient> f21075b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f21076c;

    public j6(lp.d dVar, lp.d dVar2, r9.n nVar) {
        this.f21074a = dVar;
        this.f21075b = dVar2;
        this.f21076c = nVar;
    }

    @Override // wr.a
    public final Object get() {
        p6 p6Var = this.f21074a.get();
        OkHttpClient okHttpClient = this.f21075b.get();
        String str = this.f21076c.get();
        a.InterfaceC0364a interfaceC0364a = (a.InterfaceC0364a) a0.a.i(p6Var, "factory", okHttpClient, "okHttpClient", str, "baseUrl", okHttpClient, str, a.InterfaceC0364a.class);
        ac.g.h(interfaceC0364a);
        return interfaceC0364a;
    }
}
