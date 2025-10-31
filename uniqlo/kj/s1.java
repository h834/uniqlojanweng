package kj;

import k8.m;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConditionalRemoteModule_ProvideMessageRemoteV1Factory.java */
/* loaded from: classes2.dex */
public final class s1 implements lp.b<k8.m> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<m.a> f21293a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<w7.b> f21294b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<w7.a> f21295c;

    public s1(lp.d dVar, lp.d dVar2, lp.d dVar3) {
        this.f21293a = dVar;
        this.f21294b = dVar2;
        this.f21295c = dVar3;
    }

    @Override // wr.a
    public final Object get() {
        m.a api = this.f21293a.get();
        w7.b parameter = this.f21294b.get();
        w7.a apiErrorHandler = this.f21295c.get();
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
        return new k8.m(api, parameter, apiErrorHandler);
    }
}
