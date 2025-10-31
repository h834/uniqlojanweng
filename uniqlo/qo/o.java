package qo;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AllFiltersFragment.kt */
/* loaded from: classes2.dex */
public final class o extends ms.j implements Function1<an.o1, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f28726a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(a aVar) {
        super(1);
        this.f28726a = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(an.o1 o1Var) {
        dm.y yVar = this.f28726a.B0;
        if (yVar != null) {
            yVar.J();
            return Unit.f21786a;
        }
        Intrinsics.k("searchFilterViewModel");
        throw null;
    }
}
