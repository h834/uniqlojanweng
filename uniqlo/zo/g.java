package zo;

import an.i1;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.uniqlo.sg.catalogue.R;
import gk.o;
import kotlin.jvm.internal.Intrinsics;
import zo.a;

/* compiled from: StoreListFilterBottomSheetDialog.kt */
/* loaded from: classes2.dex */
public final class g<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f39189a;

    public g(a aVar) {
        this.f39189a = aVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        gk.n it = (gk.n) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.h == o.a.OFFLINE) {
            a aVar = this.f39189a;
            gk.n a10 = gk.n.a(it, Integer.valueOf(R.string.text_no_internet_connection));
            a.C0552a c0552a = a.E0;
            a aVar2 = this.f39189a;
            CoordinatorLayout snackbarView = aVar2.D0().J;
            Intrinsics.checkNotNullExpressionValue(snackbarView, "snackbarView");
            pm.s sVar = aVar2.f39181z0;
            if (sVar != null) {
                i1 i1Var = aVar2.f39178w0;
                if (i1Var != null) {
                    lj.o.i(aVar, a10, snackbarView, sVar, i1Var, 0, false, 48);
                    return;
                } else {
                    Intrinsics.k("networkStateObserver");
                    throw null;
                }
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }
}
