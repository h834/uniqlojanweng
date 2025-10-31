package kj;

import kotlin.jvm.internal.Intrinsics;
import v7.b;

/* compiled from: ConditionalRemoteModule_ProvideCollectionRemoteV2Factory.java */
/* loaded from: classes2.dex */
public final class z0 implements lp.b<v7.b> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<b.a> f21403a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<w7.b> f21404b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<w7.a> f21405c;

    public z0(lp.d dVar, lp.d dVar2, lp.d dVar3) {
        this.f21403a = dVar;
        this.f21404b = dVar2;
        this.f21405c = dVar3;
    }

    @Override // wr.a
    public final Object get() {
        b.a api = this.f21403a.get();
        w7.b parameter = this.f21404b.get();
        w7.a apiErrorHandler = this.f21405c.get();
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
        return new v7.b(api, parameter, apiErrorHandler);
    }
}
