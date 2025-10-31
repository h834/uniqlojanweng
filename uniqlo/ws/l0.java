package ws;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import ws.d1;

/* compiled from: DefaultExecutor.kt */
/* loaded from: classes2.dex */
public final class l0 extends d1 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public static final l0 f34946r;

    /* renamed from: s, reason: collision with root package name */
    public static final long f34947s;

    static {
        Long l10;
        l0 l0Var = new l0();
        f34946r = l0Var;
        l0Var.L0(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l10 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l10 = 1000L;
        }
        f34947s = timeUnit.toNanos(l10.longValue());
    }

    @Override // ws.d1, ws.p0
    @NotNull
    public final y0 M(long j10, @NotNull l2 l2Var, @NotNull CoroutineContext coroutineContext) {
        long j11 = 0;
        if (j10 > 0) {
            if (j10 >= 9223372036854L) {
                j11 = Long.MAX_VALUE;
            } else {
                j11 = 1000000 * j10;
            }
        }
        if (j11 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            d1.b bVar = new d1.b(l2Var, j11 + nanoTime);
            V0(nanoTime, bVar);
            return bVar;
        }
        return b2.f34897a;
    }

    @Override // ws.e1
    @NotNull
    public final Thread P0() {
        Thread thread = _thread;
        if (thread == null) {
            synchronized (this) {
                thread = _thread;
                if (thread == null) {
                    thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                    _thread = thread;
                    thread.setDaemon(true);
                    thread.start();
                }
            }
        }
        return thread;
    }

    @Override // ws.e1
    public final void Q0(long j10, @NotNull d1.c cVar) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // ws.d1
    public final void S0(@NotNull Runnable runnable) {
        boolean z10;
        if (debugStatus == 4) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            super.S0(runnable);
            return;
        }
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    public final synchronized void W0() {
        boolean z10;
        int i10 = debugStatus;
        if (i10 != 2 && i10 != 3) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            return;
        }
        debugStatus = 3;
        d1.f34917i.set(this, null);
        d1.f34918p.set(this, null);
        notifyAll();
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        boolean z11;
        boolean z12;
        k2.f34945a.set(this);
        try {
            synchronized (this) {
                int i10 = debugStatus;
                if (i10 != 2 && i10 != 3) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    z11 = false;
                } else {
                    debugStatus = 1;
                    notifyAll();
                    z11 = true;
                }
            }
            if (!z11) {
                _thread = null;
                W0();
                if (!U0()) {
                    P0();
                    return;
                }
                return;
            }
            long j10 = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long N0 = N0();
                if (N0 == Long.MAX_VALUE) {
                    long nanoTime = System.nanoTime();
                    if (j10 == Long.MAX_VALUE) {
                        j10 = f34947s + nanoTime;
                    }
                    long j11 = j10 - nanoTime;
                    if (j11 <= 0) {
                        _thread = null;
                        W0();
                        if (!U0()) {
                            P0();
                            return;
                        }
                        return;
                    }
                    if (N0 > j11) {
                        N0 = j11;
                    }
                } else {
                    j10 = Long.MAX_VALUE;
                }
                if (N0 > 0) {
                    int i11 = debugStatus;
                    if (i11 != 2 && i11 != 3) {
                        z12 = false;
                    } else {
                        z12 = true;
                    }
                    if (z12) {
                        _thread = null;
                        W0();
                        if (!U0()) {
                            P0();
                            return;
                        }
                        return;
                    }
                    LockSupport.parkNanos(this, N0);
                }
            }
        } catch (Throwable th2) {
            _thread = null;
            W0();
            if (!U0()) {
                P0();
            }
            throw th2;
        }
    }

    @Override // ws.d1, ws.c1
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }
}
