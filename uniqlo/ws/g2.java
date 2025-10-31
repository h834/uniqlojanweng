package ws;

import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* compiled from: Executors.kt */
/* loaded from: classes2.dex */
public final class g2 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final d0 f34936a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final l<Unit> f34937b;

    public g2(@NotNull d0 d0Var, @NotNull m mVar) {
        this.f34936a = d0Var;
        this.f34937b = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f34937b.n(this.f34936a, Unit.f21786a);
    }
}
