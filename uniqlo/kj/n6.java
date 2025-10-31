package kj;

import kotlin.jvm.internal.Intrinsics;
import z8.l;

/* compiled from: RemoteModule_ProvideStoreBasketRemoteFactory.java */
/* loaded from: classes2.dex */
public final class n6 implements lp.b<z8.l> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<l.a> f21164a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<w7.b> f21165b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<w7.a> f21166c;

    public n6(lp.d dVar, lp.d dVar2, lp.d dVar3) {
        this.f21164a = dVar;
        this.f21165b = dVar2;
        this.f21166c = dVar3;
    }

    @Override // wr.a
    public final Object get() {
        l.a spaApi = this.f21164a.get();
        w7.b parameter = this.f21165b.get();
        w7.a apiErrorHandler = this.f21166c.get();
        Intrinsics.checkNotNullParameter(spaApi, "spaApi");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
        return new z8.l(spaApi, parameter, apiErrorHandler);
    }
}
