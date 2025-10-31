package u9;

import an.o1;
import android.content.DialogInterface;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import wl.i1;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class b1 implements DialogInterface.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32361a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f32362b;

    public /* synthetic */ b1(Object obj, int i10) {
        this.f32361a = i10;
        this.f32362b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        Function0<Unit> function0;
        a1 a1Var;
        boolean z10;
        int i11 = this.f32361a;
        Object obj = this.f32362b;
        switch (i11) {
            case 0:
                c1 this$0 = (c1) obj;
                int i12 = c1.f32369y0;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                List<a1> list = this$0.f32371w0;
                int i13 = this$0.f32372x0;
                if (i13 >= 0 && i13 <= zr.p.d(list)) {
                    a1Var = list.get(i13);
                } else {
                    a1Var = a1.NONE;
                }
                a1 depositType = a1Var;
                Intrinsics.checkNotNullParameter(depositType, "<this>");
                a1 a1Var2 = a1.SAVINGS;
                if (depositType.compareTo(a1.CHECKING) <= 0 && depositType.compareTo(a1Var2) >= 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    d1 d1Var = this$0.f32370v0;
                    if (d1Var != null) {
                        Intrinsics.checkNotNullParameter(depositType, "depositType");
                        d1Var.f32376p.c(depositType);
                        return;
                    } else {
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                }
                return;
            case 1:
                co.b this$02 = (co.b) obj;
                int i14 = co.b.f7573x0;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                wj.y yVar = this$02.f7575w0;
                if (yVar != null) {
                    yVar.M.c(o1.f1589a);
                    return;
                } else {
                    Intrinsics.k("viewModel");
                    throw null;
                }
            case 2:
                fo.p this$03 = (fo.p) obj;
                int i15 = fo.p.A0;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                mk.v vVar = this$03.f14199x0;
                if (vVar != null) {
                    o1 o1Var = o1.f1589a;
                    vVar.C.c(o1Var);
                    i1 i1Var = this$03.f14198w0;
                    if (i1Var != null) {
                        i1Var.A3.c(o1Var);
                        pm.l0 l0Var = this$03.f14200y0;
                        if (l0Var != null) {
                            l0Var.f27654d0.c(o1Var);
                            tl.j jVar = this$03.f14201z0;
                            if (jVar != null) {
                                jVar.J.c(o1Var);
                                return;
                            } else {
                                Intrinsics.k("storeModeViewModel");
                                throw null;
                            }
                        }
                        Intrinsics.k("storeListViewModel");
                        throw null;
                    }
                    Intrinsics.k("productViewModel");
                    throw null;
                }
                Intrinsics.k("favoriteProductListViewModel");
                throw null;
            default:
                gk.n it = (gk.n) obj;
                Intrinsics.checkNotNullParameter(it, "$it");
                gk.o oVar = it.f14839e;
                if (oVar != null && (function0 = oVar.f14845d) != null) {
                    function0.invoke();
                    return;
                }
                return;
        }
    }
}
