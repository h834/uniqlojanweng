package kj;

import kotlin.jvm.internal.Intrinsics;
import l7.g0;

/* compiled from: ConditionalRemoteModule_ProvideAccountRemoteV2Factory.java */
/* loaded from: classes2.dex */
public final class m0 implements lp.b<l7.g0> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<g0.a> f21128a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<w7.b> f21129b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<w7.a> f21130c;

    public m0(lp.d dVar, lp.d dVar2, lp.d dVar3) {
        this.f21128a = dVar;
        this.f21129b = dVar2;
        this.f21130c = dVar3;
    }

    @Override // wr.a
    public final Object get() {
        g0.a api = this.f21128a.get();
        w7.b parameter = this.f21129b.get();
        w7.a apiErrorHandler = this.f21130c.get();
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
        return new l7.g0(api, parameter, apiErrorHandler);
    }
}
