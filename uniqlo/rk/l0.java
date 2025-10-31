package rk;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HomeViewModel.kt */
/* loaded from: classes2.dex */
public final class l0 extends ms.j implements Function1<Integer, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u0 f29778a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f29779b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(u0 u0Var, int i10) {
        super(1);
        this.f29778a = u0Var;
        this.f29779b = i10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Integer num) {
        String str;
        Integer it = num;
        Intrinsics.checkNotNullParameter(it, "it");
        u0 u0Var = this.f29778a;
        boolean z10 = !u0Var.e0.isEmpty();
        l lVar = u0Var.f29849y;
        if (z10 && (str = u0Var.f29836h0) != null) {
            Integer b9 = lj.h.b(u0Var.e0, new k0(str));
            if (b9 != null) {
                lVar.B(u0Var.e0.get(b9.intValue()).f1160a);
                b9.intValue();
            } else {
                lVar.B(-1);
            }
        }
        lVar.g(this.f29779b);
        return Unit.f21786a;
    }
}
