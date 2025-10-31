package gk;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: BaseUseCase.kt */
/* loaded from: classes2.dex */
public final class d extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f14814a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function0<wq.b> f14815b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public d(a aVar, Function0<? extends wq.b> function0) {
        super(0);
        this.f14814a = aVar;
        this.f14815b = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        this.f14814a.H5(this.f14815b, false);
        return Unit.f21786a;
    }
}
