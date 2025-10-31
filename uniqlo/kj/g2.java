package kj;

import kotlin.jvm.internal.Intrinsics;
import u8.d;

/* compiled from: ConditionalRemoteModule_ProvideReviewRemoteV1Factory.java */
/* loaded from: classes2.dex */
public final class g2 implements lp.b<u8.d> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<d.a> f21004a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<w7.b> f21005b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<w7.a> f21006c;

    public g2(lp.d dVar, lp.d dVar2, lp.d dVar3) {
        this.f21004a = dVar;
        this.f21005b = dVar2;
        this.f21006c = dVar3;
    }

    @Override // wr.a
    public final Object get() {
        d.a api = this.f21004a.get();
        w7.b parameter = this.f21005b.get();
        w7.a apiErrorHandler = this.f21006c.get();
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
        return new u8.d(api, parameter, apiErrorHandler);
    }
}
