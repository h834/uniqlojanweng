package kj;

import kotlin.jvm.internal.Intrinsics;
import p7.i;

/* compiled from: ConditionalRemoteModule_ProvideBasketRemoteV1Factory.java */
/* loaded from: classes2.dex */
public final class q0 implements lp.b<p7.i> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<i.a> f21248a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<i.b> f21249b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<w7.b> f21250c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a<w7.a> f21251d;

    public q0(lp.d dVar, lp.d dVar2, lp.d dVar3, lp.d dVar4) {
        this.f21248a = dVar;
        this.f21249b = dVar2;
        this.f21250c = dVar3;
        this.f21251d = dVar4;
    }

    @Override // wr.a
    public final Object get() {
        i.a api = this.f21248a.get();
        i.b queueItApi = this.f21249b.get();
        w7.b parameter = this.f21250c.get();
        w7.a apiErrorHandler = this.f21251d.get();
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(queueItApi, "queueItApi");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
        return new p7.i(api, queueItApi, parameter, apiErrorHandler);
    }
}
