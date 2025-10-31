package kj;

import kotlin.jvm.internal.Intrinsics;
import m8.f;

/* compiled from: ConditionalRemoteModule_ProvidePhAccountRemoteV2Factory.java */
/* loaded from: classes2.dex */
public final class y1 implements lp.b<m8.f> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<f.a> f21393a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<w7.b> f21394b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<w7.a> f21395c;

    public y1(lp.d dVar, lp.d dVar2, lp.d dVar3) {
        this.f21393a = dVar;
        this.f21394b = dVar2;
        this.f21395c = dVar3;
    }

    @Override // wr.a
    public final Object get() {
        f.a api = this.f21393a.get();
        w7.b parameter = this.f21394b.get();
        w7.a apiErrorHandler = this.f21395c.get();
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
        return new m8.f(api, parameter, apiErrorHandler);
    }
}
