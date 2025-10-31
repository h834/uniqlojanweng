package kj;

import kotlin.jvm.internal.Intrinsics;
import s7.h;

/* compiled from: RemoteModule_ProvideCmsInfoRemoteV1Factory.java */
/* loaded from: classes2.dex */
public final class w5 implements lp.b<s7.h> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<h.a> f21369a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<w7.b> f21370b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<w7.a> f21371c;

    public w5(lp.d dVar, lp.d dVar2, lp.d dVar3) {
        this.f21369a = dVar;
        this.f21370b = dVar2;
        this.f21371c = dVar3;
    }

    @Override // wr.a
    public final Object get() {
        h.a api = this.f21369a.get();
        w7.b parameter = this.f21370b.get();
        w7.a apiErrorHandler = this.f21371c.get();
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
        return new s7.h(api, parameter, apiErrorHandler);
    }
}
