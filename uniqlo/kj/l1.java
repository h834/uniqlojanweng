package kj;

import e8.o;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConditionalRemoteModule_ProvideInventoryRemoteV2Factory.java */
/* loaded from: classes2.dex */
public final class l1 implements lp.b<e8.o> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<o.a> f21109a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<w7.b> f21110b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<w7.a> f21111c;

    public l1(lp.d dVar, lp.d dVar2, lp.d dVar3) {
        this.f21109a = dVar;
        this.f21110b = dVar2;
        this.f21111c = dVar3;
    }

    @Override // wr.a
    public final Object get() {
        o.a spaApi = this.f21109a.get();
        w7.b parameter = this.f21110b.get();
        w7.a apiErrorHandler = this.f21111c.get();
        Intrinsics.checkNotNullParameter(spaApi, "spaApi");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
        return new e8.o(spaApi, parameter, apiErrorHandler);
    }
}
