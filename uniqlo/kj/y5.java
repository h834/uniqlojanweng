package kj;

import h9.c;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RemoteModule_ProvideDocomoRemoteFactory.java */
/* loaded from: classes2.dex */
public final class y5 implements lp.b<h9.c> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<c.a> f21399a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<w7.a> f21400b;

    public y5(lp.d dVar, lp.d dVar2) {
        this.f21399a = dVar;
        this.f21400b = dVar2;
    }

    @Override // wr.a
    public final Object get() {
        c.a api = this.f21399a.get();
        w7.a apiErrorHandler = this.f21400b.get();
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
        return new h9.c(api, apiErrorHandler);
    }
}
