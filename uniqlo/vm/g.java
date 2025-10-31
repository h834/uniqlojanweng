package vm;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import xl.a1;

/* compiled from: StyleHintListViewModel.kt */
/* loaded from: classes2.dex */
public final class g extends ms.j implements Function1<a1, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f33526a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar) {
        super(1);
        this.f33526a = iVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(a1 a1Var) {
        a1 it = a1Var;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f33526a.f33533t.c(it.f35805a);
        return Unit.f21786a;
    }
}
