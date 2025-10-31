package ws;

import org.jetbrains.annotations.NotNull;

/* compiled from: EventLoop.common.kt */
/* loaded from: classes2.dex */
public final class k2 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final ThreadLocal<c1> f34945a = new ThreadLocal<>();

    @NotNull
    public static c1 a() {
        ThreadLocal<c1> threadLocal = f34945a;
        c1 c1Var = threadLocal.get();
        if (c1Var == null) {
            g gVar = new g(Thread.currentThread());
            threadLocal.set(gVar);
            return gVar;
        }
        return c1Var;
    }
}
