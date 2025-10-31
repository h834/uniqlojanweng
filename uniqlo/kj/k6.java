package kj;

import kotlin.jvm.internal.Intrinsics;
import p8.a;

/* compiled from: RemoteModule_ProvidePersonalCheckOutRemoteFactory.java */
/* loaded from: classes2.dex */
public final class k6 implements lp.b<p8.a> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<a.InterfaceC0364a> f21096a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<w7.b> f21097b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<w7.a> f21098c;

    public k6(lp.d dVar, lp.d dVar2, lp.d dVar3) {
        this.f21096a = dVar;
        this.f21097b = dVar2;
        this.f21098c = dVar3;
    }

    @Override // wr.a
    public final Object get() {
        a.InterfaceC0364a api = this.f21096a.get();
        w7.b parameter = this.f21097b.get();
        w7.a apiErrorHandler = this.f21098c.get();
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
        return new p8.a(api, parameter, apiErrorHandler);
    }
}
