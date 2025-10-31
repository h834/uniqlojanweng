package kj;

import kotlin.jvm.internal.Intrinsics;
import m8.e;

/* compiled from: ConditionalRemoteModule_ProvidePhAccountRemoteV1Factory.java */
/* loaded from: classes2.dex */
public final class x1 implements lp.b<m8.e> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<e.a> f21377a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<w7.b> f21378b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<w7.a> f21379c;

    public x1(lp.d dVar, lp.d dVar2, lp.d dVar3) {
        this.f21377a = dVar;
        this.f21378b = dVar2;
        this.f21379c = dVar3;
    }

    @Override // wr.a
    public final Object get() {
        e.a api = this.f21377a.get();
        w7.b parameter = this.f21378b.get();
        w7.a apiErrorHandler = this.f21379c.get();
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
        return new m8.e(api, parameter, apiErrorHandler);
    }
}
