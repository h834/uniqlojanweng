package wj;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BarcodeReaderViewModel.kt */
/* loaded from: classes2.dex */
public final class l extends ms.j implements Function1<xl.b, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f34338a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(y yVar) {
        super(1);
        this.f34338a = yVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(xl.b bVar) {
        xl.b it = bVar;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f34338a.G.c(it);
        return Unit.f21786a;
    }
}
