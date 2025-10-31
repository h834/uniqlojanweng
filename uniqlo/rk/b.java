package rk;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BottomNavigationViewModel.kt */
/* loaded from: classes2.dex */
public final class b extends ms.j implements Function1<em.a, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f29734a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar) {
        super(1);
        this.f29734a = dVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(em.a aVar) {
        cr.g d5;
        em.a it = aVar;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = it.f13286c;
        d dVar = this.f29734a;
        d5 = or.c.d(dVar.f29740d.K(), or.c.f26909b, new a(dVar, str));
        or.a.a(d5, dVar.G);
        return Unit.f21786a;
    }
}
