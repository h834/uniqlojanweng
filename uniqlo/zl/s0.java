package zl;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: ProductListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class s0 extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f38918a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f38919b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(j0 j0Var, boolean z10) {
        super(0);
        this.f38918a = j0Var;
        this.f38919b = z10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        j0 j0Var = this.f38918a;
        gk.a.G5(j0Var, j0Var.f38685j.J(Boolean.valueOf(this.f38919b), true), null, 3);
        return Unit.f21786a;
    }
}
