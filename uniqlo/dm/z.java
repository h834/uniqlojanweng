package dm;

import am.e;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zl.m1;

/* compiled from: SearchFilterViewModel.kt */
/* loaded from: classes2.dex */
public final class z extends ms.j implements Function1<am.f, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f12133a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m1 f12134b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List<e.a> f12135c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ am.e f12136d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(y yVar, m1 m1Var, List<e.a> list, am.e eVar) {
        super(1);
        this.f12133a = yVar;
        this.f12134b = m1Var;
        this.f12135c = list;
        this.f12136d = eVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(am.f fVar) {
        int i10;
        int i11;
        am.e eVar;
        am.f it = fVar;
        Intrinsics.checkNotNullParameter(it, "it");
        y yVar = this.f12133a;
        h1.q qVar = yVar.f12110d0;
        Integer num = it.f1259b;
        int i12 = 0;
        if (num != null) {
            i10 = num.intValue();
        } else {
            i10 = 0;
        }
        qVar.s(i10);
        Integer num2 = it.f1259b;
        if (num2 != null) {
            i11 = num2.intValue();
        } else {
            i11 = 0;
        }
        m1 m1Var = this.f12134b;
        am.e eVar2 = it.f1261d;
        if (i11 > 0 && m1Var != null) {
            m1Var.f38755d0 = eVar2;
        }
        if (m1Var != null) {
            m1Var.e0 = num2;
        }
        if (eVar2 != null) {
            if (num2 != null) {
                i12 = num2.intValue();
            }
            List<e.a> list = this.f12135c;
            if (i12 > 0) {
                yVar.D(eVar2, list);
            } else {
                if (m1Var == null || (eVar = m1Var.f38755d0) == null) {
                    eVar = this.f12136d;
                }
                if (eVar != null) {
                    yVar.D(eVar, list);
                }
            }
        }
        if (m1Var != null) {
            m1Var.e0 = Integer.valueOf(yVar.f12110d0.f15072b);
        }
        return Unit.f21786a;
    }
}
