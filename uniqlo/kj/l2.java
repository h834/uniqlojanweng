package kj;

import kotlin.jvm.internal.Intrinsics;
import v8.c0;

/* compiled from: ConditionalRemoteModule_ProvideSearchRemoteV2Factory.java */
/* loaded from: classes2.dex */
public final class l2 implements lp.b<v8.c0> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<c0.a> f21112a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<w7.b> f21113b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<w7.a> f21114c;

    public l2(lp.d dVar, lp.d dVar2, lp.d dVar3) {
        this.f21112a = dVar;
        this.f21113b = dVar2;
        this.f21114c = dVar3;
    }

    @Override // wr.a
    public final Object get() {
        c0.a api = this.f21112a.get();
        w7.b parameter = this.f21113b.get();
        w7.a apiErrorHandler = this.f21114c.get();
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
        return new v8.c0(api, parameter, apiErrorHandler);
    }
}
