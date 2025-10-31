package kj;

import g8.c;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RemoteModule_ProvideLiveStationBannerRemoteFactory.java */
/* loaded from: classes2.dex */
public final class a6 implements lp.b<g8.c> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<c.a> f20881a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<w7.b> f20882b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<w7.a> f20883c;

    public a6(lp.d dVar, lp.d dVar2, lp.d dVar3) {
        this.f20881a = dVar;
        this.f20882b = dVar2;
        this.f20883c = dVar3;
    }

    @Override // wr.a
    public final Object get() {
        c.a liveStationApi = this.f20881a.get();
        w7.b parameter = this.f20882b.get();
        w7.a apiErrorHandler = this.f20883c.get();
        Intrinsics.checkNotNullParameter(liveStationApi, "liveStationApi");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
        return new g8.c(liveStationApi, parameter, apiErrorHandler);
    }
}
