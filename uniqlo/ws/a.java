package ws;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CompletionHandlerException;
import org.jetbrains.annotations.NotNull;
import ws.o1;

/* compiled from: AbstractCoroutine.kt */
/* loaded from: classes2.dex */
public abstract class a<T> extends t1 implements cs.a<T>, g0 {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final CoroutineContext f34890c;

    public a(@NotNull CoroutineContext coroutineContext, boolean z10) {
        super(z10);
        I((o1) coroutineContext.get(o1.b.f34963a));
        this.f34890c = coroutineContext.plus(this);
    }

    @Override // ws.t1
    public final void H(@NotNull CompletionHandlerException completionHandlerException) {
        f0.a(this.f34890c, completionHandlerException);
    }

    @Override // ws.t1
    @NotNull
    public String M() {
        return super.M();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ws.t1
    public final void P(Object obj) {
        boolean z10;
        if (obj instanceof w) {
            w wVar = (w) obj;
            Throwable th2 = wVar.f35005a;
            wVar.getClass();
            if (w.f35004b.get(wVar) != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            Y(th2, z10);
            return;
        }
        Z(obj);
    }

    public void X(Object obj) {
        q(obj);
    }

    @Override // cs.a
    @NotNull
    public final CoroutineContext getContext() {
        return this.f34890c;
    }

    @Override // ws.g0
    @NotNull
    public final CoroutineContext i() {
        return this.f34890c;
    }

    @Override // ws.t1, ws.o1
    public boolean isActive() {
        return super.isActive();
    }

    @Override // cs.a
    public final void resumeWith(@NotNull Object obj) {
        Throwable a10 = yr.h.a(obj);
        if (a10 != null) {
            obj = new w(a10, false);
        }
        Object L = L(obj);
        if (L == w1.f35009b) {
            return;
        }
        X(L);
    }

    @Override // ws.t1
    @NotNull
    public final String v() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    public void Z(T t7) {
    }

    public void Y(@NotNull Throwable th2, boolean z10) {
    }
}
