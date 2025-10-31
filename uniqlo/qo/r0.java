package qo;

import ij.e3;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: FilterItemCell.kt */
/* loaded from: classes2.dex */
public final class r0 extends ms.j implements Function1<an.o1, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k0 f28742a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e3 f28743b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ zl.m1 f28744c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(k0 k0Var, e3 e3Var, zl.m1 m1Var) {
        super(1);
        this.f28742a = k0Var;
        this.f28743b = e3Var;
        this.f28744c = m1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(an.o1 o1Var) {
        this.f28742a.C(this.f28743b, (List) lj.g.a(this.f28744c.H));
        return Unit.f21786a;
    }
}
