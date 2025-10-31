package dt;

import bt.u;
import bt.y;
import com.google.android.gms.common.api.a;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws.k0;

/* compiled from: CoroutineScheduler.kt */
/* loaded from: classes2.dex */
public final class a implements Executor, Closeable {

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public static final AtomicLongFieldUpdater f12340p = AtomicLongFieldUpdater.newUpdater(a.class, "parkedWorkersStack");

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public static final AtomicLongFieldUpdater f12341q = AtomicLongFieldUpdater.newUpdater(a.class, "controlState");

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public static final AtomicIntegerFieldUpdater f12342r = AtomicIntegerFieldUpdater.newUpdater(a.class, "_isTerminated");

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public static final y f12343s = new y("NOT_IN_STACK");
    private volatile int _isTerminated;

    /* renamed from: a, reason: collision with root package name */
    public final int f12344a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12345b;

    /* renamed from: c, reason: collision with root package name */
    public final long f12346c;
    private volatile long controlState;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f12347d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final d f12348e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final d f12349f;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final u<b> f12350i;
    private volatile long parkedWorkersStack;

    /* compiled from: CoroutineScheduler.kt */
    /* renamed from: dt.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public /* synthetic */ class C0169a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12351a;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.PARKING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.BLOCKING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c.CPU_ACQUIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[c.DORMANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[c.TERMINATED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f12351a = iArr;
        }
    }

    /* compiled from: CoroutineScheduler.kt */
    /* loaded from: classes2.dex */
    public final class b extends Thread {

        /* renamed from: q, reason: collision with root package name */
        @NotNull
        public static final AtomicIntegerFieldUpdater f12352q = AtomicIntegerFieldUpdater.newUpdater(b.class, "workerCtl");

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final m f12353a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final ms.y<g> f12354b;

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public c f12355c;

        /* renamed from: d, reason: collision with root package name */
        public long f12356d;

        /* renamed from: e, reason: collision with root package name */
        public long f12357e;

        /* renamed from: f, reason: collision with root package name */
        public int f12358f;

        /* renamed from: i, reason: collision with root package name */
        public boolean f12359i;
        private volatile int indexInArray;
        private volatile Object nextParkedWorker;
        private volatile int workerCtl;

        public b() {
            throw null;
        }

        public b(int i10) {
            setDaemon(true);
            this.f12353a = new m();
            this.f12354b = new ms.y<>();
            this.f12355c = c.DORMANT;
            this.nextParkedWorker = a.f12343s;
            this.f12358f = qs.c.f28882a.b();
            f(i10);
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0080  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x00d0  */
        /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final g a(boolean z10) {
            boolean z11;
            g gVar;
            boolean z12;
            boolean z13;
            g e10;
            g e11;
            boolean z14;
            boolean z15 = false;
            if (this.f12355c != c.CPU_ACQUIRED) {
                a aVar = a.this;
                AtomicLongFieldUpdater atomicLongFieldUpdater = a.f12341q;
                while (true) {
                    long j10 = atomicLongFieldUpdater.get(aVar);
                    if (((int) ((9223367638808264704L & j10) >> 42)) == 0) {
                        z14 = false;
                        break;
                    }
                    if (a.f12341q.compareAndSet(aVar, j10, j10 - 4398046511104L)) {
                        z14 = true;
                        break;
                    }
                }
                if (z14) {
                    this.f12355c = c.CPU_ACQUIRED;
                } else {
                    z11 = false;
                    a aVar2 = a.this;
                    g gVar2 = null;
                    m mVar = this.f12353a;
                    if (!z11) {
                        if (z10) {
                            if (d(aVar2.f12344a * 2) == 0) {
                                z15 = true;
                            }
                            if (!z15 || (e11 = e()) == null) {
                                mVar.getClass();
                                g gVar3 = (g) m.f12379b.getAndSet(mVar, null);
                                if (gVar3 == null) {
                                    gVar3 = mVar.b();
                                }
                                if (gVar3 == null) {
                                    if (!z15 && (e10 = e()) != null) {
                                        return e10;
                                    }
                                } else {
                                    return gVar3;
                                }
                            } else {
                                return e11;
                            }
                        } else {
                            g e12 = e();
                            if (e12 != null) {
                                return e12;
                            }
                        }
                        return i(3);
                    }
                    mVar.getClass();
                    do {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m.f12379b;
                        gVar = (g) atomicReferenceFieldUpdater.get(mVar);
                        if (gVar != null) {
                            if (gVar.f12367b.b() == 1) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (!z12) {
                            }
                            while (true) {
                                if (atomicReferenceFieldUpdater.compareAndSet(mVar, gVar, null)) {
                                    z13 = true;
                                    break;
                                }
                                if (atomicReferenceFieldUpdater.get(mVar) != gVar) {
                                    z13 = false;
                                    break;
                                }
                            }
                        }
                        int i10 = m.f12381d.get(mVar);
                        int i11 = m.f12380c.get(mVar);
                        while (true) {
                            if (i10 == i11 || m.f12382e.get(mVar) == 0) {
                                break;
                            }
                            i11--;
                            g c10 = mVar.c(i11, true);
                            if (c10 != null) {
                                gVar2 = c10;
                                break;
                            }
                        }
                        if (gVar2 != null) {
                            g d5 = aVar2.f12349f.d();
                            if (d5 == null) {
                                return i(1);
                            }
                            return d5;
                        }
                        return gVar2;
                    } while (!z13);
                    gVar2 = gVar;
                    if (gVar2 != null) {
                    }
                }
            }
            z11 = true;
            a aVar22 = a.this;
            g gVar22 = null;
            m mVar2 = this.f12353a;
            if (!z11) {
            }
        }

        public final int b() {
            return this.indexInArray;
        }

        public final Object c() {
            return this.nextParkedWorker;
        }

        public final int d(int i10) {
            int i11 = this.f12358f;
            int i12 = i11 ^ (i11 << 13);
            int i13 = i12 ^ (i12 >> 17);
            int i14 = i13 ^ (i13 << 5);
            this.f12358f = i14;
            int i15 = i10 - 1;
            if ((i15 & i10) == 0) {
                return i14 & i15;
            }
            return (i14 & a.e.API_PRIORITY_OTHER) % i10;
        }

        public final g e() {
            int d5 = d(2);
            a aVar = a.this;
            if (d5 == 0) {
                g d10 = aVar.f12348e.d();
                if (d10 != null) {
                    return d10;
                }
                return aVar.f12349f.d();
            }
            g d11 = aVar.f12349f.d();
            if (d11 != null) {
                return d11;
            }
            return aVar.f12348e.d();
        }

        public final void f(int i10) {
            String valueOf;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(a.this.f12347d);
            sb2.append("-worker-");
            if (i10 == 0) {
                valueOf = "TERMINATED";
            } else {
                valueOf = String.valueOf(i10);
            }
            sb2.append(valueOf);
            setName(sb2.toString());
            this.indexInArray = i10;
        }

        public final void g(Object obj) {
            this.nextParkedWorker = obj;
        }

        public final boolean h(@NotNull c cVar) {
            boolean z10;
            c cVar2 = this.f12355c;
            if (cVar2 == c.CPU_ACQUIRED) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                a.f12341q.addAndGet(a.this, 4398046511104L);
            }
            if (cVar2 != cVar) {
                this.f12355c = cVar;
            }
            return z10;
        }

        /* JADX WARN: Code restructure failed: missing block: B:57:0x0094, code lost:
        
            r5 = -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x0090, code lost:
        
            r7 = -2;
            r18 = r6;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r14v1, types: [T, dt.g, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r9v4 */
        /* JADX WARN: Type inference failed for: r9v5, types: [dt.g] */
        /* JADX WARN: Type inference failed for: r9v9, types: [dt.g] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final g i(int i10) {
            int i11;
            boolean z10;
            T t7;
            long j10;
            boolean z11;
            int i12;
            boolean z12;
            AtomicLongFieldUpdater atomicLongFieldUpdater = a.f12341q;
            a aVar = a.this;
            int i13 = (int) (atomicLongFieldUpdater.get(aVar) & 2097151);
            Object obj = null;
            if (i13 < 2) {
                return null;
            }
            int d5 = d(i13);
            int i14 = 0;
            long j11 = Long.MAX_VALUE;
            while (i14 < i13) {
                int i15 = d5 + 1;
                if (i15 > i13) {
                    i15 = 1;
                }
                b b9 = aVar.f12350i.b(i15);
                if (b9 != null && b9 != this) {
                    m mVar = b9.f12353a;
                    if (i10 == 3) {
                        t7 = mVar.b();
                    } else {
                        mVar.getClass();
                        int i16 = m.f12381d.get(mVar);
                        int i17 = m.f12380c.get(mVar);
                        if (i10 == 1) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        while (i16 != i17 && (!z10 || m.f12382e.get(mVar) != 0)) {
                            int i18 = i16 + 1;
                            t7 = mVar.c(i16, z10);
                            if (t7 != 0) {
                                break;
                            }
                            i16 = i18;
                        }
                        t7 = obj;
                    }
                    ms.y<g> yVar = this.f12354b;
                    if (t7 == 0) {
                        while (true) {
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m.f12379b;
                            ?? r14 = (g) atomicReferenceFieldUpdater.get(mVar);
                            if (r14 == 0) {
                                break;
                            }
                            if (r14.f12367b.b() == 1) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (z11) {
                                i12 = 1;
                            } else {
                                i12 = 2;
                            }
                            if ((i12 & i10) == 0) {
                                break;
                            }
                            k.f12376f.getClass();
                            i11 = i15;
                            long nanoTime = System.nanoTime() - r14.f12366a;
                            long j12 = k.f12372b;
                            if (nanoTime < j12) {
                                j10 = j12 - nanoTime;
                                break;
                            }
                            while (true) {
                                if (atomicReferenceFieldUpdater.compareAndSet(mVar, r14, null)) {
                                    z12 = true;
                                    break;
                                }
                                if (atomicReferenceFieldUpdater.get(mVar) != r14) {
                                    z12 = false;
                                    break;
                                }
                            }
                            if (z12) {
                                yVar.f23716a = r14;
                                break;
                            }
                            i15 = i11;
                        }
                    } else {
                        yVar.f23716a = t7;
                        i11 = i15;
                    }
                    long j13 = -1;
                    j10 = -1;
                    if (j10 == j13) {
                        g gVar = yVar.f23716a;
                        yVar.f23716a = null;
                        return gVar;
                    }
                    if (j10 > 0) {
                        j11 = Math.min(j11, j10);
                    }
                } else {
                    i11 = i15;
                }
                i14++;
                d5 = i11;
                obj = null;
            }
            if (j11 == Long.MAX_VALUE) {
                j11 = 0;
            }
            this.f12357e = j11;
            return null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:100:0x0037, code lost:
        
            if (r18.f12355c != dt.a.c.PARKING) goto L16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:101:0x0039, code lost:
        
            r18.f12355c = dt.a.c.BLOCKING;
         */
        /* JADX WARN: Code restructure failed: missing block: B:102:0x003d, code lost:
        
            r4 = r18.f12360p;
         */
        /* JADX WARN: Code restructure failed: missing block: B:103:0x003f, code lost:
        
            if (r2 != 0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:105:0x0048, code lost:
        
            if (h(dt.a.c.BLOCKING) == false) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:107:0x004e, code lost:
        
            if (r4.d0() == false) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:109:0x005b, code lost:
        
            if (r4.M(dt.a.f12341q.get(r4)) == false) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:110:0x005e, code lost:
        
            r4.d0();
         */
        /* JADX WARN: Code restructure failed: missing block: B:111:0x0061, code lost:
        
            r4.getClass();
         */
        /* JADX WARN: Code restructure failed: missing block: B:113:0x0064, code lost:
        
            r3.run();
         */
        /* JADX WARN: Code restructure failed: missing block: B:114:0x0075, code lost:
        
            if (r2 == 0) goto L123;
         */
        /* JADX WARN: Code restructure failed: missing block: B:116:0x0078, code lost:
        
            dt.a.f12341q.addAndGet(r4, -2097152);
         */
        /* JADX WARN: Code restructure failed: missing block: B:117:0x007f, code lost:
        
            if (r18.f12355c != r5) goto L119;
         */
        /* JADX WARN: Code restructure failed: missing block: B:119:0x0081, code lost:
        
            r18.f12355c = dt.a.c.DORMANT;
         */
        /* JADX WARN: Code restructure failed: missing block: B:124:0x0068, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:73:0x0004, code lost:
        
            continue;
         */
        /* JADX WARN: Code restructure failed: missing block: B:75:0x0004, code lost:
        
            continue;
         */
        /* JADX WARN: Code restructure failed: missing block: B:77:0x0004, code lost:
        
            continue;
         */
        /* JADX WARN: Code restructure failed: missing block: B:78:0x0004, code lost:
        
            continue;
         */
        /* JADX WARN: Code restructure failed: missing block: B:99:0x0029, code lost:
        
            r18.f12357e = 0;
            r2 = r3.f12367b.b();
            r18.f12356d = 0;
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void run() {
            boolean z10;
            boolean z11;
            AtomicLongFieldUpdater atomicLongFieldUpdater;
            long j10;
            int i10;
            boolean z12;
            boolean z13;
            boolean z14;
            loop0: while (true) {
                boolean z15 = false;
                while (true) {
                    a aVar = a.this;
                    aVar.getClass();
                    if (a.f12342r.get(aVar) != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z10) {
                        c cVar = this.f12355c;
                        c cVar2 = c.TERMINATED;
                        if (cVar == cVar2) {
                            break loop0;
                        }
                        g a10 = a(this.f12359i);
                        if (a10 != null) {
                            break;
                        }
                        this.f12359i = false;
                        if (this.f12357e != 0) {
                            if (!z15) {
                                z15 = true;
                            } else {
                                h(c.PARKING);
                                Thread.interrupted();
                                LockSupport.parkNanos(this.f12357e);
                                this.f12357e = 0L;
                                break;
                            }
                        } else {
                            Object obj = this.nextParkedWorker;
                            y yVar = a.f12343s;
                            if (obj != yVar) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (!z11) {
                                a aVar2 = a.this;
                                aVar2.getClass();
                                if (this.nextParkedWorker == yVar) {
                                    do {
                                        atomicLongFieldUpdater = a.f12340p;
                                        j10 = atomicLongFieldUpdater.get(aVar2);
                                        i10 = this.indexInArray;
                                        this.nextParkedWorker = aVar2.f12350i.b((int) (j10 & 2097151));
                                    } while (!atomicLongFieldUpdater.compareAndSet(aVar2, j10, ((2097152 + j10) & (-2097152)) | i10));
                                }
                            } else {
                                int i11 = -1;
                                f12352q.set(this, -1);
                                while (true) {
                                    if (this.nextParkedWorker != a.f12343s) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    if (z12) {
                                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f12352q;
                                        if (atomicIntegerFieldUpdater.get(this) == i11) {
                                            a aVar3 = a.this;
                                            aVar3.getClass();
                                            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = a.f12342r;
                                            if (atomicIntegerFieldUpdater2.get(aVar3) != 0) {
                                                z13 = true;
                                            } else {
                                                z13 = false;
                                            }
                                            if (!z13) {
                                                c cVar3 = this.f12355c;
                                                c cVar4 = c.TERMINATED;
                                                if (cVar3 == cVar4) {
                                                    break;
                                                }
                                                h(c.PARKING);
                                                Thread.interrupted();
                                                if (this.f12356d == 0) {
                                                    this.f12356d = System.nanoTime() + a.this.f12346c;
                                                }
                                                LockSupport.parkNanos(a.this.f12346c);
                                                if (System.nanoTime() - this.f12356d >= 0) {
                                                    this.f12356d = 0L;
                                                    a aVar4 = a.this;
                                                    synchronized (aVar4.f12350i) {
                                                        if (atomicIntegerFieldUpdater2.get(aVar4) != 0) {
                                                            z14 = true;
                                                        } else {
                                                            z14 = false;
                                                        }
                                                        if (!z14) {
                                                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = a.f12341q;
                                                            if (((int) (atomicLongFieldUpdater2.get(aVar4) & 2097151)) > aVar4.f12344a) {
                                                                if (atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                                    int i12 = this.indexInArray;
                                                                    f(0);
                                                                    aVar4.C(this, i12, 0);
                                                                    int andDecrement = (int) (atomicLongFieldUpdater2.getAndDecrement(aVar4) & 2097151);
                                                                    if (andDecrement != i12) {
                                                                        b b9 = aVar4.f12350i.b(andDecrement);
                                                                        Intrinsics.c(b9);
                                                                        b bVar = b9;
                                                                        aVar4.f12350i.c(i12, bVar);
                                                                        bVar.f(i12);
                                                                        aVar4.C(bVar, andDecrement, i12);
                                                                    }
                                                                    aVar4.f12350i.c(andDecrement, null);
                                                                    Unit unit = Unit.f21786a;
                                                                    this.f12355c = cVar4;
                                                                }
                                                                i11 = -1;
                                                            }
                                                        }
                                                    }
                                                }
                                                i11 = -1;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        break loop0;
                    }
                }
            }
            h(c.TERMINATED);
        }
    }

    /* compiled from: CoroutineScheduler.kt */
    /* loaded from: classes2.dex */
    public enum c {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        DORMANT,
        TERMINATED
    }

    public a(@NotNull String str, int i10, int i11, long j10) {
        boolean z10;
        boolean z11;
        boolean z12;
        this.f12344a = i10;
        this.f12345b = i11;
        this.f12346c = j10;
        this.f12347d = str;
        if (i10 >= 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (i11 >= i10) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                if (i11 <= 2097150) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (z12) {
                    if (j10 > 0) {
                        this.f12348e = new d();
                        this.f12349f = new d();
                        this.f12350i = new u<>((i10 + 1) * 2);
                        this.controlState = i10 << 42;
                        this._isTerminated = 0;
                        return;
                    }
                    throw new IllegalArgumentException(("Idle worker keep alive time " + j10 + " must be positive").toString());
                }
                throw new IllegalArgumentException(androidx.activity.b.c("Max pool size ", i11, " should not exceed maximal supported number of threads 2097150").toString());
            }
            throw new IllegalArgumentException(a0.a.j("Max pool size ", i11, " should be greater than or equals to core pool size ", i10).toString());
        }
        throw new IllegalArgumentException(androidx.activity.b.c("Core pool size ", i10, " should be at least 1").toString());
    }

    public final void C(@NotNull b bVar, int i10, int i11) {
        while (true) {
            long j10 = f12340p.get(this);
            int i12 = (int) (2097151 & j10);
            long j11 = (2097152 + j10) & (-2097152);
            if (i12 == i10) {
                if (i11 == 0) {
                    Object c10 = bVar.c();
                    while (true) {
                        if (c10 == f12343s) {
                            i12 = -1;
                            break;
                        }
                        if (c10 == null) {
                            i12 = 0;
                            break;
                        }
                        b bVar2 = (b) c10;
                        int b9 = bVar2.b();
                        if (b9 != 0) {
                            i12 = b9;
                            break;
                        }
                        c10 = bVar2.c();
                    }
                } else {
                    i12 = i11;
                }
            }
            if (i12 >= 0 && f12340p.compareAndSet(this, j10, i12 | j11)) {
                return;
            }
        }
    }

    public final boolean M(long j10) {
        int i10 = ((int) (2097151 & j10)) - ((int) ((j10 & 4398044413952L) >> 21));
        if (i10 < 0) {
            i10 = 0;
        }
        int i11 = this.f12344a;
        if (i10 < i11) {
            int a10 = a();
            if (a10 == 1 && i11 > 1) {
                a();
            }
            if (a10 > 0) {
                return true;
            }
        }
        return false;
    }

    public final int a() {
        boolean z10;
        boolean z11;
        synchronized (this.f12350i) {
            boolean z12 = false;
            if (f12342r.get(this) != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return -1;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater = f12341q;
            long j10 = atomicLongFieldUpdater.get(this);
            int i10 = (int) (j10 & 2097151);
            int i11 = i10 - ((int) ((j10 & 4398044413952L) >> 21));
            if (i11 < 0) {
                i11 = 0;
            }
            if (i11 >= this.f12344a) {
                return 0;
            }
            if (i10 >= this.f12345b) {
                return 0;
            }
            int i12 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
            if (i12 > 0 && this.f12350i.b(i12) == null) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                b bVar = new b(i12);
                this.f12350i.c(i12, bVar);
                if (i12 == ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    z12 = true;
                }
                if (z12) {
                    int i13 = i11 + 1;
                    bVar.start();
                    return i13;
                }
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x008a, code lost:
    
        if (r1 == null) goto L40;
     */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void close() {
        b bVar;
        int i10;
        g d5;
        boolean z10;
        if (f12342r.compareAndSet(this, 0, 1)) {
            Thread currentThread = Thread.currentThread();
            if (currentThread instanceof b) {
                bVar = (b) currentThread;
            } else {
                bVar = null;
            }
            if (bVar == null || !Intrinsics.a(a.this, this)) {
                bVar = null;
            }
            synchronized (this.f12350i) {
                i10 = (int) (f12341q.get(this) & 2097151);
            }
            if (1 <= i10) {
                int i11 = 1;
                while (true) {
                    b b9 = this.f12350i.b(i11);
                    Intrinsics.c(b9);
                    b bVar2 = b9;
                    if (bVar2 != bVar) {
                        while (bVar2.isAlive()) {
                            LockSupport.unpark(bVar2);
                            bVar2.join(10000L);
                        }
                        m mVar = bVar2.f12353a;
                        d dVar = this.f12349f;
                        mVar.getClass();
                        g gVar = (g) m.f12379b.getAndSet(mVar, null);
                        if (gVar != null) {
                            dVar.a(gVar);
                        }
                        do {
                            g b10 = mVar.b();
                            if (b10 == null) {
                                z10 = false;
                            } else {
                                dVar.a(b10);
                                z10 = true;
                            }
                        } while (z10);
                    }
                    if (i11 == i10) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            this.f12349f.b();
            this.f12348e.b();
            while (true) {
                if (bVar != null) {
                    d5 = bVar.a(true);
                }
                d5 = this.f12348e.d();
                if (d5 == null && (d5 = this.f12349f.d()) == null) {
                    break;
                }
                try {
                    d5.run();
                } finally {
                }
            }
            if (bVar != null) {
                bVar.h(c.TERMINATED);
            }
            f12340p.set(this, 0L);
            f12341q.set(this, 0L);
        }
    }

    public final boolean d0() {
        y yVar;
        int i10;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f12340p;
            long j10 = atomicLongFieldUpdater.get(this);
            b b9 = this.f12350i.b((int) (2097151 & j10));
            if (b9 == null) {
                b9 = null;
            } else {
                long j11 = (2097152 + j10) & (-2097152);
                Object c10 = b9.c();
                while (true) {
                    yVar = f12343s;
                    if (c10 == yVar) {
                        i10 = -1;
                        break;
                    }
                    if (c10 == null) {
                        i10 = 0;
                        break;
                    }
                    b bVar = (b) c10;
                    i10 = bVar.b();
                    if (i10 != 0) {
                        break;
                    }
                    c10 = bVar.c();
                }
                if (i10 >= 0 && atomicLongFieldUpdater.compareAndSet(this, j10, j11 | i10)) {
                    b9.g(yVar);
                }
            }
            if (b9 == null) {
                return false;
            }
            if (b.f12352q.compareAndSet(b9, -1, 0)) {
                LockSupport.unpark(b9);
                return true;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(@NotNull Runnable runnable) {
        h(runnable, k.f12377g, false);
    }

    public final void h(@NotNull Runnable runnable, @NotNull h hVar, boolean z10) {
        g jVar;
        boolean z11;
        long j10;
        b bVar;
        boolean z12;
        boolean a10;
        k.f12376f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof g) {
            jVar = (g) runnable;
            jVar.f12366a = nanoTime;
            jVar.f12367b = hVar;
        } else {
            jVar = new j(runnable, nanoTime, hVar);
        }
        boolean z13 = false;
        if (jVar.f12367b.b() == 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f12341q;
        if (z11) {
            j10 = atomicLongFieldUpdater.addAndGet(this, 2097152L);
        } else {
            j10 = 0;
        }
        Thread currentThread = Thread.currentThread();
        if (currentThread instanceof b) {
            bVar = (b) currentThread;
        } else {
            bVar = null;
        }
        if (bVar == null || !Intrinsics.a(a.this, this)) {
            bVar = null;
        }
        if (bVar != null && bVar.f12355c != c.TERMINATED && (jVar.f12367b.b() != 0 || bVar.f12355c != c.BLOCKING)) {
            bVar.f12359i = true;
            m mVar = bVar.f12353a;
            if (z10) {
                jVar = mVar.a(jVar);
            } else {
                mVar.getClass();
                g gVar = (g) m.f12379b.getAndSet(mVar, jVar);
                if (gVar == null) {
                    jVar = null;
                } else {
                    jVar = mVar.a(gVar);
                }
            }
        }
        if (jVar != null) {
            if (jVar.f12367b.b() == 1) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12) {
                a10 = this.f12349f.a(jVar);
            } else {
                a10 = this.f12348e.a(jVar);
            }
            if (!a10) {
                throw new RejectedExecutionException(a0.a.n(new StringBuilder(), this.f12347d, " was terminated"));
            }
        }
        if (z10 && bVar != null) {
            z13 = true;
        }
        if (z11) {
            if (!z13 && !d0() && !M(j10)) {
                d0();
                return;
            }
            return;
        }
        if (!z13 && !d0() && !M(atomicLongFieldUpdater.get(this))) {
            d0();
        }
    }

    @NotNull
    public final String toString() {
        int i10;
        ArrayList arrayList = new ArrayList();
        u<b> uVar = this.f12350i;
        int a10 = uVar.a();
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 1; i16 < a10; i16++) {
            b b9 = uVar.b(i16);
            if (b9 != null) {
                m mVar = b9.f12353a;
                mVar.getClass();
                if (m.f12379b.get(mVar) != null) {
                    i10 = (m.f12380c.get(mVar) - m.f12381d.get(mVar)) + 1;
                } else {
                    i10 = m.f12380c.get(mVar) - m.f12381d.get(mVar);
                }
                int i17 = C0169a.f12351a[b9.f12355c.ordinal()];
                if (i17 != 1) {
                    if (i17 != 2) {
                        if (i17 != 3) {
                            if (i17 != 4) {
                                if (i17 == 5) {
                                    i15++;
                                }
                            } else {
                                i14++;
                                if (i10 > 0) {
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(i10);
                                    sb2.append('d');
                                    arrayList.add(sb2.toString());
                                }
                            }
                        } else {
                            i11++;
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(i10);
                            sb3.append('c');
                            arrayList.add(sb3.toString());
                        }
                    } else {
                        i12++;
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(i10);
                        sb4.append('b');
                        arrayList.add(sb4.toString());
                    }
                } else {
                    i13++;
                }
            }
        }
        long j10 = f12341q.get(this);
        StringBuilder sb5 = new StringBuilder();
        sb5.append(this.f12347d);
        sb5.append('@');
        sb5.append(k0.a(this));
        sb5.append("[Pool Size {core = ");
        int i18 = this.f12344a;
        sb5.append(i18);
        sb5.append(", max = ");
        sb5.append(this.f12345b);
        sb5.append("}, Worker States {CPU = ");
        sb5.append(i11);
        sb5.append(", blocking = ");
        sb5.append(i12);
        sb5.append(", parked = ");
        sb5.append(i13);
        sb5.append(", dormant = ");
        sb5.append(i14);
        sb5.append(", terminated = ");
        sb5.append(i15);
        sb5.append("}, running workers queues = ");
        sb5.append(arrayList);
        sb5.append(", global CPU queue size = ");
        sb5.append(this.f12348e.c());
        sb5.append(", global blocking queue size = ");
        sb5.append(this.f12349f.c());
        sb5.append(", Control State {created workers= ");
        sb5.append((int) (2097151 & j10));
        sb5.append(", blocking tasks = ");
        sb5.append((int) ((4398044413952L & j10) >> 21));
        sb5.append(", CPUs acquired = ");
        sb5.append(i18 - ((int) ((j10 & 9223367638808264704L) >> 42)));
        sb5.append("}]");
        return sb5.toString();
    }
}
