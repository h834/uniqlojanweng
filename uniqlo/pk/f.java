package pk;

import an.o1;
import hr.f0;
import hr.h0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import xl.y;

/* compiled from: FavoriteSelectionViewModel.kt */
/* loaded from: classes2.dex */
public final class f extends ms.j implements Function1<o1, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f27560a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f27561b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(k kVar, String str) {
        super(1);
        this.f27560a = kVar;
        this.f27561b = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(o1 o1Var) {
        o1 it = o1Var;
        Intrinsics.checkNotNullParameter(it, "it");
        k kVar = this.f27560a;
        wq.j<y> W0 = kVar.f27566p.W0();
        yq.j jVar = h.f27562a;
        W0.getClass();
        h0 r10 = new f0(W0, jVar).x(kVar.f27569s).r(kVar.f27568r);
        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
        or.a.a(or.c.h(r10, null, null, new i(kVar, this.f27561b), 3), kVar.f29715i);
        return Unit.f21786a;
    }
}
