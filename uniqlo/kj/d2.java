package kj;

import kotlin.jvm.internal.Intrinsics;
import r8.x0;

/* compiled from: ConditionalRemoteModule_ProvideProductRemoteV1Factory.java */
/* loaded from: classes2.dex */
public final class d2 implements lp.b<r8.x0> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<x0.a> f20937a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<x0.b> f20938b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<w7.b> f20939c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a<w7.a> f20940d;

    /* renamed from: e, reason: collision with root package name */
    public final wr.a<r8.z0> f20941e;

    /* renamed from: f, reason: collision with root package name */
    public final wr.a<r8.a1> f20942f;

    public d2(lp.d dVar, lp.d dVar2, lp.d dVar3, lp.d dVar4, lp.d dVar5, lp.d dVar6) {
        this.f20937a = dVar;
        this.f20938b = dVar2;
        this.f20939c = dVar3;
        this.f20940d = dVar4;
        this.f20941e = dVar5;
        this.f20942f = dVar6;
    }

    @Override // wr.a
    public final Object get() {
        x0.a api = this.f20937a.get();
        x0.b queueItApi = this.f20938b.get();
        w7.b parameter = this.f20939c.get();
        w7.a apiErrorHandler = this.f20940d.get();
        r8.z0 productSpaApi = this.f20941e.get();
        r8.a1 productSpaApiV1 = this.f20942f.get();
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(queueItApi, "queueItApi");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
        Intrinsics.checkNotNullParameter(productSpaApi, "productSpaApi");
        Intrinsics.checkNotNullParameter(productSpaApiV1, "productSpaApiV1");
        return new r8.x0(api, queueItApi, parameter, apiErrorHandler, productSpaApi, productSpaApiV1);
    }
}
