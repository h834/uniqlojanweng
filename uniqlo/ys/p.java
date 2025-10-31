package ys;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import ws.f0;

/* compiled from: Produce.kt */
/* loaded from: classes2.dex */
public final class p<E> extends g<E> implements q<E> {
    public p(@NotNull CoroutineContext coroutineContext, @NotNull b bVar) {
        super(coroutineContext, bVar);
    }

    @Override // ws.a
    public final void Y(@NotNull Throwable th2, boolean z10) {
        if (!this.f37800d.h(th2) && !z10) {
            f0.a(this.f34890c, th2);
        }
    }

    @Override // ws.a
    public final void Z(Unit unit) {
        this.f37800d.h(null);
    }

    @Override // ws.a, ws.t1, ws.o1
    public final boolean isActive() {
        return super.isActive();
    }

    @Override // ys.q
    public final p d() {
        return this;
    }
}
