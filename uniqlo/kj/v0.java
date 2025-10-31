package kj;

import kotlin.jvm.internal.Intrinsics;
import s7.k;

/* compiled from: ConditionalRemoteModule_ProvideCmsRemoteV2Factory.java */
/* loaded from: classes2.dex */
public final class v0 implements lp.b<s7.k> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<k.a> f21343a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<w7.b> f21344b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<w7.a> f21345c;

    public v0(lp.d dVar, lp.d dVar2, lp.d dVar3) {
        this.f21343a = dVar;
        this.f21344b = dVar2;
        this.f21345c = dVar3;
    }

    @Override // wr.a
    public final Object get() {
        k.a api = this.f21343a.get();
        w7.b parameter = this.f21344b.get();
        w7.a apiErrorHandler = this.f21345c.get();
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
        return new s7.k(api, parameter, apiErrorHandler);
    }
}
