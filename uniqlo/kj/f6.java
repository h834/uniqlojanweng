package kj;

import kotlin.jvm.internal.Intrinsics;
import n8.i;

/* compiled from: RemoteModule_ProvideOrderStateRemoteFactory.java */
/* loaded from: classes2.dex */
public final class f6 implements lp.b<n8.h> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<i.a> f20991a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<w7.b> f20992b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<w7.a> f20993c;

    public f6(lp.d dVar, lp.d dVar2, lp.d dVar3) {
        this.f20991a = dVar;
        this.f20992b = dVar2;
        this.f20993c = dVar3;
    }

    @Override // wr.a
    public final Object get() {
        i.a api = this.f20991a.get();
        w7.b parameter = this.f20992b.get();
        w7.a apiErrorHandler = this.f20993c.get();
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
        return new n8.i(api, parameter, apiErrorHandler);
    }
}
