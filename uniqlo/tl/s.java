package tl;

import an.o1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zr.b0;

/* compiled from: StoreModeViewModel.kt */
/* loaded from: classes2.dex */
public final class s extends ms.j implements Function1<Throwable, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f31764a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(j jVar) {
        super(1);
        this.f31764a = jVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Throwable th2) {
        Throwable it = th2;
        Intrinsics.checkNotNullParameter(it, "it");
        b0 b0Var = b0.f39229a;
        j jVar = this.f31764a;
        jVar.f31747x.c(b0Var);
        jVar.f31748y.c(o1.f1589a);
        return Unit.f21786a;
    }
}
