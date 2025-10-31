package v9;

import i9.q1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CardRegistrationFragment.kt */
/* loaded from: classes.dex */
public final class g extends ms.j implements Function1<y9.g, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f33239a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(e eVar) {
        super(1);
        this.f33239a = eVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(y9.g gVar) {
        e eVar = this.f33239a;
        q1 q1Var = eVar.f33217j0;
        if (q1Var != null) {
            String valueOf = String.valueOf(q1Var.H.getText());
            q1 q1Var2 = eVar.f33217j0;
            if (q1Var2 != null) {
                if (valueOf.length() <= q1Var2.H.getSelectionStart()) {
                    q1 q1Var3 = eVar.f33217j0;
                    if (q1Var3 != null) {
                        q1Var3.K.requestFocus();
                    } else {
                        Intrinsics.k("binding");
                        throw null;
                    }
                }
                return Unit.f21786a;
            }
            Intrinsics.k("binding");
            throw null;
        }
        Intrinsics.k("binding");
        throw null;
    }
}
