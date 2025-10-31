package lq;

import hq.a;
import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: FlowableFlatMap.java */
/* loaded from: classes2.dex */
public final class i<T, U> extends lq.a<T, U> {

    /* renamed from: c, reason: collision with root package name */
    public final fq.c<? super T, ? extends qt.a<? extends U>> f22792c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f22793d;

    /* renamed from: e, reason: collision with root package name */
    public final int f22794e;

    /* renamed from: f, reason: collision with root package name */
    public final int f22795f;

    /* compiled from: FlowableFlatMap.java */
    /* loaded from: classes2.dex */
    public static final class a<T, U> extends AtomicReference<qt.c> implements bq.h<U>, dq.b {

        /* renamed from: a, reason: collision with root package name */
        public final long f22796a;

        /* renamed from: b, reason: collision with root package name */
        public final b<T, U> f22797b;

        /* renamed from: c, reason: collision with root package name */
        public final int f22798c;

        /* renamed from: d, reason: collision with root package name */
        public final int f22799d;

        /* renamed from: e, reason: collision with root package name */
        public volatile boolean f22800e;

        /* renamed from: f, reason: collision with root package name */
        public volatile iq.j<U> f22801f;

        /* renamed from: i, reason: collision with root package name */
        public long f22802i;

        /* renamed from: p, reason: collision with root package name */
        public int f22803p;

        public a(b<T, U> bVar, long j10) {
            this.f22796a = j10;
            this.f22797b = bVar;
            int i10 = bVar.f22809e;
            this.f22799d = i10;
            this.f22798c = i10 >> 2;
        }

        @Override // qt.b
        public final void a() {
            this.f22800e = true;
            this.f22797b.f();
        }

        public final void b(long j10) {
            if (this.f22803p != 1) {
                long j11 = this.f22802i + j10;
                if (j11 >= this.f22798c) {
                    this.f22802i = 0L;
                    get().request(j11);
                } else {
                    this.f22802i = j11;
                }
            }
        }

        @Override // qt.b
        public final void c(U u) {
            if (this.f22803p != 2) {
                b<T, U> bVar = this.f22797b;
                if (bVar.get() == 0 && bVar.compareAndSet(0, 1)) {
                    long j10 = bVar.f22815s.get();
                    iq.j jVar = this.f22801f;
                    if (j10 != 0 && (jVar == null || jVar.isEmpty())) {
                        bVar.f22805a.c(u);
                        if (j10 != Long.MAX_VALUE) {
                            bVar.f22815s.decrementAndGet();
                        }
                        b(1L);
                    } else {
                        if (jVar == null && (jVar = this.f22801f) == null) {
                            jVar = new pq.a(bVar.f22809e);
                            this.f22801f = jVar;
                        }
                        if (!jVar.offer(u)) {
                            bVar.onError(new MissingBackpressureException("Inner queue full?!"));
                            return;
                        }
                    }
                    if (bVar.decrementAndGet() == 0) {
                        return;
                    }
                } else {
                    iq.j jVar2 = this.f22801f;
                    if (jVar2 == null) {
                        jVar2 = new pq.a(bVar.f22809e);
                        this.f22801f = jVar2;
                    }
                    if (!jVar2.offer(u)) {
                        bVar.onError(new MissingBackpressureException("Inner queue full?!"));
                        return;
                    } else if (bVar.getAndIncrement() != 0) {
                        return;
                    }
                }
                bVar.g();
                return;
            }
            this.f22797b.f();
        }

        @Override // bq.h, qt.b
        public final void d(qt.c cVar) {
            if (sq.g.setOnce(this, cVar)) {
                if (cVar instanceof iq.g) {
                    iq.g gVar = (iq.g) cVar;
                    int requestFusion = gVar.requestFusion(7);
                    if (requestFusion == 1) {
                        this.f22803p = requestFusion;
                        this.f22801f = gVar;
                        this.f22800e = true;
                        this.f22797b.f();
                        return;
                    }
                    if (requestFusion == 2) {
                        this.f22803p = requestFusion;
                        this.f22801f = gVar;
                    }
                }
                cVar.request(this.f22799d);
            }
        }

        @Override // dq.b
        public final void dispose() {
            sq.g.cancel(this);
        }

        @Override // qt.b
        public final void onError(Throwable th2) {
            lazySet(sq.g.CANCELLED);
            b<T, U> bVar = this.f22797b;
            nr.c cVar = bVar.f22812p;
            cVar.getClass();
            if (tq.e.a(cVar, th2)) {
                this.f22800e = true;
                if (!bVar.f22807c) {
                    bVar.f22816t.cancel();
                    for (a<?, ?> aVar : bVar.f22814r.getAndSet(b.A)) {
                        aVar.getClass();
                        sq.g.cancel(aVar);
                    }
                }
                bVar.f();
                return;
            }
            uq.a.b(th2);
        }
    }

    /* compiled from: FlowableFlatMap.java */
    /* loaded from: classes2.dex */
    public static final class b<T, U> extends AtomicInteger implements bq.h<T>, qt.c {

        /* renamed from: a, reason: collision with root package name */
        public final qt.b<? super U> f22805a;

        /* renamed from: b, reason: collision with root package name */
        public final fq.c<? super T, ? extends qt.a<? extends U>> f22806b;

        /* renamed from: c, reason: collision with root package name */
        public final boolean f22807c;

        /* renamed from: d, reason: collision with root package name */
        public final int f22808d;

        /* renamed from: e, reason: collision with root package name */
        public final int f22809e;

        /* renamed from: f, reason: collision with root package name */
        public volatile iq.i<U> f22810f;

        /* renamed from: i, reason: collision with root package name */
        public volatile boolean f22811i;

        /* renamed from: p, reason: collision with root package name */
        public final nr.c f22812p = new nr.c();

        /* renamed from: q, reason: collision with root package name */
        public volatile boolean f22813q;

        /* renamed from: r, reason: collision with root package name */
        public final AtomicReference<a<?, ?>[]> f22814r;

        /* renamed from: s, reason: collision with root package name */
        public final AtomicLong f22815s;

        /* renamed from: t, reason: collision with root package name */
        public qt.c f22816t;
        public long u;

        /* renamed from: v, reason: collision with root package name */
        public long f22817v;

        /* renamed from: w, reason: collision with root package name */
        public int f22818w;

        /* renamed from: x, reason: collision with root package name */
        public int f22819x;

        /* renamed from: y, reason: collision with root package name */
        public final int f22820y;

        /* renamed from: z, reason: collision with root package name */
        public static final a<?, ?>[] f22804z = new a[0];
        public static final a<?, ?>[] A = new a[0];

        public b(qt.b<? super U> bVar, fq.c<? super T, ? extends qt.a<? extends U>> cVar, boolean z10, int i10, int i11) {
            AtomicReference<a<?, ?>[]> atomicReference = new AtomicReference<>();
            this.f22814r = atomicReference;
            this.f22815s = new AtomicLong();
            this.f22805a = bVar;
            this.f22806b = cVar;
            this.f22807c = z10;
            this.f22808d = i10;
            this.f22809e = i11;
            this.f22820y = Math.max(1, i10 >> 1);
            atomicReference.lazySet(f22804z);
        }

        @Override // qt.b
        public final void a() {
            if (this.f22811i) {
                return;
            }
            this.f22811i = true;
            f();
        }

        public final boolean b() {
            if (this.f22813q) {
                iq.i<U> iVar = this.f22810f;
                if (iVar != null) {
                    iVar.clear();
                }
                return true;
            }
            if (!this.f22807c && this.f22812p.get() != null) {
                iq.i<U> iVar2 = this.f22810f;
                if (iVar2 != null) {
                    iVar2.clear();
                }
                nr.c cVar = this.f22812p;
                cVar.getClass();
                Throwable b9 = tq.e.b(cVar);
                if (b9 != tq.e.f31913a) {
                    this.f22805a.onError(b9);
                }
                return true;
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // qt.b
        public final void c(T t7) {
            boolean z10;
            if (this.f22811i) {
                return;
            }
            try {
                qt.a<? extends U> apply = this.f22806b.apply(t7);
                aj.t.Z(apply, "The mapper returned a null Publisher");
                qt.a<? extends U> aVar = apply;
                boolean z11 = true;
                if (aVar instanceof Callable) {
                    try {
                        Object call = ((Callable) aVar).call();
                        if (call != null) {
                            if (get() == 0 && compareAndSet(0, 1)) {
                                long j10 = this.f22815s.get();
                                iq.i<U> iVar = this.f22810f;
                                if (j10 != 0 && (iVar == 0 || iVar.isEmpty())) {
                                    this.f22805a.c(call);
                                    if (j10 != Long.MAX_VALUE) {
                                        this.f22815s.decrementAndGet();
                                    }
                                    if (this.f22808d != Integer.MAX_VALUE && !this.f22813q) {
                                        int i10 = this.f22819x + 1;
                                        this.f22819x = i10;
                                        int i11 = this.f22820y;
                                        if (i10 == i11) {
                                            this.f22819x = 0;
                                            this.f22816t.request(i11);
                                        }
                                    }
                                } else {
                                    if (iVar == 0) {
                                        iVar = (iq.i<U>) h();
                                    }
                                    if (!iVar.offer(call)) {
                                        onError(new IllegalStateException("Scalar queue full?!"));
                                        return;
                                    }
                                }
                                if (decrementAndGet() == 0) {
                                    return;
                                }
                            } else if (!h().offer(call)) {
                                onError(new IllegalStateException("Scalar queue full?!"));
                                return;
                            } else if (getAndIncrement() != 0) {
                                return;
                            }
                            g();
                            return;
                        }
                        if (this.f22808d != Integer.MAX_VALUE && !this.f22813q) {
                            int i12 = this.f22819x + 1;
                            this.f22819x = i12;
                            int i13 = this.f22820y;
                            if (i12 == i13) {
                                this.f22819x = 0;
                                this.f22816t.request(i13);
                                return;
                            }
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        a7.g.P(th2);
                        nr.c cVar = this.f22812p;
                        cVar.getClass();
                        tq.e.a(cVar, th2);
                        f();
                        return;
                    }
                }
                long j11 = this.u;
                this.u = 1 + j11;
                a<?, ?> aVar2 = new a<>(this, j11);
                while (true) {
                    AtomicReference<a<?, ?>[]> atomicReference = this.f22814r;
                    a<?, ?>[] aVarArr = atomicReference.get();
                    if (aVarArr == A) {
                        sq.g.cancel(aVar2);
                        z11 = false;
                        break;
                    }
                    int length = aVarArr.length;
                    a<?, ?>[] aVarArr2 = new a[length + 1];
                    System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
                    aVarArr2[length] = aVar2;
                    while (true) {
                        if (atomicReference.compareAndSet(aVarArr, aVarArr2)) {
                            z10 = true;
                            break;
                        } else if (atomicReference.get() != aVarArr) {
                            z10 = false;
                            break;
                        }
                    }
                    if (z10) {
                        break;
                    }
                }
                if (z11) {
                    aVar.a(aVar2);
                }
            } catch (Throwable th3) {
                a7.g.P(th3);
                this.f22816t.cancel();
                onError(th3);
            }
        }

        @Override // qt.c
        public final void cancel() {
            iq.i<U> iVar;
            a<?, ?>[] andSet;
            if (!this.f22813q) {
                this.f22813q = true;
                this.f22816t.cancel();
                AtomicReference<a<?, ?>[]> atomicReference = this.f22814r;
                a<?, ?>[] aVarArr = atomicReference.get();
                a<?, ?>[] aVarArr2 = A;
                if (aVarArr != aVarArr2 && (andSet = atomicReference.getAndSet(aVarArr2)) != aVarArr2) {
                    for (a<?, ?> aVar : andSet) {
                        aVar.getClass();
                        sq.g.cancel(aVar);
                    }
                    nr.c cVar = this.f22812p;
                    cVar.getClass();
                    Throwable b9 = tq.e.b(cVar);
                    if (b9 != null && b9 != tq.e.f31913a) {
                        uq.a.b(b9);
                    }
                }
                if (getAndIncrement() == 0 && (iVar = this.f22810f) != null) {
                    iVar.clear();
                }
            }
        }

        @Override // bq.h, qt.b
        public final void d(qt.c cVar) {
            if (sq.g.validate(this.f22816t, cVar)) {
                this.f22816t = cVar;
                this.f22805a.d(this);
                if (!this.f22813q) {
                    int i10 = this.f22808d;
                    if (i10 == Integer.MAX_VALUE) {
                        cVar.request(Long.MAX_VALUE);
                    } else {
                        cVar.request(i10);
                    }
                }
            }
        }

        public final void f() {
            if (getAndIncrement() == 0) {
                g();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:103:0x0197, code lost:
        
            r24.f22818w = r3;
            r24.f22817v = r8[r3].f22796a;
            r3 = r16;
            r5 = 0;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void g() {
            boolean z10;
            int i10;
            long j10;
            long j11;
            boolean z11;
            int i11;
            long j12;
            Object obj;
            qt.b<? super U> bVar = this.f22805a;
            int i12 = 1;
            while (!b()) {
                iq.i<U> iVar = this.f22810f;
                long j13 = this.f22815s.get();
                if (j13 == Long.MAX_VALUE) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                long j14 = 0;
                long j15 = 0;
                if (iVar != null) {
                    do {
                        long j16 = 0;
                        obj = null;
                        while (true) {
                            if (j13 == 0) {
                                break;
                            }
                            U poll = iVar.poll();
                            if (b()) {
                                return;
                            }
                            if (poll == null) {
                                obj = poll;
                                break;
                            }
                            bVar.c(poll);
                            j15++;
                            j16++;
                            j13--;
                            obj = poll;
                        }
                        if (j16 != 0) {
                            if (z10) {
                                j13 = Long.MAX_VALUE;
                            } else {
                                j13 = this.f22815s.addAndGet(-j16);
                            }
                        }
                        if (j13 == 0) {
                            break;
                        }
                    } while (obj != null);
                }
                boolean z12 = this.f22811i;
                iq.i<U> iVar2 = this.f22810f;
                a<?, ?>[] aVarArr = this.f22814r.get();
                int length = aVarArr.length;
                if (z12 && ((iVar2 == null || iVar2.isEmpty()) && length == 0)) {
                    nr.c cVar = this.f22812p;
                    cVar.getClass();
                    Throwable b9 = tq.e.b(cVar);
                    if (b9 != tq.e.f31913a) {
                        if (b9 == null) {
                            bVar.a();
                            return;
                        } else {
                            bVar.onError(b9);
                            return;
                        }
                    }
                    return;
                }
                if (length != 0) {
                    i10 = i12;
                    long j17 = this.f22817v;
                    int i13 = this.f22818w;
                    if (length <= i13 || aVarArr[i13].f22796a != j17) {
                        if (length <= i13) {
                            i13 = 0;
                        }
                        for (int i14 = 0; i14 < length && aVarArr[i13].f22796a != j17; i14++) {
                            i13++;
                            if (i13 == length) {
                                i13 = 0;
                            }
                        }
                        this.f22818w = i13;
                        this.f22817v = aVarArr[i13].f22796a;
                    }
                    int i15 = i13;
                    boolean z13 = false;
                    int i16 = 0;
                    while (true) {
                        if (i16 < length) {
                            if (b()) {
                                return;
                            }
                            a<T, U> aVar = aVarArr[i15];
                            Object obj2 = null;
                            while (!b()) {
                                iq.j<U> jVar = aVar.f22801f;
                                int i17 = length;
                                if (jVar != null) {
                                    Object obj3 = obj2;
                                    long j18 = j14;
                                    while (true) {
                                        if (j13 == j14) {
                                            break;
                                        }
                                        try {
                                            U poll2 = jVar.poll();
                                            if (poll2 == null) {
                                                obj3 = poll2;
                                                j14 = 0;
                                                break;
                                            }
                                            bVar.c(poll2);
                                            if (b()) {
                                                return;
                                            }
                                            j13--;
                                            j18++;
                                            obj3 = poll2;
                                            j14 = 0;
                                        } catch (Throwable th2) {
                                            a7.g.P(th2);
                                            sq.g.cancel(aVar);
                                            nr.c cVar2 = this.f22812p;
                                            cVar2.getClass();
                                            tq.e.a(cVar2, th2);
                                            if (!this.f22807c) {
                                                this.f22816t.cancel();
                                            }
                                            if (b()) {
                                                return;
                                            }
                                            i(aVar);
                                            i16++;
                                            z13 = true;
                                            i11 = 1;
                                        }
                                    }
                                    if (j18 != j14) {
                                        if (!z10) {
                                            j13 = this.f22815s.addAndGet(-j18);
                                        } else {
                                            j13 = Long.MAX_VALUE;
                                        }
                                        aVar.b(j18);
                                        j12 = 0;
                                    } else {
                                        j12 = j14;
                                    }
                                    if (j13 != j12 && obj3 != null) {
                                        length = i17;
                                        obj2 = obj3;
                                        j14 = 0;
                                    }
                                }
                                boolean z14 = aVar.f22800e;
                                iq.j<U> jVar2 = aVar.f22801f;
                                if (z14 && (jVar2 == null || jVar2.isEmpty())) {
                                    i(aVar);
                                    if (b()) {
                                        return;
                                    }
                                    j15++;
                                    z13 = true;
                                }
                                if (j13 == 0) {
                                    z11 = z13;
                                    break;
                                }
                                i15++;
                                if (i15 == i17) {
                                    i15 = 0;
                                }
                                i11 = 1;
                                i16 += i11;
                                length = i17;
                                j14 = 0;
                            }
                            return;
                        }
                        z11 = z13;
                        break;
                    }
                }
                i10 = i12;
                j10 = 0;
                j11 = j15;
                z11 = false;
                if (j11 != j10 && !this.f22813q) {
                    this.f22816t.request(j11);
                }
                if (z11) {
                    i12 = i10;
                } else {
                    i12 = addAndGet(-i10);
                    if (i12 == 0) {
                        return;
                    }
                }
            }
        }

        public final iq.i h() {
            iq.i<U> iVar = this.f22810f;
            if (iVar == null) {
                if (this.f22808d == Integer.MAX_VALUE) {
                    iVar = new pq.b<>(this.f22809e);
                } else {
                    iVar = new pq.a<>(this.f22808d);
                }
                this.f22810f = iVar;
            }
            return iVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void i(a<T, U> aVar) {
            boolean z10;
            a<?, ?>[] aVarArr;
            do {
                AtomicReference<a<?, ?>[]> atomicReference = this.f22814r;
                a<?, ?>[] aVarArr2 = atomicReference.get();
                int length = aVarArr2.length;
                if (length == 0) {
                    return;
                }
                z10 = false;
                int i10 = 0;
                while (true) {
                    if (i10 < length) {
                        if (aVarArr2[i10] == aVar) {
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
                    aVarArr = f22804z;
                } else {
                    a<?, ?>[] aVarArr3 = new a[length - 1];
                    System.arraycopy(aVarArr2, 0, aVarArr3, 0, i10);
                    System.arraycopy(aVarArr2, i10 + 1, aVarArr3, i10, (length - i10) - 1);
                    aVarArr = aVarArr3;
                }
                while (true) {
                    if (atomicReference.compareAndSet(aVarArr2, aVarArr)) {
                        z10 = true;
                        break;
                    } else if (atomicReference.get() != aVarArr2) {
                        break;
                    }
                }
            } while (!z10);
        }

        @Override // qt.b
        public final void onError(Throwable th2) {
            if (this.f22811i) {
                uq.a.b(th2);
                return;
            }
            nr.c cVar = this.f22812p;
            cVar.getClass();
            if (tq.e.a(cVar, th2)) {
                this.f22811i = true;
                f();
            } else {
                uq.a.b(th2);
            }
        }

        @Override // qt.c
        public final void request(long j10) {
            if (sq.g.validate(j10)) {
                fe.b.d(this.f22815s, j10);
                f();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l lVar, int i10) {
        super(lVar);
        a.f fVar = hq.a.f16135a;
        this.f22792c = fVar;
        this.f22793d = false;
        this.f22794e = 3;
        this.f22795f = i10;
    }

    @Override // bq.e
    public final void e(qt.b<? super U> bVar) {
        bq.e<T> eVar = this.f22723b;
        if (w.a(eVar, bVar, this.f22792c)) {
            return;
        }
        eVar.d(new b(bVar, this.f22792c, this.f22793d, this.f22794e, this.f22795f));
    }
}
