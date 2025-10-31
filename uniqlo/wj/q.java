package wj;

import an.o1;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BarcodeReaderViewModel.kt */
/* loaded from: classes2.dex */
public final class q extends ms.j implements Function1<List<? extends a>, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f34343a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(y yVar) {
        super(1);
        this.f34343a = yVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(List<? extends a> list) {
        List<? extends a> it = list;
        Intrinsics.checkNotNullParameter(it, "it");
        y yVar = this.f34343a;
        yVar.A.c(it);
        yVar.C.c(o1.f1589a);
        return Unit.f21786a;
    }
}
