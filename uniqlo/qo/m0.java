package qo;

import am.e;
import ij.e3;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: FilterItemCell.kt */
/* loaded from: classes2.dex */
public final class m0 extends ms.j implements Function1<an.o1, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k0 f28717a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e3 f28718b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ zl.m1 f28719c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(k0 k0Var, e3 e3Var, zl.m1 m1Var) {
        super(1);
        this.f28717a = k0Var;
        this.f28718b = e3Var;
        this.f28719c = m1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(an.o1 o1Var) {
        this.f28717a.y(this.f28718b, (e.c) lj.g.a(this.f28719c.A));
        return Unit.f21786a;
    }
}
