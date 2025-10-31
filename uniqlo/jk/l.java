package jk;

import com.uniqlo.ja.catalogue.screen.common.NetworkNotAvailableException;
import gk.o;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CouponListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class l<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f20362a;

    public l(j jVar) {
        this.f20362a = jVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        o.a aVar;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof NetworkNotAvailableException) {
            aVar = o.a.OFFLINE;
        } else {
            aVar = o.a.LINKAGE;
        }
        o.c cVar = o.c.RETRY;
        j jVar = this.f20362a;
        jVar.C5(new gk.o(it, null, aVar, new k(jVar), cVar, 2));
    }
}
