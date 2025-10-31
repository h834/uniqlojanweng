package qo;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SingleFilterFragment.kt */
/* loaded from: classes2.dex */
public final class k1 extends ms.j implements Function1<Integer, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1 f28711a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(h1 h1Var) {
        super(1);
        this.f28711a = h1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Integer num) {
        Integer num2 = num;
        int i10 = h1.f28684n0;
        zl.m1 v02 = this.f28711a.v0();
        Intrinsics.c(num2);
        v02.T0.s(num2.intValue());
        return Unit.f21786a;
    }
}
