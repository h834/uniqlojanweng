package ws;

import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* compiled from: JobSupport.kt */
/* loaded from: classes2.dex */
public final class r extends p1 implements q {

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final s f34968e;

    public r(@NotNull s sVar) {
        this.f34968e = sVar;
    }

    @Override // ws.q
    public final boolean e(@NotNull Throwable th2) {
        return m().w(th2);
    }

    @Override // ws.q
    @NotNull
    public final o1 getParent() {
        return m();
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
        l(th2);
        return Unit.f21786a;
    }

    @Override // ws.y
    public final void l(Throwable th2) {
        this.f34968e.u0(m());
    }
}
