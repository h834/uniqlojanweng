package vm;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import xl.z0;

/* compiled from: StyleBookListViewModel.kt */
/* loaded from: classes2.dex */
public final class b extends ms.j implements Function1<z0, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f33504a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar) {
        super(1);
        this.f33504a = cVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(z0 z0Var) {
        z0 it = z0Var;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f33504a.f33506q.c(it.f36225a);
        return Unit.f21786a;
    }
}
