package kj;

import kotlin.jvm.internal.Intrinsics;
import r8.y0;

/* compiled from: ConditionalRemoteModule_ProvideProductRemoteV2Factory.java */
/* loaded from: classes2.dex */
public final class e2 implements lp.b<r8.y0> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<y0.a> f20961a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<r8.z0> f20962b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<w7.b> f20963c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a<w7.a> f20964d;

    /* renamed from: e, reason: collision with root package name */
    public final wr.a<r8.b1> f20965e;

    public e2(lp.d dVar, lp.d dVar2, lp.d dVar3, lp.d dVar4, lp.d dVar5) {
        this.f20961a = dVar;
        this.f20962b = dVar2;
        this.f20963c = dVar3;
        this.f20964d = dVar4;
        this.f20965e = dVar5;
    }

    @Override // wr.a
    public final Object get() {
        y0.a api = this.f20961a.get();
        r8.z0 productSpaApi = this.f20962b.get();
        w7.b parameter = this.f20963c.get();
        w7.a apiErrorHandler = this.f20964d.get();
        r8.b1 productSpaApiV2 = this.f20965e.get();
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(productSpaApi, "productSpaApi");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
        Intrinsics.checkNotNullParameter(productSpaApiV2, "productSpaApiV2");
        return new r8.y0(productSpaApi, parameter, apiErrorHandler, productSpaApiV2);
    }
}
