package kj;

import a8.x;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConditionalRemoteModule_ProvideDevicesRemoteV2Factory.java */
/* loaded from: classes2.dex */
public final class h1 implements lp.b<a8.x> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<x.a> f21026a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<w7.b> f21027b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<String> f21028c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a<w7.a> f21029d;

    public h1(lp.d dVar, lp.d dVar2, lp.d dVar3, lp.d dVar4) {
        this.f21026a = dVar;
        this.f21027b = dVar2;
        this.f21028c = dVar3;
        this.f21029d = dVar4;
    }

    @Override // wr.a
    public final Object get() {
        x.a api = this.f21026a.get();
        w7.b parameter = this.f21027b.get();
        String clientId = this.f21028c.get();
        w7.a handler = this.f21029d.get();
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(handler, "handler");
        return new a8.x(api, parameter, clientId, handler);
    }
}
