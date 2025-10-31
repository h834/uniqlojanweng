package tl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreModeViewModel.kt */
/* loaded from: classes2.dex */
public final class y extends ms.j implements Function1<tj.a, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f31770a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(j jVar) {
        super(1);
        this.f31770a = jVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(tj.a aVar) {
        tj.a it = aVar;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.f31711c) {
            j jVar = this.f31770a;
            Runnable runnable = jVar.U;
            if (runnable != null) {
                runnable.run();
            }
            jVar.U = null;
        }
        return Unit.f21786a;
    }
}
