package kj;

import kotlin.jvm.internal.Intrinsics;
import x8.p;

/* compiled from: ConditionalRemoteModule_ProvideStoreRemoteV2Factory.java */
/* loaded from: classes2.dex */
public final class p2 implements lp.b<x8.p> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<p.a> f21212a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<w7.b> f21213b;

    public p2(lp.d dVar, lp.d dVar2) {
        this.f21212a = dVar;
        this.f21213b = dVar2;
    }

    @Override // wr.a
    public final Object get() {
        p.a api = this.f21212a.get();
        w7.b parameter = this.f21213b.get();
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        return new x8.p(api, parameter);
    }
}
