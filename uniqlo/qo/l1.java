package qo;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SingleFilterFragment.kt */
/* loaded from: classes2.dex */
public final class l1 extends ms.j implements Function1<an.o1, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1 f28715a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(h1 h1Var) {
        super(1);
        this.f28715a = h1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(an.o1 o1Var) {
        dm.y yVar = this.f28715a.f28687i0;
        if (yVar != null) {
            yVar.J();
            return Unit.f21786a;
        }
        Intrinsics.k("searchFilterViewModel");
        throw null;
    }
}
