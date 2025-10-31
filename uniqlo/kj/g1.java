package kj;

import a8.w;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConditionalRemoteModule_ProvideDevicesRemoteV1Factory.java */
/* loaded from: classes2.dex */
public final class g1 implements lp.b<a8.w> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<w.a> f21000a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<w7.b> f21001b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f21002c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a<w7.a> f21003d;

    public g1(lp.d dVar, lp.d dVar2, lp.d dVar3, lp.d dVar4) {
        this.f21000a = dVar;
        this.f21001b = dVar2;
        this.f21002c = dVar3;
        this.f21003d = dVar4;
    }

    @Override // wr.a
    public final Object get() {
        w.a api = this.f21000a.get();
        w7.b parameter = this.f21001b.get();
        String clientId = this.f21002c.get();
        w7.a handler = this.f21003d.get();
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(handler, "handler");
        return new a8.w(api, parameter, clientId, handler);
    }
}
