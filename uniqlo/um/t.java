package um;

import an.o1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreSelectionViewModel.kt */
/* loaded from: classes2.dex */
public final class t extends ms.j implements Function1<o1, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f32747a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(z zVar) {
        super(1);
        this.f32747a = zVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(o1 o1Var) {
        o1 it = o1Var;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f32747a.D.c(it);
        return Unit.f21786a;
    }
}
