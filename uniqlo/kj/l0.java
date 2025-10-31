package kj;

import kotlin.jvm.internal.Intrinsics;
import l7.f0;

/* compiled from: ConditionalRemoteModule_ProvideAccountRemoteV1Factory.java */
/* loaded from: classes2.dex */
public final class l0 implements lp.b<l7.f0> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<f0.a> f21105a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<a9.a> f21106b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<w7.b> f21107c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a<w7.a> f21108d;

    public l0(lp.d dVar, lp.d dVar2, lp.d dVar3, lp.d dVar4) {
        this.f21105a = dVar;
        this.f21106b = dVar2;
        this.f21107c = dVar3;
        this.f21108d = dVar4;
    }

    @Override // wr.a
    public final Object get() {
        f0.a api = this.f21105a.get();
        a9.a spaApi = this.f21106b.get();
        w7.b parameter = this.f21107c.get();
        w7.a apiErrorHandler = this.f21108d.get();
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(spaApi, "spaApi");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
        return new l7.f0(api, spaApi, parameter, apiErrorHandler);
    }
}
