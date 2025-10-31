package fo;

import ij.mn;
import ij.ov;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductFragment.kt */
/* loaded from: classes2.dex */
public final class v0<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t0 f14362a;

    public v0(t0 t0Var) {
        this.f14362a = t0Var;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        zl.u uVar = (zl.u) ((HashMap) obj).get(zk.e.L4);
        Unit unit = null;
        t0 t0Var = this.f14362a;
        int i10 = 0;
        if (uVar != null) {
            if (uVar.f38946s) {
                mn mnVar = t0Var.H0;
                if (mnVar != null) {
                    zk.d dVar = t0Var.G0;
                    if (dVar != null) {
                        mnVar.p0(dVar);
                        mnVar.o0(uVar);
                        ov ovVar = mnVar.H;
                        ovVar.o0(0);
                        ovVar.D.getViewTreeObserver().addOnGlobalLayoutListener(new o0(mnVar, i10));
                    } else {
                        Intrinsics.k("liveStationBannerViewModel");
                        throw null;
                    }
                } else {
                    Intrinsics.k("binding");
                    throw null;
                }
            } else {
                int i11 = t0.f14230b1;
                t0Var.O0(false);
            }
            unit = Unit.f21786a;
        }
        if (unit == null) {
            int i12 = t0.f14230b1;
            t0Var.O0(false);
        }
    }
}
