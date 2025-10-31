package kj;

import kotlin.jvm.internal.Intrinsics;
import z7.x;

/* compiled from: ConditionalRemoteModule_ProvideCouponRemoteV2Factory.java */
/* loaded from: classes2.dex */
public final class d1 implements lp.b<z7.x> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<x.a> f20934a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<w7.b> f20935b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<w7.a> f20936c;

    public d1(lp.d dVar, lp.d dVar2, lp.d dVar3) {
        this.f20934a = dVar;
        this.f20935b = dVar2;
        this.f20936c = dVar3;
    }

    @Override // wr.a
    public final Object get() {
        x.a spaApi = this.f20934a.get();
        w7.b parameter = this.f20935b.get();
        w7.a handler = this.f20936c.get();
        Intrinsics.checkNotNullParameter(spaApi, "spaApi");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(handler, "handler");
        return new z7.x(spaApi, parameter, handler);
    }
}
