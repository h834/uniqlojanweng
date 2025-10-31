package qo;

import am.e;
import ij.e3;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: FilterItemCell.kt */
/* loaded from: classes2.dex */
public final class n0 extends ms.j implements Function1<an.o1, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k0 f28722a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e3 f28723b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ zl.m1 f28724c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(k0 k0Var, e3 e3Var, zl.m1 m1Var) {
        super(1);
        this.f28722a = k0Var;
        this.f28723b = e3Var;
        this.f28724c = m1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(an.o1 o1Var) {
        boolean z10;
        String str;
        zl.m1 m1Var = this.f28724c;
        e.h hVar = (e.h) lj.g.a(m1Var.E);
        k0 k0Var = this.f28722a;
        k0Var.getClass();
        boolean z11 = true;
        if (hVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        e3 e3Var = this.f28723b;
        k0.z(e3Var, z10);
        String str2 = null;
        if (z10 && hVar != null) {
            str = hVar.f1257b;
        } else {
            str = null;
        }
        k0Var.f28706i = str;
        k0Var.F(e3Var);
        k0Var.A(e3Var, (e.h) lj.g.a(m1Var.F));
        e.h hVar2 = (e.h) lj.g.a(m1Var.G);
        if (hVar2 == null) {
            z11 = false;
        }
        k0.z(e3Var, z11);
        if (z11 && hVar2 != null) {
            str2 = hVar2.f1257b;
        }
        k0Var.f28708k = str2;
        k0Var.F(e3Var);
        return Unit.f21786a;
    }
}
