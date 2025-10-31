package kj;

import kotlin.jvm.internal.Intrinsics;
import u8.e;

/* compiled from: ConditionalRemoteModule_ProvideReviewRemoteV2Factory.java */
/* loaded from: classes2.dex */
public final class h2 implements lp.b<u8.e> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<e.a> f21030a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<w7.b> f21031b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<w7.a> f21032c;

    public h2(lp.d dVar, lp.d dVar2, lp.d dVar3) {
        this.f21030a = dVar;
        this.f21031b = dVar2;
        this.f21032c = dVar3;
    }

    @Override // wr.a
    public final Object get() {
        e.a api = this.f21030a.get();
        w7.b parameter = this.f21031b.get();
        w7.a apiErrorHandler = this.f21032c.get();
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
        return new u8.e(api, parameter, apiErrorHandler);
    }
}
