package cg;

import ag.k0;
import android.app.Application;

/* compiled from: ApiClientModule_ProvidesApiClientFactory.java */
/* loaded from: classes2.dex */
public final class d implements rf.b<ag.c> {

    /* renamed from: a, reason: collision with root package name */
    public final c f7393a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<ag.p> f7394b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<Application> f7395c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a<k0> f7396d;

    public d(c cVar, wr.a aVar, bg.e eVar, bg.p pVar) {
        this.f7393a = cVar;
        this.f7394b = aVar;
        this.f7395c = eVar;
        this.f7396d = pVar;
    }

    @Override // wr.a
    public final Object get() {
        wr.a<ag.p> aVar = this.f7394b;
        Application application = this.f7395c.get();
        k0 k0Var = this.f7396d.get();
        c cVar = this.f7393a;
        return new ag.c(aVar, cVar.f7390a, application, cVar.f7392c, k0Var);
    }
}
