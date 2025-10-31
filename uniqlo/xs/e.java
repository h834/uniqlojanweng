package xs;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import ms.j;

/* compiled from: HandlerDispatcher.kt */
/* loaded from: classes2.dex */
public final class e extends j implements Function1<Throwable, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f36390a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f36391b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, d dVar) {
        super(1);
        this.f36390a = fVar;
        this.f36391b = dVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Throwable th2) {
        this.f36390a.f36392c.removeCallbacks(this.f36391b);
        return Unit.f21786a;
    }
}
