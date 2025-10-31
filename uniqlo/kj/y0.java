package kj;

import kotlin.jvm.internal.Intrinsics;
import v7.a;

/* compiled from: ConditionalRemoteModule_ProvideCollectionRemoteV1Factory.java */
/* loaded from: classes2.dex */
public final class y0 implements lp.b<v7.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<a.InterfaceC0471a> f21390a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<w7.b> f21391b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<w7.a> f21392c;

    public y0(lp.d dVar, lp.d dVar2, lp.d dVar3) {
        this.f21390a = dVar;
        this.f21391b = dVar2;
        this.f21392c = dVar3;
    }

    @Override // wr.a
    public final Object get() {
        a.InterfaceC0471a api = this.f21390a.get();
        w7.b parameter = this.f21391b.get();
        w7.a apiErrorHandler = this.f21392c.get();
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
        return new v7.a(api, parameter, apiErrorHandler);
    }
}
