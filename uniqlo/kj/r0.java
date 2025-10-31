package kj;

import kotlin.jvm.internal.Intrinsics;
import p7.j;

/* compiled from: ConditionalRemoteModule_ProvideBasketRemoteV2Factory.java */
/* loaded from: classes2.dex */
public final class r0 implements lp.b<p7.j> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<j.a> f21274a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<w7.b> f21275b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<w7.a> f21276c;

    public r0(lp.d dVar, lp.d dVar2, lp.d dVar3) {
        this.f21274a = dVar;
        this.f21275b = dVar2;
        this.f21276c = dVar3;
    }

    @Override // wr.a
    public final Object get() {
        j.a api = this.f21274a.get();
        w7.b parameter = this.f21275b.get();
        w7.a apiErrorHandler = this.f21276c.get();
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
        return new p7.j(api, parameter, apiErrorHandler);
    }
}
