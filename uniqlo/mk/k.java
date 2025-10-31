package mk;

import com.fastretailing.data.common.ApiException;
import gk.o;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FavoriteProductListViewModel.kt */
/* loaded from: classes2.dex */
public final class k<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f23269a;

    public k(v vVar) {
        this.f23269a = vVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        boolean z10;
        String str;
        gk.o it = (gk.o) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.f14845d != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean z11 = z10;
        v vVar = this.f23269a;
        Integer u = vVar.u(it);
        gk.o oVar = vVar.f29713e;
        if (oVar != null) {
            Throwable th2 = oVar.f14842a;
            if (th2 instanceof ApiException) {
                str = String.valueOf(((ApiException) th2).f7977a);
                return new gk.n(z11, u, str, rj.a.t(it.f14846e), vVar.f29713e, (o.b) null, 96);
            }
        }
        str = null;
        return new gk.n(z11, u, str, rj.a.t(it.f14846e), vVar.f29713e, (o.b) null, 96);
    }
}
