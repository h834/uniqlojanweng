package u9;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: BankInputFormViewModel.kt */
/* loaded from: classes.dex */
public final class m<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f32424a;

    public m(i0 i0Var) {
        this.f32424a = i0Var;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        String token = (String) obj;
        Intrinsics.checkNotNullParameter(token, "it");
        i0 i0Var = this.f32424a;
        h9.q qVar = i0Var.f32404p;
        String bankCode = i0Var.M;
        qVar.getClass();
        Intrinsics.checkNotNullParameter(bankCode, "bankCode");
        Intrinsics.checkNotNullParameter(token, "token");
        g9.g gVar = qVar.f15699j;
        if (gVar != null) {
            ir.h hVar = new ir.h(gVar.b(token), new h9.u(qVar, bankCode));
            Intrinsics.checkNotNullExpressionValue(hVar, "flatMap(...)");
            return hVar;
        }
        Intrinsics.k("cspHelper");
        throw null;
    }
}
