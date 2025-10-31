package h9;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaymentDataManager.kt */
/* loaded from: classes.dex */
public final class e0<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f15645a;

    public e0(q qVar) {
        this.f15645a = qVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        boolean z10;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        q qVar = this.f15645a;
        if (z10 && !qVar.q().isUnregistered()) {
            s0 s0Var = qVar.f15698i;
            if (s0Var != null) {
                s0Var.d(n9.j.UNREGISTERED.getText());
                y9.d failureType = y9.d.PAYMENT_INFORMATION_MISSING;
                Intrinsics.checkNotNullParameter(failureType, "failureType");
                qVar.F.c(failureType);
            } else {
                Intrinsics.k("local");
                throw null;
            }
        }
        g9.g gVar = qVar.f15699j;
        if (gVar != null) {
            return gVar.b(it);
        }
        Intrinsics.k("cspHelper");
        throw null;
    }
}
