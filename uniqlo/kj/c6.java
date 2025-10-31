package kj;

import i8.e;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RemoteModule_ProvideLoginRemoteFactory.java */
/* loaded from: classes2.dex */
public final class c6 implements lp.b<i8.e> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<e.a> f20922a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<w7.b> f20923b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<w7.a> f20924c;

    public c6(lp.d dVar, lp.d dVar2, lp.d dVar3) {
        this.f20922a = dVar;
        this.f20923b = dVar2;
        this.f20924c = dVar3;
    }

    @Override // wr.a
    public final Object get() {
        e.a api = this.f20922a.get();
        w7.b parameter = this.f20923b.get();
        w7.a apiErrorHandler = this.f20924c.get();
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
        return new i8.e(api, parameter, apiErrorHandler);
    }
}
