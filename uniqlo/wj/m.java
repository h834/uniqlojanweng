package wj;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BarcodeReaderViewModel.kt */
/* loaded from: classes2.dex */
public final class m extends ms.j implements Function1<gk.o, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f34339a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(y yVar) {
        super(1);
        this.f34339a = yVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(gk.o oVar) {
        gk.o it = oVar;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f34339a.J.c(it.f14844c);
        return Unit.f21786a;
    }
}
