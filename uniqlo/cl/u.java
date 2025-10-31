package cl;

import g9.h;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: NewWebLoginViewModel.kt */
/* loaded from: classes2.dex */
public final class u extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f7535a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(b0 b0Var) {
        super(0);
        this.f7535a = b0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        h.a aVar = this.f7535a.W.f14694b;
        if (aVar != null) {
            aVar.a("uniqlo_pay", "uniqlo_pay_withdrawal", "withdrawal_by_change_account_true");
        }
        return Unit.f21786a;
    }
}
