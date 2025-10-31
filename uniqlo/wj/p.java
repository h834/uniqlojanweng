package wj;

import an.o1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zr.b0;

/* compiled from: BarcodeReaderViewModel.kt */
/* loaded from: classes2.dex */
public final class p extends ms.j implements Function1<Throwable, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f34342a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(y yVar) {
        super(1);
        this.f34342a = yVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Throwable th2) {
        Throwable it = th2;
        Intrinsics.checkNotNullParameter(it, "it");
        b0 b0Var = b0.f39229a;
        y yVar = this.f34342a;
        yVar.A.c(b0Var);
        yVar.C.c(o1.f1589a);
        return Unit.f21786a;
    }
}
