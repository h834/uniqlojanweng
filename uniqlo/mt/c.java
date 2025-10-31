package mt;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AsyncTimeout.kt */
/* loaded from: classes2.dex */
public class c extends e0 {

    @NotNull
    public static final ReentrantLock h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public static final Condition f23724i;

    /* renamed from: j, reason: collision with root package name */
    public static final long f23725j;

    /* renamed from: k, reason: collision with root package name */
    public static final long f23726k;

    /* renamed from: l, reason: collision with root package name */
    public static c f23727l;

    /* renamed from: e, reason: collision with root package name */
    public boolean f23728e;

    /* renamed from: f, reason: collision with root package name */
    public c f23729f;

    /* renamed from: g, reason: collision with root package name */
    public long f23730g;

    /* compiled from: AsyncTimeout.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        public static c a() {
            c cVar = c.f23727l;
            Intrinsics.c(cVar);
            c cVar2 = cVar.f23729f;
            if (cVar2 == null) {
                long nanoTime = System.nanoTime();
                c.f23724i.await(c.f23725j, TimeUnit.MILLISECONDS);
                c cVar3 = c.f23727l;
                Intrinsics.c(cVar3);
                if (cVar3.f23729f != null || System.nanoTime() - nanoTime < c.f23726k) {
                    return null;
                }
                return c.f23727l;
            }
            long nanoTime2 = cVar2.f23730g - System.nanoTime();
            if (nanoTime2 > 0) {
                c.f23724i.await(nanoTime2, TimeUnit.NANOSECONDS);
                return null;
            }
            c cVar4 = c.f23727l;
            Intrinsics.c(cVar4);
            cVar4.f23729f = cVar2.f23729f;
            cVar2.f23729f = null;
            return cVar2;
        }
    }

    /* compiled from: AsyncTimeout.kt */
    /* loaded from: classes2.dex */
    public static final class b extends Thread {
        public b() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            ReentrantLock reentrantLock;
            c a10;
            while (true) {
                try {
                    reentrantLock = c.h;
                    reentrantLock.lock();
                    try {
                        a10 = a.a();
                    } finally {
                        reentrantLock.unlock();
                    }
                } catch (InterruptedException unused) {
                }
                if (a10 == c.f23727l) {
                    c.f23727l = null;
                    return;
                }
                Unit unit = Unit.f21786a;
                reentrantLock.unlock();
                if (a10 != null) {
                    a10.k();
                }
            }
        }
    }

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        h = reentrantLock;
        Condition newCondition = reentrantLock.newCondition();
        Intrinsics.checkNotNullExpressionValue(newCondition, "lock.newCondition()");
        f23724i = newCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f23725j = millis;
        f23726k = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    public final void h() {
        c cVar;
        long j10 = this.f23739c;
        boolean z10 = this.f23737a;
        if (j10 == 0 && !z10) {
            return;
        }
        ReentrantLock reentrantLock = h;
        reentrantLock.lock();
        try {
            if (!this.f23728e) {
                this.f23728e = true;
                if (f23727l == null) {
                    f23727l = new c();
                    new b().start();
                }
                long nanoTime = System.nanoTime();
                if (j10 != 0 && z10) {
                    this.f23730g = Math.min(j10, c() - nanoTime) + nanoTime;
                } else if (j10 != 0) {
                    this.f23730g = j10 + nanoTime;
                } else if (z10) {
                    this.f23730g = c();
                } else {
                    throw new AssertionError();
                }
                long j11 = this.f23730g - nanoTime;
                c cVar2 = f23727l;
                Intrinsics.c(cVar2);
                while (true) {
                    cVar = cVar2.f23729f;
                    if (cVar == null || j11 < cVar.f23730g - nanoTime) {
                        break;
                    } else {
                        cVar2 = cVar;
                    }
                }
                this.f23729f = cVar;
                cVar2.f23729f = this;
                if (cVar2 == f23727l) {
                    f23724i.signal();
                }
                Unit unit = Unit.f21786a;
                return;
            }
            throw new IllegalStateException("Unbalanced enter/exit".toString());
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean i() {
        ReentrantLock reentrantLock = h;
        reentrantLock.lock();
        try {
            if (!this.f23728e) {
                return false;
            }
            this.f23728e = false;
            c cVar = f23727l;
            while (cVar != null) {
                c cVar2 = cVar.f23729f;
                if (cVar2 == this) {
                    cVar.f23729f = this.f23729f;
                    this.f23729f = null;
                    return false;
                }
                cVar = cVar2;
            }
            reentrantLock.unlock();
            return true;
        } finally {
            reentrantLock.unlock();
        }
    }

    @NotNull
    public IOException j(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public void k() {
    }
}
