package gm;

import gk.o;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReviewViewModel.kt */
/* loaded from: classes2.dex */
public final class j extends ms.j implements Function1<o, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f14926a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(l lVar) {
        super(1);
        this.f14926a = lVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(o oVar) {
        o it = oVar;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f14926a.f14932t.c(new d9.k(Integer.valueOf(it.f14844c.getValue())));
        return Unit.f21786a;
    }
}
