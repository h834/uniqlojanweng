package kj;

import kotlin.jvm.internal.Intrinsics;
import z7.w;

/* compiled from: ConditionalRemoteModule_ProvideCouponRemoteV1Factory.java */
/* loaded from: classes2.dex */
public final class c1 implements lp.b<z7.w> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<w.a> f20913a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<w7.b> f20914b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<w7.a> f20915c;

    public c1(lp.d dVar, lp.d dVar2, lp.d dVar3) {
        this.f20913a = dVar;
        this.f20914b = dVar2;
        this.f20915c = dVar3;
    }

    @Override // wr.a
    public final Object get() {
        w.a api = this.f20913a.get();
        w7.b parameter = this.f20914b.get();
        w7.a handler = this.f20915c.get();
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(handler, "handler");
        return new z7.w(api, parameter, handler);
    }
}
