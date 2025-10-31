package kj;

import kotlin.jvm.internal.Intrinsics;
import x8.n;

/* compiled from: ConditionalRemoteModule_ProvideStoreRemoteV1Factory.java */
/* loaded from: classes2.dex */
public final class o2 implements lp.b<x8.n> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<n.a> f21180a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<w7.b> f21181b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<w7.a> f21182c;

    public o2(lp.d dVar, lp.d dVar2, lp.d dVar3) {
        this.f21180a = dVar;
        this.f21181b = dVar2;
        this.f21182c = dVar3;
    }

    @Override // wr.a
    public final Object get() {
        n.a api = this.f21180a.get();
        w7.b parameter = this.f21181b.get();
        w7.a apiErrorHandler = this.f21182c.get();
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
        return new x8.n(api, zr.l0.d(), parameter, apiErrorHandler);
    }
}
