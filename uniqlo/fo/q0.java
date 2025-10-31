package fo;

import android.graphics.Point;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import ij.mn;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import yr.h;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class q0 implements View.OnScrollChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14207a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Fragment f14208b;

    public /* synthetic */ q0(int i10, Fragment fragment) {
        this.f14207a = i10;
        this.f14208b = fragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnScrollChangeListener
    public final void onScrollChange(View view, int i10, int i11, int i12, int i13) {
        dn.b bVar;
        int i14 = this.f14207a;
        Fragment fragment = this.f14208b;
        switch (i14) {
            case 0:
                t0 this$0 = (t0) fragment;
                int i15 = t0.f14230b1;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.M0();
                View view2 = this$0.X0;
                if (view2 != null) {
                    wl.i1 i1Var = this$0.A0;
                    if (i1Var != null) {
                        if (i1Var.B.U3()) {
                            int[] iArr = new int[2];
                            view2.getLocationOnScreen(iArr);
                            boolean z10 = false;
                            int height = view2.getHeight() + new Point(iArr[0], iArr[1]).y;
                            boolean z11 = this$0.H0().f1036f;
                            yr.d dVar = this$0.U0;
                            int intValue = ((Number) ((Pair) dVar.getValue()).f21785b).intValue() / 25;
                            int intValue2 = ((Number) ((Pair) dVar.getValue()).f21785b).intValue();
                            if (height <= intValue2 - (intValue2 / 7) && intValue <= height) {
                                z10 = true;
                            }
                            if (z11 && !z10) {
                                this$0.H0().j();
                            } else if (!z11 && z10) {
                                try {
                                    h.a aVar = yr.h.f37737b;
                                    aj.h.u(this$0.H0(), view2);
                                    Unit unit = Unit.f21786a;
                                } catch (Throwable th2) {
                                    h.a aVar2 = yr.h.f37737b;
                                    yr.i.a(th2);
                                }
                            }
                        }
                    } else {
                        Intrinsics.k("productViewModel");
                        throw null;
                    }
                }
                mn mnVar = this$0.H0;
                if (mnVar != null) {
                    ViewPager imagePager = mnVar.E.F;
                    Intrinsics.checkNotNullExpressionValue(imagePager, "imagePager");
                    boolean I0 = this$0.I0(imagePager, i11);
                    if (I0 != this$0.I0(imagePager, i13)) {
                        if (I0) {
                            v1 v1Var = this$0.J0;
                            if (v1Var != null) {
                                v1Var.o();
                                return;
                            }
                            return;
                        }
                        v1 v1Var2 = this$0.J0;
                        if (v1Var2 != null && (bVar = v1Var2.f14369j) != null) {
                            bVar.c();
                            return;
                        }
                        return;
                    }
                    return;
                }
                Intrinsics.k("binding");
                throw null;
            default:
                com.uniqlo.ja.catalogue.view.mobile.web.a this$02 = (com.uniqlo.ja.catalogue.view.mobile.web.a) fragment;
                int i16 = com.uniqlo.ja.catalogue.view.mobile.web.a.T0;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                this$02.R0 = i10;
                if (i11 == 0) {
                    i11 = i13;
                }
                this$02.S0 = i11;
                return;
        }
    }
}
