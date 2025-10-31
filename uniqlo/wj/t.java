package wj;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: BarcodeReaderViewModel.kt */
/* loaded from: classes2.dex */
public final class t extends ms.j implements Function1<a, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f34346a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(y yVar) {
        super(1);
        this.f34346a = yVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(a aVar) {
        this.f34346a.B.c(new Pair<>(-99, aVar));
        return Unit.f21786a;
    }
}
