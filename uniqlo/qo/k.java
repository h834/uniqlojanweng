package qo;

import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.uniqlo.sg.catalogue.R;
import gk.o;
import ij.lj;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AllFiltersFragment.kt */
/* loaded from: classes2.dex */
public final class k extends ms.j implements Function1<gk.n, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f28701a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(a aVar) {
        super(1);
        this.f28701a = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(gk.n nVar) {
        Integer num;
        gk.n it = nVar;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.h == o.a.OFFLINE) {
            num = Integer.valueOf(R.string.text_no_internet_connection);
        } else {
            num = it.f14836b;
        }
        gk.n a10 = gk.n.a(it, num);
        a aVar = this.f28701a;
        lj ljVar = aVar.E0;
        if (ljVar != null) {
            CoordinatorLayout snackbarView = ljVar.K;
            Intrinsics.checkNotNullExpressionValue(snackbarView, "snackbarView");
            dm.y yVar = aVar.B0;
            if (yVar != null) {
                an.i1 i1Var = aVar.f28625y0;
                if (i1Var != null) {
                    lj.o.i(aVar, a10, snackbarView, yVar, i1Var, 0, false, 48);
                    return Unit.f21786a;
                }
                Intrinsics.k("networkStateObserver");
                throw null;
            }
            Intrinsics.k("searchFilterViewModel");
            throw null;
        }
        Intrinsics.k("binding");
        throw null;
    }
}
