package kl;

import gk.o;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MessageHistoryViewModel.kt */
/* loaded from: classes2.dex */
public final class e extends ms.j implements Function1<gk.n, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f21439a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar) {
        super(1);
        this.f21439a = fVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(gk.n nVar) {
        Integer num;
        gk.n it = nVar;
        Intrinsics.checkNotNullParameter(it, "it");
        tr.b<d9.h> bVar = this.f21439a.f21442r;
        o.a aVar = it.h;
        if (aVar != null) {
            num = Integer.valueOf(aVar.getValue());
        } else {
            num = null;
        }
        bVar.c(new d9.k(num));
        return Unit.f21786a;
    }
}
