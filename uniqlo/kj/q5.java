package kj;

import kotlin.jvm.internal.Intrinsics;
import n7.c;

/* compiled from: RemoteModule_ProvideAffiliateRemoteFactory.java */
/* loaded from: classes2.dex */
public final class q5 implements lp.b<n7.c> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<c.a> f21260a;

    public q5(lp.d dVar) {
        this.f21260a = dVar;
    }

    @Override // wr.a
    public final Object get() {
        c.a api = this.f21260a.get();
        Intrinsics.checkNotNullParameter(api, "api");
        return new n7.c(api);
    }
}
