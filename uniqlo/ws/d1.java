package ws;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws.p0;

/* compiled from: EventLoop.common.kt */
/* loaded from: classes2.dex */
public abstract class d1 extends e1 implements p0 {

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public static final AtomicReferenceFieldUpdater f34917i = AtomicReferenceFieldUpdater.newUpdater(d1.class, Object.class, "_queue");

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public static final AtomicReferenceFieldUpdater f34918p = AtomicReferenceFieldUpdater.newUpdater(d1.class, Object.class, "_delayed");

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public static final AtomicIntegerFieldUpdater f34919q = AtomicIntegerFieldUpdater.newUpdater(d1.class, "_isCompleted");
    private volatile Object _delayed;
    private volatile int _isCompleted = 0;
    private volatile Object _queue;

    /* compiled from: EventLoop.common.kt */
    /* loaded from: classes2.dex */
    public final class a extends c {

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public final l<Unit> f34920c;

        public a(long j10, @NotNull m mVar) {
            super(j10);
            this.f34920c = mVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f34920c.n(d1.this, Unit.f21786a);
        }

        @Override // ws.d1.c
        @NotNull
        public final String toString() {
            return super.toString() + this.f34920c;
        }
    }

    /* compiled from: EventLoop.common.kt */
    /* loaded from: classes2.dex */
    public static final class b extends c {

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public final Runnable f34922c;

        public b(@NotNull l2 l2Var, long j10) {
            super(j10);
            this.f34922c = l2Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f34922c.run();
        }

        @Override // ws.d1.c
        @NotNull
        public final String toString() {
            return super.toString() + this.f34922c;
        }
    }

    /* compiled from: EventLoop.common.kt */
    /* loaded from: classes2.dex */
    public static abstract class c implements Runnable, Comparable<c>, y0, bt.c0 {
        private volatile Object _heap;

        /* renamed from: a, reason: collision with root package name */
        public long f34923a;

        /* renamed from: b, reason: collision with root package name */
        public int f34924b = -1;

        public c(long j10) {
            this.f34923a = j10;
        }

        @Override // java.lang.Comparable
        public final int compareTo(c cVar) {
            long j10 = this.f34923a - cVar.f34923a;
            if (j10 > 0) {
                return 1;
            }
            if (j10 < 0) {
                return -1;
            }
            return 0;
        }

        @Override // bt.c0
        public final void d(d dVar) {
            boolean z10;
            if (this._heap != h.f34938a) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                this._heap = dVar;
                return;
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }

        @Override // ws.y0
        public final void dispose() {
            d dVar;
            synchronized (this) {
                Object obj = this._heap;
                bt.y yVar = h.f34938a;
                if (obj == yVar) {
                    return;
                }
                bt.b0 b0Var = null;
                if (obj instanceof d) {
                    dVar = (d) obj;
                } else {
                    dVar = null;
                }
                if (dVar != null) {
                    synchronized (dVar) {
                        Object obj2 = this._heap;
                        if (obj2 instanceof bt.b0) {
                            b0Var = (bt.b0) obj2;
                        }
                        if (b0Var != null) {
                            dVar.c(this.f34924b);
                        }
                    }
                }
                this._heap = yVar;
                Unit unit = Unit.f21786a;
            }
        }

        public final int h(long j10, @NotNull d dVar, @NotNull d1 d1Var) {
            Object obj;
            synchronized (this) {
                if (this._heap == h.f34938a) {
                    return 2;
                }
                synchronized (dVar) {
                    try {
                        Object[] objArr = dVar.f6960a;
                        if (objArr != null) {
                            obj = objArr[0];
                        } else {
                            obj = null;
                        }
                        c cVar = (c) obj;
                        if (d1.R0(d1Var)) {
                            return 1;
                        }
                        if (cVar == null) {
                            dVar.f34925c = j10;
                        } else {
                            long j11 = cVar.f34923a;
                            if (j11 - j10 < 0) {
                                j10 = j11;
                            }
                            if (j10 - dVar.f34925c > 0) {
                                dVar.f34925c = j10;
                            }
                        }
                        long j12 = this.f34923a;
                        long j13 = dVar.f34925c;
                        if (j12 - j13 < 0) {
                            this.f34923a = j13;
                        }
                        dVar.a(this);
                        return 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        @Override // bt.c0
        public final void setIndex(int i10) {
            this.f34924b = i10;
        }

        @NotNull
        public String toString() {
            return "Delayed[nanos=" + this.f34923a + ']';
        }
    }

    /* compiled from: EventLoop.common.kt */
    /* loaded from: classes2.dex */
    public static final class d extends bt.b0<c> {

        /* renamed from: c, reason: collision with root package name */
        public long f34925c;

        public d(long j10) {
            this.f34925c = j10;
        }
    }

    public static final boolean R0(d1 d1Var) {
        d1Var.getClass();
        if (f34919q.get(d1Var) != 0) {
            return true;
        }
        return false;
    }

    @Override // ws.p0
    public final void C(long j10, @NotNull m mVar) {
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
            a aVar = new a(j11 + nanoTime, mVar);
            V0(nanoTime, aVar);
            mVar.v(new z0(aVar));
        }
    }

    @Override // ws.d0
    public final void G0(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        S0(runnable);
    }

    @Override // ws.p0
    @NotNull
    public y0 M(long j10, @NotNull l2 l2Var, @NotNull CoroutineContext coroutineContext) {
        return p0.a.a(j10, l2Var, coroutineContext);
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x008a, code lost:
    
        r8 = null;
     */
    @Override // ws.c1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long N0() {
        Runnable runnable;
        long j10;
        boolean z10;
        boolean z11;
        Object obj;
        boolean z12;
        boolean z13;
        c cVar;
        if (O0()) {
            return 0L;
        }
        d dVar = (d) f34918p.get(this);
        Object obj2 = null;
        boolean z14 = true;
        if (dVar != null) {
            if (dVar.b() == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z11) {
                long nanoTime = System.nanoTime();
                do {
                    synchronized (dVar) {
                        Object[] objArr = dVar.f6960a;
                        if (objArr != null) {
                            obj = objArr[0];
                        } else {
                            obj = null;
                        }
                        if (obj == null) {
                            cVar = null;
                        } else {
                            c cVar2 = (c) obj;
                            if (nanoTime - cVar2.f34923a >= 0) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (z12) {
                                z13 = T0(cVar2);
                            } else {
                                z13 = false;
                            }
                            if (z13) {
                                cVar = dVar.c(0);
                            } else {
                                cVar = null;
                            }
                        }
                    }
                } while (cVar != null);
            }
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f34917i;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj3 == null) {
                break;
            }
            if (obj3 instanceof bt.o) {
                bt.o oVar = (bt.o) obj3;
                Object d5 = oVar.d();
                if (d5 != bt.o.f6995g) {
                    runnable = (Runnable) d5;
                    break;
                }
                bt.o c10 = oVar.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj3, c10) && atomicReferenceFieldUpdater.get(this) == obj3) {
                }
            } else {
                if (obj3 == h.f34939b) {
                    break;
                }
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, null)) {
                        z10 = true;
                        break;
                    }
                    if (atomicReferenceFieldUpdater.get(this) != obj3) {
                        z10 = false;
                        break;
                    }
                }
                if (z10) {
                    runnable = (Runnable) obj3;
                    break;
                }
            }
        }
        if (runnable != null) {
            runnable.run();
            return 0L;
        }
        zr.h<t0<?>> hVar = this.f34909e;
        if (hVar == null || hVar.isEmpty()) {
            j10 = Long.MAX_VALUE;
        } else {
            j10 = 0;
        }
        if (j10 == 0) {
            return 0L;
        }
        Object obj4 = f34917i.get(this);
        if (obj4 != null) {
            if (obj4 instanceof bt.o) {
                long j11 = bt.o.f6994f.get((bt.o) obj4);
                if (((int) ((1073741823 & j11) >> 0)) != ((int) ((j11 & 1152921503533105152L) >> 30))) {
                    z14 = false;
                }
                if (!z14) {
                    return 0L;
                }
            } else {
                if (obj4 != h.f34939b) {
                    return 0L;
                }
                return Long.MAX_VALUE;
            }
        }
        d dVar2 = (d) f34918p.get(this);
        if (dVar2 != null) {
            synchronized (dVar2) {
                Object[] objArr2 = dVar2.f6960a;
                if (objArr2 != null) {
                    obj2 = objArr2[0];
                }
            }
            c cVar3 = (c) obj2;
            if (cVar3 != null) {
                long nanoTime2 = cVar3.f34923a - System.nanoTime();
                if (nanoTime2 < 0) {
                    return 0L;
                }
                return nanoTime2;
            }
        }
        return Long.MAX_VALUE;
    }

    public void S0(@NotNull Runnable runnable) {
        if (T0(runnable)) {
            Thread P0 = P0();
            if (Thread.currentThread() != P0) {
                LockSupport.unpark(P0);
                return;
            }
            return;
        }
        l0.f34946r.S0(runnable);
    }

    public final boolean T0(Runnable runnable) {
        boolean z10;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f34917i;
            Object obj = atomicReferenceFieldUpdater.get(this);
            boolean z11 = false;
            if (f34919q.get(this) != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return false;
            }
            if (obj == null) {
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                        z11 = true;
                        break;
                    }
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                        break;
                    }
                }
                if (z11) {
                    return true;
                }
            } else if (obj instanceof bt.o) {
                bt.o oVar = (bt.o) obj;
                int a10 = oVar.a(runnable);
                if (a10 == 0) {
                    return true;
                }
                if (a10 != 1) {
                    if (a10 == 2) {
                        return false;
                    }
                } else {
                    bt.o c10 = oVar.c();
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c10) && atomicReferenceFieldUpdater.get(this) == obj) {
                    }
                }
            } else {
                if (obj == h.f34939b) {
                    return false;
                }
                bt.o oVar2 = new bt.o(8, true);
                oVar2.a((Runnable) obj);
                oVar2.a(runnable);
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, oVar2)) {
                        z11 = true;
                        break;
                    }
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                if (z11) {
                    return true;
                }
            }
        }
    }

    public final boolean U0() {
        boolean z10;
        boolean z11;
        zr.h<t0<?>> hVar = this.f34909e;
        if (hVar != null) {
            z10 = hVar.isEmpty();
        } else {
            z10 = true;
        }
        if (!z10) {
            return false;
        }
        d dVar = (d) f34918p.get(this);
        if (dVar != null) {
            if (dVar.b() == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z11) {
                return false;
            }
        }
        Object obj = f34917i.get(this);
        if (obj == null) {
            return true;
        }
        if (obj instanceof bt.o) {
            long j10 = bt.o.f6994f.get((bt.o) obj);
            if (((int) ((1073741823 & j10) >> 0)) == ((int) ((j10 & 1152921503533105152L) >> 30))) {
                return true;
            }
        } else if (obj == h.f34939b) {
            return true;
        }
        return false;
    }

    public final void V0(long j10, @NotNull c cVar) {
        boolean z10;
        int h;
        Thread P0;
        boolean z11 = true;
        if (f34919q.get(this) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f34918p;
        bt.c0 c0Var = null;
        if (z10) {
            h = 1;
        } else {
            d dVar = (d) atomicReferenceFieldUpdater.get(this);
            if (dVar == null) {
                d dVar2 = new d(j10);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, dVar2) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj = atomicReferenceFieldUpdater.get(this);
                Intrinsics.c(obj);
                dVar = (d) obj;
            }
            h = cVar.h(j10, dVar, this);
        }
        if (h != 0) {
            if (h != 1) {
                if (h != 2) {
                    throw new IllegalStateException("unexpected result".toString());
                }
                return;
            } else {
                Q0(j10, cVar);
                return;
            }
        }
        d dVar3 = (d) atomicReferenceFieldUpdater.get(this);
        if (dVar3 != null) {
            synchronized (dVar3) {
                bt.c0[] c0VarArr = dVar3.f6960a;
                if (c0VarArr != null) {
                    c0Var = c0VarArr[0];
                }
            }
            c0Var = (c) c0Var;
        }
        if (c0Var != cVar) {
            z11 = false;
        }
        if (z11 && Thread.currentThread() != (P0 = P0())) {
            LockSupport.unpark(P0);
        }
    }

    @Override // ws.c1
    public void shutdown() {
        boolean z10;
        c cVar;
        boolean z11;
        ThreadLocal<c1> threadLocal = k2.f34945a;
        k2.f34945a.set(null);
        f34919q.set(this, 1);
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f34917i;
            Object obj = atomicReferenceFieldUpdater.get(this);
            bt.y yVar = h.f34939b;
            if (obj == null) {
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, null, yVar)) {
                        z10 = true;
                        break;
                    } else if (atomicReferenceFieldUpdater.get(this) != null) {
                        z10 = false;
                        break;
                    }
                }
                if (z10) {
                    break;
                }
            } else {
                if (obj instanceof bt.o) {
                    ((bt.o) obj).b();
                    break;
                }
                if (obj == yVar) {
                    break;
                }
                bt.o oVar = new bt.o(8, true);
                oVar.a((Runnable) obj);
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, oVar)) {
                        z11 = true;
                        break;
                    } else if (atomicReferenceFieldUpdater.get(this) != obj) {
                        z11 = false;
                        break;
                    }
                }
                if (z11) {
                    break;
                }
            }
        }
        do {
        } while (N0() <= 0);
        long nanoTime = System.nanoTime();
        while (true) {
            d dVar = (d) f34918p.get(this);
            if (dVar != null) {
                synchronized (dVar) {
                    if (dVar.b() > 0) {
                        cVar = dVar.c(0);
                    } else {
                        cVar = null;
                    }
                }
                c cVar2 = cVar;
                if (cVar2 != null) {
                    Q0(nanoTime, cVar2);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
