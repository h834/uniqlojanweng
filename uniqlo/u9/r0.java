package u9;

import kotlin.jvm.internal.Intrinsics;
import vt.a;

/* compiled from: BankSelectionViewModel.kt */
/* loaded from: classes.dex */
public final class r0<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x0 f32443a;

    public r0(x0 x0Var) {
        this.f32443a = x0Var;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        h9.q qVar = this.f32443a.f32457p;
        qVar.getClass();
        a.C0488a c0488a = vt.a.f33658a;
        c0488a.a("PaymentDataManager::fetchBanks", new Object[0]);
        h9.t0 t0Var = qVar.f15692b;
        t0Var.getClass();
        c0488a.a("fetchBanks", new Object[0]);
        w7.b bVar = t0Var.f15735b;
        return ag.x.d(new ir.f(new ir.d(w7.s.f(t0Var.f15734a.k(bVar.B0(), bVar.getLocale(), true), t0Var.f15736c), h9.v.f15739a), new h9.w(qVar)), "ignoreElement(...)");
    }
}
