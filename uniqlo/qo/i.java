package qo;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AllFiltersFragment.kt */
/* loaded from: classes2.dex */
public final class i extends ms.j implements Function1<em.b, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f28693a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(a aVar) {
        super(1);
        this.f28693a = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(em.b bVar) {
        em.b bVar2 = bVar;
        Intrinsics.c(bVar2);
        int i10 = a.I0;
        a aVar = this.f28693a;
        a.B0(aVar, bVar2, aVar.E0(bVar2).y());
        return Unit.f21786a;
    }
}
