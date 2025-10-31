package kj;

import k8.n;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConditionalRemoteModule_ProvideMessageRemoteV2Factory.java */
/* loaded from: classes2.dex */
public final class t1 implements lp.b<k8.n> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<n.a> f21316a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<w7.b> f21317b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<w7.a> f21318c;

    public t1(lp.d dVar, lp.d dVar2, lp.d dVar3) {
        this.f21316a = dVar;
        this.f21317b = dVar2;
        this.f21318c = dVar3;
    }

    @Override // wr.a
    public final Object get() {
        n.a api = this.f21316a.get();
        w7.b parameter = this.f21317b.get();
        w7.a apiErrorHandler = this.f21318c.get();
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
        return new k8.n(api, parameter, apiErrorHandler);
    }
}
