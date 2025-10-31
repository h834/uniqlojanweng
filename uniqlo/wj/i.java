package wj;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: BarcodeReaderUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class i extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f34330a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f34331b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(g gVar, String str) {
        super(0);
        this.f34330a = gVar;
        this.f34331b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        this.f34330a.Q1(this.f34331b);
        return Unit.f21786a;
    }
}
