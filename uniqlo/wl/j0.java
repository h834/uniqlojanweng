package wl;

import com.uniqlo.ja.catalogue.screen.common.NetworkNotAvailableException;
import gk.o;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class j0<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f34715a;

    public j0(e0 e0Var) {
        this.f34715a = e0Var;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!this.f34715a.U.f36365b) {
            this.f34715a.U.d();
        }
        e0 e0Var = this.f34715a;
        o.a aVar = o.a.GPS;
        e0Var.getClass();
        if (it instanceof NetworkNotAvailableException) {
            aVar = o.a.OFFLINE;
        }
        e0Var.O = null;
        e0Var.P.c(aVar);
    }
}
