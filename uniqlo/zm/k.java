package zm;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: StartupUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class k extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f39105a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f39106b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(e eVar, boolean z10) {
        super(0);
        this.f39105a = eVar;
        this.f39106b = z10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        this.f39105a.p1(this.f39106b);
        return Unit.f21786a;
    }
}
