package gm;

import d9.m;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ReviewViewModel.kt */
/* loaded from: classes2.dex */
public final class i extends ms.j implements Function1<Boolean, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f14925a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l lVar) {
        super(1);
        this.f14925a = lVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Boolean bool) {
        d9.h mVar;
        Boolean it = bool;
        Intrinsics.checkNotNullParameter(it, "it");
        tr.b<d9.h> bVar = this.f14925a.f14932t;
        if (!it.booleanValue()) {
            mVar = new d9.l();
        } else {
            mVar = new m();
        }
        bVar.c(mVar);
        return Unit.f21786a;
    }
}
