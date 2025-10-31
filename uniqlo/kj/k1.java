package kj;

import e8.n;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConditionalRemoteModule_ProvideInventoryRemoteV1Factory.java */
/* loaded from: classes2.dex */
public final class k1 implements lp.b<e8.n> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<n.a> f21087a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<w7.b> f21088b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<w7.a> f21089c;

    public k1(lp.d dVar, lp.d dVar2, lp.d dVar3) {
        this.f21087a = dVar;
        this.f21088b = dVar2;
        this.f21089c = dVar3;
    }

    @Override // wr.a
    public final Object get() {
        n.a api = this.f21087a.get();
        w7.b parameter = this.f21088b.get();
        w7.a apiErrorHandler = this.f21089c.get();
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
        return new e8.n(api, parameter, apiErrorHandler);
    }
}
