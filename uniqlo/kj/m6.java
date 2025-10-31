package kj;

import kotlin.jvm.internal.Intrinsics;
import z8.a;

/* compiled from: RemoteModule_ProvideStoreBasketCountFactory.java */
/* loaded from: classes2.dex */
public final class m6 implements lp.b<z8.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<a.InterfaceC0545a> f21140a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<w7.b> f21141b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<w7.a> f21142c;

    public m6(lp.d dVar, lp.d dVar2, lp.d dVar3) {
        this.f21140a = dVar;
        this.f21141b = dVar2;
        this.f21142c = dVar3;
    }

    @Override // wr.a
    public final Object get() {
        a.InterfaceC0545a api = this.f21140a.get();
        w7.b parameter = this.f21141b.get();
        w7.a apiErrorHandler = this.f21142c.get();
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
        return new z8.a(api, parameter, apiErrorHandler);
    }
}
