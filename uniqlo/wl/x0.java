package wl;

import com.uniqlo.ja.catalogue.screen.common.NetworkNotAvailableException;
import gk.o;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class x0<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f34798a;

    public x0(e0 e0Var) {
        this.f34798a = e0Var;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        o.a aVar = o.a.INVENTORY;
        e0 e0Var = this.f34798a;
        e0Var.getClass();
        if (it instanceof NetworkNotAvailableException) {
            aVar = o.a.OFFLINE;
        }
        e0Var.O = null;
        e0Var.P.c(aVar);
    }
}
