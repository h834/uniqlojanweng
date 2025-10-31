package kj;

import android.app.Application;
import kotlin.jvm.internal.Intrinsics;
import s7.j;

/* compiled from: ConditionalRemoteModule_ProvideCmsRemoteV1Factory.java */
/* loaded from: classes2.dex */
public final class u0 implements lp.b<s7.j> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<j.a> f21326a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<w7.b> f21327b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<w7.a> f21328c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a<Application> f21329d;

    public u0(lp.d dVar, lp.d dVar2, lp.d dVar3, lp.c cVar) {
        this.f21326a = dVar;
        this.f21327b = dVar2;
        this.f21328c = dVar3;
        this.f21329d = cVar;
    }

    @Override // wr.a
    public final Object get() {
        j.a api = this.f21326a.get();
        w7.b parameter = this.f21327b.get();
        w7.a apiErrorHandler = this.f21328c.get();
        Application application = this.f21329d.get();
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
        Intrinsics.checkNotNullParameter(application, "application");
        return new s7.j(api, parameter, apiErrorHandler);
    }
}
