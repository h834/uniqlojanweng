package qo;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AllFiltersFragment.kt */
/* loaded from: classes2.dex */
public final class j extends ms.j implements Function1<an.o1, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f28697a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(a aVar) {
        super(1);
        this.f28697a = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(an.o1 o1Var) {
        a aVar = this.f28697a;
        fn.a aVar2 = aVar.f28622v0;
        if (aVar2 != null) {
            aVar2.N(aVar, y8.c.O2O);
            return Unit.f21786a;
        }
        Intrinsics.k("navigator");
        throw null;
    }
}
