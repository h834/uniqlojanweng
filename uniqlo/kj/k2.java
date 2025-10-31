package kj;

import kotlin.jvm.internal.Intrinsics;
import v8.b0;

/* compiled from: ConditionalRemoteModule_ProvideSearchRemoteV1Factory.java */
/* loaded from: classes2.dex */
public final class k2 implements lp.b<v8.b0> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<b0.a> f21090a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<w7.b> f21091b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<w7.a> f21092c;

    public k2(lp.d dVar, lp.d dVar2, lp.d dVar3) {
        this.f21090a = dVar;
        this.f21091b = dVar2;
        this.f21092c = dVar3;
    }

    @Override // wr.a
    public final Object get() {
        b0.a api = this.f21090a.get();
        w7.b parameter = this.f21091b.get();
        w7.a apiErrorHandler = this.f21092c.get();
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
        return new v8.b0(api, parameter, apiErrorHandler);
    }
}
