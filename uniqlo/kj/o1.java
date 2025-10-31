package kj;

import f8.f;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConditionalRemoteModule_ProvideIqRemoteFactory.java */
/* loaded from: classes2.dex */
public final class o1 implements lp.b<f8.f> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<f.a> f21177a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<w7.b> f21178b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<w7.a> f21179c;

    public o1(lp.d dVar, lp.d dVar2, lp.d dVar3) {
        this.f21177a = dVar;
        this.f21178b = dVar2;
        this.f21179c = dVar3;
    }

    @Override // wr.a
    public final Object get() {
        f.a api = this.f21177a.get();
        w7.b apiParameter = this.f21178b.get();
        w7.a handler = this.f21179c.get();
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        Intrinsics.checkNotNullParameter(handler, "handler");
        return new f8.f(api, apiParameter, handler);
    }
}
