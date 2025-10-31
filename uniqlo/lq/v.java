package lq;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: FlowablePublish.java */
/* loaded from: classes2.dex */
public final class v<T> extends eq.a<T> {

    /* renamed from: b, reason: collision with root package name */
    public final bq.e<T> f22915b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicReference<c<T>> f22916c;

    /* renamed from: d, reason: collision with root package name */
    public final int f22917d;

    /* renamed from: e, reason: collision with root package name */
    public final qt.a<T> f22918e;

    /* compiled from: FlowablePublish.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements qt.a<T> {

        /* renamed from: a, reason: collision with root package name */
        public final AtomicReference<c<T>> f22919a;

        /* renamed from: b, reason: collision with root package name */
        public final int f22920b;

        public a(AtomicReference<c<T>> atomicReference, int i10) {
            this.f22919a = atomicReference;
            this.f22920b = i10;
        }

        @Override // qt.a
        public final void a(qt.b<? super T> bVar) {
            boolean z10;
            c<T> cVar;
            boolean z11;
            b<T> bVar2 = new b<>(bVar);
            bVar.d(bVar2);
            while (true) {
                c<T> cVar2 = this.f22919a.get();
                boolean z12 = false;
                if (cVar2 != null && !cVar2.g()) {
                    cVar = cVar2;
                } else {
                    c<T> cVar3 = new c<>(this.f22919a, this.f22920b);
                    AtomicReference<c<T>> atomicReference = this.f22919a;
                    while (true) {
                        if (atomicReference.compareAndSet(cVar2, cVar3)) {
                            z10 = true;
                            break;
                        } else if (atomicReference.get() != cVar2) {
                            z10 = false;
                            break;
                        }
                    }
                    if (z10) {
                        cVar = cVar3;
                    } else {
                        continue;
                    }
                }
                while (true) {
                    AtomicReference<b<T>[]> atomicReference2 = cVar.f22928c;
                    b<T>[] bVarArr = atomicReference2.get();
                    if (bVarArr == c.f22925r) {
                        break;
                    }
                    int length = bVarArr.length;
                    b<T>[] bVarArr2 = new b[length + 1];
                    System.arraycopy(bVarArr, 0, bVarArr2, 0, length);
                    bVarArr2[length] = bVar2;
                    while (true) {
                        if (atomicReference2.compareAndSet(bVarArr, bVarArr2)) {
                            z11 = true;
                            break;
                        } else if (atomicReference2.get() != bVarArr) {
                            z11 = false;
                            break;
                        }
                    }
                    if (z11) {
                        z12 = true;
                        break;
                    }
                }
                if (z12) {
                    break;
                }
            }
            if (bVar2.get() == Long.MIN_VALUE) {
                cVar.h(bVar2);
            } else {
                bVar2.f22922b = cVar;
            }
            cVar.f();
        }
    }

    /* compiled from: FlowablePublish.java */
    /* loaded from: classes2.dex */
    public static final class b<T> extends AtomicLong implements qt.c {

        /* renamed from: a, reason: collision with root package name */
        public final qt.b<? super T> f22921a;

        /* renamed from: b, reason: collision with root package name */
        public volatile c<T> f22922b;

        /* renamed from: c, reason: collision with root package name */
        public long f22923c;

        public b(qt.b<? super T> bVar) {
            this.f22921a = bVar;
        }

        @Override // qt.c
        public final void cancel() {
            c<T> cVar;
            if (get() != Long.MIN_VALUE && getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE && (cVar = this.f22922b) != null) {
                cVar.h(this);
                cVar.f();
            }
        }

        @Override // qt.c
        public final void request(long j10) {
            long j11;
            if (!sq.g.validate(j10)) {
                return;
            }
            do {
                j11 = get();
                if (j11 == Long.MIN_VALUE || j11 == Long.MAX_VALUE) {
                    break;
                }
            } while (!compareAndSet(j11, fe.b.g(j11, j10)));
            c<T> cVar = this.f22922b;
            if (cVar != null) {
                cVar.f();
            }
        }
    }

    /* compiled from: FlowablePublish.java */
    /* loaded from: classes2.dex */
    public static final class c<T> extends AtomicInteger implements bq.h<T>, dq.b {

        /* renamed from: q, reason: collision with root package name */
        public static final b[] f22924q = new b[0];

        /* renamed from: r, reason: collision with root package name */
        public static final b[] f22925r = new b[0];

        /* renamed from: a, reason: collision with root package name */
        public final AtomicReference<c<T>> f22926a;

        /* renamed from: b, reason: collision with root package name */
        public final int f22927b;

        /* renamed from: f, reason: collision with root package name */
        public volatile Object f22931f;

        /* renamed from: i, reason: collision with root package name */
        public int f22932i;

        /* renamed from: p, reason: collision with root package name */
        public volatile iq.j<T> f22933p;

        /* renamed from: e, reason: collision with root package name */
        public final AtomicReference<qt.c> f22930e = new AtomicReference<>();

        /* renamed from: c, reason: collision with root package name */
        public final AtomicReference<b<T>[]> f22928c = new AtomicReference<>(f22924q);

        /* renamed from: d, reason: collision with root package name */
        public final AtomicBoolean f22929d = new AtomicBoolean();

        public c(AtomicReference<c<T>> atomicReference, int i10) {
            this.f22926a = atomicReference;
            this.f22927b = i10;
        }

        @Override // qt.b
        public final void a() {
            if (this.f22931f == null) {
                this.f22931f = tq.f.complete();
                f();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
        
            r8 = r3.getAndSet(r2);
            r9 = r8.length;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
        
            if (r0 >= r9) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
        
            r8[r0].f22921a.a();
            r0 = r0 + 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0011, code lost:
        
            if (r9 != false) goto L7;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0017, code lost:
        
            if (r5.compareAndSet(r7, null) == false) goto L10;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
        
            if (r5.get() == r7) goto L32;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean b(Object obj, boolean z10) {
            int i10 = 0;
            if (obj != null) {
                boolean isComplete = tq.f.isComplete(obj);
                b<T>[] bVarArr = f22925r;
                AtomicReference<b<T>[]> atomicReference = this.f22928c;
                AtomicReference<c<T>> atomicReference2 = this.f22926a;
                if (!isComplete) {
                    Throwable error = tq.f.getError(obj);
                    while (!atomicReference2.compareAndSet(this, null) && atomicReference2.get() == this) {
                    }
                    b<T>[] andSet = atomicReference.getAndSet(bVarArr);
                    if (andSet.length != 0) {
                        int length = andSet.length;
                        while (i10 < length) {
                            andSet[i10].f22921a.onError(error);
                            i10++;
                        }
                    } else {
                        uq.a.b(error);
                    }
                    return true;
                }
            }
            return false;
        }

        @Override // qt.b
        public final void c(T t7) {
            if (this.f22932i == 0 && !this.f22933p.offer(t7)) {
                onError(new MissingBackpressureException("Prefetch queue is full?!"));
            } else {
                f();
            }
        }

        @Override // bq.h, qt.b
        public final void d(qt.c cVar) {
            if (sq.g.setOnce(this.f22930e, cVar)) {
                if (cVar instanceof iq.g) {
                    iq.g gVar = (iq.g) cVar;
                    int requestFusion = gVar.requestFusion(3);
                    if (requestFusion == 1) {
                        this.f22932i = requestFusion;
                        this.f22933p = gVar;
                        this.f22931f = tq.f.complete();
                        f();
                        return;
                    }
                    if (requestFusion == 2) {
                        this.f22932i = requestFusion;
                        this.f22933p = gVar;
                        cVar.request(this.f22927b);
                        return;
                    }
                }
                this.f22933p = new pq.a(this.f22927b);
                cVar.request(this.f22927b);
            }
        }

        @Override // dq.b
        public final void dispose() {
            AtomicReference<c<T>> atomicReference;
            AtomicReference<b<T>[]> atomicReference2 = this.f22928c;
            b<T>[] bVarArr = atomicReference2.get();
            b<T>[] bVarArr2 = f22925r;
            if (bVarArr == bVarArr2 || atomicReference2.getAndSet(bVarArr2) == bVarArr2) {
                return;
            }
            do {
                atomicReference = this.f22926a;
                if (atomicReference.compareAndSet(this, null)) {
                    break;
                }
            } while (atomicReference.get() == this);
            sq.g.cancel(this.f22930e);
        }

        /* JADX WARN: Code restructure failed: missing block: B:58:0x0124, code lost:
        
            r4 = r0;
            r3 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:64:0x0128, code lost:
        
            if (r11 <= 0) goto L78;
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x012a, code lost:
        
            r3 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:66:0x012d, code lost:
        
            if (r25.f22932i == 1) goto L79;
         */
        /* JADX WARN: Code restructure failed: missing block: B:67:0x012f, code lost:
        
            r25.f22930e.get().request(r12);
         */
        /* JADX WARN: Code restructure failed: missing block: B:69:0x0140, code lost:
        
            if (r14 == 0) goto L102;
         */
        /* JADX WARN: Code restructure failed: missing block: B:70:0x0142, code lost:
        
            if (r8 != false) goto L103;
         */
        /* JADX WARN: Code restructure failed: missing block: B:78:0x0014, code lost:
        
            continue;
         */
        /* JADX WARN: Code restructure failed: missing block: B:80:0x013b, code lost:
        
            r3 = true;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void f() {
            boolean z10;
            T t7;
            boolean z11;
            T t10;
            boolean z12;
            iq.j<T> jVar;
            boolean z13;
            if (getAndIncrement() != 0) {
                return;
            }
            AtomicReference<b<T>[]> atomicReference = this.f22928c;
            boolean z14 = true;
            b<T>[] bVarArr = atomicReference.get();
            int i10 = 1;
            while (true) {
                Object obj = this.f22931f;
                iq.j<T> jVar2 = this.f22933p;
                if (jVar2 != null && !jVar2.isEmpty()) {
                    z10 = false;
                } else {
                    z10 = z14;
                }
                if (b(obj, z10)) {
                    return;
                }
                if (!z10) {
                    int length = bVarArr.length;
                    int i11 = 0;
                    long j10 = Long.MAX_VALUE;
                    for (b<T> bVar : bVarArr) {
                        long j11 = bVar.get();
                        if (j11 != Long.MIN_VALUE) {
                            j10 = Math.min(j10, j11 - bVar.f22923c);
                        } else {
                            i11++;
                        }
                    }
                    if (length == i11) {
                        Object obj2 = this.f22931f;
                        try {
                            t7 = jVar2.poll();
                        } catch (Throwable th2) {
                            a7.g.P(th2);
                            this.f22930e.get().cancel();
                            obj2 = tq.f.error(th2);
                            this.f22931f = obj2;
                            t7 = null;
                        }
                        if (t7 == null) {
                            z11 = z14;
                        } else {
                            z11 = false;
                        }
                        if (b(obj2, z11)) {
                            return;
                        }
                        if (this.f22932i != z14) {
                            this.f22930e.get().request(1L);
                        }
                    } else {
                        int i12 = 0;
                        while (true) {
                            long j12 = i12;
                            if (j12 >= j10) {
                                break;
                            }
                            Object obj3 = this.f22931f;
                            try {
                                t10 = jVar2.poll();
                            } catch (Throwable th3) {
                                a7.g.P(th3);
                                this.f22930e.get().cancel();
                                obj3 = tq.f.error(th3);
                                this.f22931f = obj3;
                                t10 = null;
                            }
                            if (t10 == null) {
                                z12 = z14;
                            } else {
                                z12 = false;
                            }
                            if (b(obj3, z12)) {
                                return;
                            }
                            if (z12) {
                                z10 = z12;
                                break;
                            }
                            Object value = tq.f.getValue(t10);
                            int length2 = bVarArr.length;
                            int i13 = 0;
                            boolean z15 = false;
                            while (i13 < length2) {
                                b<T> bVar2 = bVarArr[i13];
                                long j13 = bVar2.get();
                                if (j13 != Long.MIN_VALUE) {
                                    if (j13 != Long.MAX_VALUE) {
                                        jVar = jVar2;
                                        z13 = z12;
                                        bVar2.f22923c++;
                                    } else {
                                        jVar = jVar2;
                                        z13 = z12;
                                    }
                                    bVar2.f22921a.c(value);
                                } else {
                                    jVar = jVar2;
                                    z13 = z12;
                                    z15 = true;
                                }
                                i13++;
                                jVar2 = jVar;
                                z12 = z13;
                            }
                            iq.j<T> jVar3 = jVar2;
                            boolean z16 = z12;
                            i12++;
                            b<T>[] bVarArr2 = atomicReference.get();
                            if (z15 || bVarArr2 != bVarArr) {
                                break;
                            }
                            jVar2 = jVar3;
                            z10 = z16;
                            z14 = true;
                        }
                    }
                }
                i10 = addAndGet(-i10);
                if (i10 == 0) {
                    return;
                } else {
                    bVarArr = atomicReference.get();
                }
            }
        }

        public final boolean g() {
            if (this.f22928c.get() == f22925r) {
                return true;
            }
            return false;
        }

        public final void h(b<T> bVar) {
            boolean z10;
            b<T>[] bVarArr;
            do {
                AtomicReference<b<T>[]> atomicReference = this.f22928c;
                b<T>[] bVarArr2 = atomicReference.get();
                int length = bVarArr2.length;
                if (length != 0) {
                    z10 = false;
                    int i10 = 0;
                    while (true) {
                        if (i10 < length) {
                            if (bVarArr2[i10].equals(bVar)) {
                                break;
                            } else {
                                i10++;
                            }
                        } else {
                            i10 = -1;
                            break;
                        }
                    }
                    if (i10 < 0) {
                        return;
                    }
                    if (length == 1) {
                        bVarArr = f22924q;
                    } else {
                        b<T>[] bVarArr3 = new b[length - 1];
                        System.arraycopy(bVarArr2, 0, bVarArr3, 0, i10);
                        System.arraycopy(bVarArr2, i10 + 1, bVarArr3, i10, (length - i10) - 1);
                        bVarArr = bVarArr3;
                    }
                    while (true) {
                        if (atomicReference.compareAndSet(bVarArr2, bVarArr)) {
                            z10 = true;
                            break;
                        } else if (atomicReference.get() != bVarArr2) {
                            break;
                        }
                    }
                } else {
                    return;
                }
            } while (!z10);
        }

        @Override // qt.b
        public final void onError(Throwable th2) {
            if (this.f22931f == null) {
                this.f22931f = tq.f.error(th2);
                f();
            } else {
                uq.a.b(th2);
            }
        }
    }

    public v(a aVar, bq.e eVar, AtomicReference atomicReference, int i10) {
        this.f22918e = aVar;
        this.f22915b = eVar;
        this.f22916c = atomicReference;
        this.f22917d = i10;
    }

    @Override // bq.e
    public final void e(qt.b<? super T> bVar) {
        this.f22918e.a(bVar);
    }

    public final void f(tq.c cVar) {
        c<T> cVar2;
        boolean z10;
        boolean z11;
        while (true) {
            AtomicReference<c<T>> atomicReference = this.f22916c;
            cVar2 = atomicReference.get();
            z10 = false;
            if (cVar2 != null && !cVar2.g()) {
                break;
            }
            c<T> cVar3 = new c<>(atomicReference, this.f22917d);
            while (true) {
                if (atomicReference.compareAndSet(cVar2, cVar3)) {
                    z11 = true;
                    break;
                } else if (atomicReference.get() != cVar2) {
                    z11 = false;
                    break;
                }
            }
            if (z11) {
                cVar2 = cVar3;
                break;
            }
        }
        if (!cVar2.f22929d.get() && cVar2.f22929d.compareAndSet(false, true)) {
            z10 = true;
        }
        try {
            cVar.f31912a = cVar2;
            if (z10) {
                this.f22915b.d(cVar2);
            }
        } catch (Throwable th2) {
            a7.g.P(th2);
            throw tq.e.c(th2);
        }
    }
}
