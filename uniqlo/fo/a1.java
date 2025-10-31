package fo;

import bo.a;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductFragment.kt */
/* loaded from: classes2.dex */
public final class a1 implements a.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t0 f14026a;

    public a1(t0 t0Var) {
        this.f14026a = t0Var;
    }

    @Override // bo.a.b
    public final void onDismiss() {
        t0 t0Var = this.f14026a;
        if (lj.o.e(t0Var)) {
            wl.i1 i1Var = t0Var.A0;
            if (i1Var != null) {
                i1Var.R2.s(true);
                wl.i1 i1Var2 = t0Var.A0;
                if (i1Var2 != null) {
                    i1Var2.O();
                    return;
                } else {
                    Intrinsics.k("productViewModel");
                    throw null;
                }
            }
            Intrinsics.k("productViewModel");
            throw null;
        }
    }

    @Override // bo.a.b
    public final void a() {
    }

    @Override // bo.a.b
    public final void b() {
    }
}
