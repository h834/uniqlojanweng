package ws;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: CancellableContinuationImpl.kt */
/* loaded from: classes2.dex */
public final class l1 extends j {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Function1<Throwable, Unit> f34948a;

    /* JADX WARN: Multi-variable type inference failed */
    public l1(@NotNull Function1<? super Throwable, Unit> function1) {
        this.f34948a = function1;
    }

    @Override // ws.k
    public final void g(Throwable th2) {
        this.f34948a.invoke(th2);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
        g(th2);
        return Unit.f21786a;
    }

    @NotNull
    public final String toString() {
        return "InvokeOnCancel[" + this.f34948a.getClass().getSimpleName() + '@' + k0.a(this) + ']';
    }
}
