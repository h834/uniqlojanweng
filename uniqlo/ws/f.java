package ws;

import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Builders.kt */
/* loaded from: classes2.dex */
public final class f<T> extends a<T> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final Thread f34931d;

    /* renamed from: e, reason: collision with root package name */
    public final c1 f34932e;

    public f(@NotNull CoroutineContext coroutineContext, @NotNull Thread thread, c1 c1Var) {
        super(coroutineContext, true);
        this.f34931d = thread;
        this.f34932e = c1Var;
    }

    @Override // ws.t1
    public final void q(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.f34931d;
        if (!Intrinsics.a(currentThread, thread)) {
            LockSupport.unpark(thread);
        }
    }
}
