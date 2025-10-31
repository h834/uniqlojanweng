package ws;

import org.jetbrains.annotations.NotNull;

/* compiled from: CompletableDeferred.kt */
/* loaded from: classes2.dex */
public final class u<T> extends t1 implements t<T> {
    public u(o1 o1Var) {
        super(true);
        I(o1Var);
    }

    @Override // ws.n0
    public final Object await(@NotNull cs.a<? super T> aVar) {
        Object r10 = r(aVar);
        ds.a aVar2 = ds.a.COROUTINE_SUSPENDED;
        return r10;
    }

    @Override // ws.n0
    public final T getCompleted() {
        return (T) A();
    }

    @Override // ws.n0
    @NotNull
    public final et.c<T> getOnAwait() {
        u1 u1Var = u1.f34997q;
        ms.c0.b(3, u1Var);
        v1 v1Var = v1.f35003q;
        ms.c0.b(3, v1Var);
        return new et.d(this, u1Var, v1Var);
    }

    @Override // ws.t
    public final boolean h0(@NotNull Throwable th2) {
        return K(new w(th2, false));
    }

    @Override // ws.t
    public final boolean i0(T t7) {
        return K(t7);
    }
}
