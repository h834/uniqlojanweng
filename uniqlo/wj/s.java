package wj;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BarcodeReaderViewModel.kt */
/* loaded from: classes2.dex */
public final class s extends ms.j implements Function1<a, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f34345a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(y yVar) {
        super(1);
        this.f34345a = yVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(a aVar) {
        a it = aVar;
        Intrinsics.checkNotNullParameter(it, "it");
        y yVar = this.f34345a;
        hj.a aVar2 = yVar.f34354t;
        String str = it.f34290b;
        String str2 = it.f34291c;
        if (str2 == null) {
            str2 = "";
        }
        hj.a.b(aVar2, "ProductScan", "Scan", str, 0L, str2, null, null, null, null, null, null, null, null, null, 131000);
        yVar.O.c(it);
        return Unit.f21786a;
    }
}
