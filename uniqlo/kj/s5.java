package kj;

import kotlin.jvm.internal.Intrinsics;
import q7.d;

/* compiled from: RemoteModule_ProvideBodygramRemoteFactory.java */
/* loaded from: classes2.dex */
public final class s5 implements lp.b<q7.d> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<d.a> f21309a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<w7.a> f21310b;

    public s5(lp.d dVar, lp.d dVar2) {
        this.f21309a = dVar;
        this.f21310b = dVar2;
    }

    @Override // wr.a
    public final Object get() {
        d.a api = this.f21309a.get();
        w7.a apiErrorHandler = this.f21310b.get();
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
        return new q7.d(api, apiErrorHandler);
    }
}
