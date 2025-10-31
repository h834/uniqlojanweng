package kj;

import kotlin.jvm.internal.Intrinsics;
import r7.c;

/* compiled from: RemoteModule_ProvideCertonaRemoteFactory.java */
/* loaded from: classes2.dex */
public final class u5 implements lp.b<r7.c> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<c.a> f21341a;

    public u5(lp.d dVar) {
        this.f21341a = dVar;
    }

    @Override // wr.a
    public final Object get() {
        c.a api = this.f21341a.get();
        Intrinsics.checkNotNullParameter(api, "api");
        return new r7.c(api);
    }
}
