package kj;

import j8.i;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConditionalRemoteModule_ProvideMappingRemoteV1Factory.java */
/* loaded from: classes2.dex */
public final class q1 implements lp.b<j8.i> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<i.a> f21252a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<w7.b> f21253b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<w7.a> f21254c;

    public q1(lp.d dVar, lp.d dVar2, lp.d dVar3) {
        this.f21252a = dVar;
        this.f21253b = dVar2;
        this.f21254c = dVar3;
    }

    @Override // wr.a
    public final Object get() {
        i.a api = this.f21252a.get();
        w7.b parameter = this.f21253b.get();
        w7.a handler = this.f21254c.get();
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(handler, "handler");
        return new j8.i(api, parameter, handler);
    }
}
