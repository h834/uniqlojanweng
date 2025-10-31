package kj;

import h9.t0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RemoteModule_ProvidePaymentRemoteFactory.java */
/* loaded from: classes2.dex */
public final class h6 implements lp.b<h9.t0> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<t0.a> f21036a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<w7.b> f21037b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<w7.a> f21038c;

    public h6(lp.d dVar, lp.d dVar2, lp.d dVar3) {
        this.f21036a = dVar;
        this.f21037b = dVar2;
        this.f21038c = dVar3;
    }

    @Override // wr.a
    public final Object get() {
        t0.a spaApi = this.f21036a.get();
        w7.b parameter = this.f21037b.get();
        w7.a apiErrorHandler = this.f21038c.get();
        Intrinsics.checkNotNullParameter(spaApi, "spaApi");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
        return new h9.t0(spaApi, parameter, apiErrorHandler);
    }
}
