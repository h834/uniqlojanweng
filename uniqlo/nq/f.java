package nq;

import aj.t;
import bq.o;
import com.google.android.gms.common.api.a;
import java.util.ArrayDeque;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: ObservableFlatMap.java */
/* loaded from: classes2.dex */
public final class f<T, U> extends nq.a<T, U> {

    /* renamed from: b, reason: collision with root package name */
    public final fq.c<? super T, ? extends bq.n<? extends U>> f25443b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f25444c;

    /* renamed from: d, reason: collision with root package name */
    public final int f25445d;

    /* renamed from: e, reason: collision with root package name */
    public final int f25446e;

    /* compiled from: ObservableFlatMap.java */
    /* loaded from: classes2.dex */
    public static final class a<T, U> extends AtomicReference<dq.b> implements o<U> {

        /* renamed from: a, reason: collision with root package name */
        public final long f25447a;

        /* renamed from: b, reason: collision with root package name */
        public final b<T, U> f25448b;

        /* renamed from: c, reason: collision with root package name */
        public volatile boolean f25449c;

        /* renamed from: d, reason: collision with root package name */
        public volatile iq.j<U> f25450d;

        /* renamed from: e, reason: collision with root package name */
        public int f25451e;

        public a(b<T, U> bVar, long j10) {
            this.f25447a = j10;
            this.f25448b = bVar;
        }

        @Override // bq.o
        public final void a() {
            this.f25449c = true;
            this.f25448b.f();
        }

        @Override // bq.o
        public final void b(dq.b bVar) {
            if (gq.b.setOnce(this, bVar) && (bVar instanceof iq.e)) {
                iq.e eVar = (iq.e) bVar;
                int requestFusion = eVar.requestFusion(7);
                if (requestFusion == 1) {
                    this.f25451e = requestFusion;
                    this.f25450d = eVar;
                    this.f25449c = true;
                    this.f25448b.f();
                    return;
                }
                if (requestFusion == 2) {
                    this.f25451e = requestFusion;
                    this.f25450d = eVar;
                }
            }
        }

        @Override // bq.o
        public final void c(U u) {
            if (this.f25451e == 0) {
                b<T, U> bVar = this.f25448b;
                if (bVar.get() == 0 && bVar.compareAndSet(0, 1)) {
                    bVar.f25454a.c(u);
                    if (bVar.decrementAndGet() == 0) {
                        return;
                    }
                } else {
                    iq.j jVar = this.f25450d;
                    if (jVar == null) {
                        jVar = new pq.b(bVar.f25458e);
                        this.f25450d = jVar;
                    }
                    jVar.offer(u);
                    if (bVar.getAndIncrement() != 0) {
                        return;
                    }
                }
                bVar.g();
                return;
            }
            this.f25448b.f();
        }

        @Override // bq.o
        public final void onError(Throwable th2) {
            nr.c cVar = this.f25448b.f25461p;
            cVar.getClass();
            if (tq.e.a(cVar, th2)) {
                b<T, U> bVar = this.f25448b;
                if (!bVar.f25456c) {
                    bVar.e();
                }
                this.f25449c = true;
                this.f25448b.f();
                return;
            }
            uq.a.b(th2);
        }
    }

    /* compiled from: ObservableFlatMap.java */
    /* loaded from: classes2.dex */
    public static final class b<T, U> extends AtomicInteger implements dq.b, o<T> {

        /* renamed from: y, reason: collision with root package name */
        public static final a<?, ?>[] f25452y = new a[0];

        /* renamed from: z, reason: collision with root package name */
        public static final a<?, ?>[] f25453z = new a[0];

        /* renamed from: a, reason: collision with root package name */
        public final o<? super U> f25454a;

        /* renamed from: b, reason: collision with root package name */
        public final fq.c<? super T, ? extends bq.n<? extends U>> f25455b;

        /* renamed from: c, reason: collision with root package name */
        public final boolean f25456c;

        /* renamed from: d, reason: collision with root package name */
        public final int f25457d;

        /* renamed from: e, reason: collision with root package name */
        public final int f25458e;

        /* renamed from: f, reason: collision with root package name */
        public volatile iq.i<U> f25459f;

        /* renamed from: i, reason: collision with root package name */
        public volatile boolean f25460i;

        /* renamed from: p, reason: collision with root package name */
        public final nr.c f25461p = new nr.c();

        /* renamed from: q, reason: collision with root package name */
        public volatile boolean f25462q;

        /* renamed from: r, reason: collision with root package name */
        public final AtomicReference<a<?, ?>[]> f25463r;

        /* renamed from: s, reason: collision with root package name */
        public dq.b f25464s;

        /* renamed from: t, reason: collision with root package name */
        public long f25465t;
        public long u;

        /* renamed from: v, reason: collision with root package name */
        public int f25466v;

        /* renamed from: w, reason: collision with root package name */
        public final ArrayDeque f25467w;

        /* renamed from: x, reason: collision with root package name */
        public int f25468x;

        public b(o<? super U> oVar, fq.c<? super T, ? extends bq.n<? extends U>> cVar, boolean z10, int i10, int i11) {
            this.f25454a = oVar;
            this.f25455b = cVar;
            this.f25456c = z10;
            this.f25457d = i10;
            this.f25458e = i11;
            if (i10 != Integer.MAX_VALUE) {
                this.f25467w = new ArrayDeque(i10);
            }
            this.f25463r = new AtomicReference<>(f25452y);
        }

        @Override // bq.o
        public final void a() {
            if (this.f25460i) {
                return;
            }
            this.f25460i = true;
            f();
        }

        @Override // bq.o
        public final void b(dq.b bVar) {
            if (gq.b.validate(this.f25464s, bVar)) {
                this.f25464s = bVar;
                this.f25454a.b(this);
            }
        }

        @Override // bq.o
        public final void c(T t7) {
            if (this.f25460i) {
                return;
            }
            try {
                bq.n<? extends U> apply = this.f25455b.apply(t7);
                t.Z(apply, "The mapper returned a null ObservableSource");
                bq.n<? extends U> nVar = apply;
                if (this.f25457d != Integer.MAX_VALUE) {
                    synchronized (this) {
                        int i10 = this.f25468x;
                        if (i10 == this.f25457d) {
                            this.f25467w.offer(nVar);
                            return;
                        }
                        this.f25468x = i10 + 1;
                    }
                }
                i(nVar);
            } catch (Throwable th2) {
                a7.g.P(th2);
                this.f25464s.dispose();
                onError(th2);
            }
        }

        public final boolean d() {
            if (this.f25462q) {
                return true;
            }
            Throwable th2 = (Throwable) this.f25461p.get();
            if (!this.f25456c && th2 != null) {
                e();
                nr.c cVar = this.f25461p;
                cVar.getClass();
                Throwable b9 = tq.e.b(cVar);
                if (b9 != tq.e.f31913a) {
                    this.f25454a.onError(b9);
                }
                return true;
            }
            return false;
        }

        @Override // dq.b
        public final void dispose() {
            if (!this.f25462q) {
                this.f25462q = true;
                if (e()) {
                    nr.c cVar = this.f25461p;
                    cVar.getClass();
                    Throwable b9 = tq.e.b(cVar);
                    if (b9 != null && b9 != tq.e.f31913a) {
                        uq.a.b(b9);
                    }
                }
            }
        }

        public final boolean e() {
            a<?, ?>[] andSet;
            this.f25464s.dispose();
            AtomicReference<a<?, ?>[]> atomicReference = this.f25463r;
            a<?, ?>[] aVarArr = atomicReference.get();
            a<?, ?>[] aVarArr2 = f25453z;
            if (aVarArr == aVarArr2 || (andSet = atomicReference.getAndSet(aVarArr2)) == aVarArr2) {
                return false;
            }
            for (a<?, ?> aVar : andSet) {
                aVar.getClass();
                gq.b.dispose(aVar);
            }
            return true;
        }

        public final void f() {
            if (getAndIncrement() == 0) {
                g();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:75:0x00d2  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x00d1 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:80:0x00d7  */
        /* JADX WARN: Removed duplicated region for block: B:83:0x00ff A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void g() {
            int i10;
            boolean z10;
            U poll;
            o<? super U> oVar = this.f25454a;
            int i11 = 1;
            while (!d()) {
                iq.i<U> iVar = this.f25459f;
                if (iVar != null) {
                    while (!d()) {
                        U poll2 = iVar.poll();
                        if (poll2 == null) {
                            if (poll2 == null) {
                            }
                        } else {
                            oVar.c(poll2);
                        }
                    }
                    return;
                }
                boolean z11 = this.f25460i;
                iq.i<U> iVar2 = this.f25459f;
                a<?, ?>[] aVarArr = this.f25463r.get();
                int length = aVarArr.length;
                boolean z12 = false;
                if (this.f25457d != Integer.MAX_VALUE) {
                    synchronized (this) {
                        i10 = this.f25467w.size();
                    }
                } else {
                    i10 = 0;
                }
                if (z11 && ((iVar2 == null || iVar2.isEmpty()) && length == 0 && i10 == 0)) {
                    nr.c cVar = this.f25461p;
                    cVar.getClass();
                    Throwable b9 = tq.e.b(cVar);
                    if (b9 != tq.e.f31913a) {
                        if (b9 == null) {
                            oVar.a();
                            return;
                        } else {
                            oVar.onError(b9);
                            return;
                        }
                    }
                    return;
                }
                if (length != 0) {
                    long j10 = this.u;
                    int i12 = this.f25466v;
                    if (length <= i12 || aVarArr[i12].f25447a != j10) {
                        if (length <= i12) {
                            i12 = 0;
                        }
                        for (int i13 = 0; i13 < length && aVarArr[i12].f25447a != j10; i13++) {
                            i12++;
                            if (i12 == length) {
                                i12 = 0;
                            }
                        }
                        this.f25466v = i12;
                        this.u = aVarArr[i12].f25447a;
                    }
                    int i14 = 0;
                    boolean z13 = false;
                    while (i14 < length) {
                        if (d()) {
                            return;
                        }
                        a<T, U> aVar = aVarArr[i12];
                        while (!d()) {
                            iq.j<U> jVar = aVar.f25450d;
                            if (jVar == null) {
                                z10 = aVar.f25449c;
                                iq.j<U> jVar2 = aVar.f25450d;
                                if (z10 && (jVar2 == null || jVar2.isEmpty())) {
                                    h(aVar);
                                    if (!d()) {
                                        return;
                                    } else {
                                        z13 = true;
                                    }
                                }
                                i12++;
                                if (i12 != length) {
                                    i12 = 0;
                                }
                                i14++;
                            }
                            do {
                                try {
                                    poll = jVar.poll();
                                } catch (Throwable th2) {
                                    a7.g.P(th2);
                                    gq.b.dispose(aVar);
                                    nr.c cVar2 = this.f25461p;
                                    cVar2.getClass();
                                    tq.e.a(cVar2, th2);
                                    if (d()) {
                                        return;
                                    }
                                    h(aVar);
                                    i14++;
                                    z13 = true;
                                }
                                if (poll == null) {
                                    if (poll == null) {
                                        z10 = aVar.f25449c;
                                        iq.j<U> jVar22 = aVar.f25450d;
                                        if (z10) {
                                            h(aVar);
                                            if (!d()) {
                                            }
                                        }
                                        i12++;
                                        if (i12 != length) {
                                        }
                                        i14++;
                                    }
                                } else {
                                    oVar.c(poll);
                                }
                            } while (!d());
                            return;
                        }
                        return;
                    }
                    this.f25466v = i12;
                    this.u = aVarArr[i12].f25447a;
                    z12 = z13;
                }
                if (z12) {
                    if (this.f25457d != Integer.MAX_VALUE) {
                        synchronized (this) {
                            bq.n<? extends U> nVar = (bq.n) this.f25467w.poll();
                            if (nVar == null) {
                                this.f25468x--;
                            } else {
                                i(nVar);
                            }
                        }
                    } else {
                        continue;
                    }
                } else {
                    i11 = addAndGet(-i11);
                    if (i11 == 0) {
                        return;
                    }
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void h(a<T, U> aVar) {
            boolean z10;
            a<?, ?>[] aVarArr;
            do {
                AtomicReference<a<?, ?>[]> atomicReference = this.f25463r;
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
                    aVarArr = f25452y;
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

        /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
        
            if (decrementAndGet() == 0) goto L31;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v22 */
        /* JADX WARN: Type inference failed for: r3v23 */
        /* JADX WARN: Type inference failed for: r3v8, types: [iq.j] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void i(bq.n<? extends U> nVar) {
            boolean z10;
            boolean z11;
            boolean z12;
            Object call;
            iq.i<U> iVar;
            do {
                z10 = true;
                if (nVar instanceof Callable) {
                    try {
                        call = ((Callable) nVar).call();
                    } catch (Throwable th2) {
                        a7.g.P(th2);
                        nr.c cVar = this.f25461p;
                        cVar.getClass();
                        tq.e.a(cVar, th2);
                        f();
                    }
                    if (call != null) {
                        if (get() == 0 && compareAndSet(0, 1)) {
                            this.f25454a.c(call);
                        } else {
                            iq.i<U> iVar2 = this.f25459f;
                            ?? r32 = iVar2;
                            if (iVar2 == false) {
                                if (this.f25457d == Integer.MAX_VALUE) {
                                    iVar = new pq.b(this.f25458e);
                                } else {
                                    iVar = new pq.a(this.f25457d);
                                }
                                this.f25459f = iVar;
                                r32 = iVar;
                            }
                            if (!r32.offer(call)) {
                                onError(new IllegalStateException("Scalar queue full?!"));
                            } else if (getAndIncrement() != 0) {
                                z12 = false;
                                if (!z12 && this.f25457d != Integer.MAX_VALUE) {
                                    synchronized (this) {
                                        nVar = (bq.n) this.f25467w.poll();
                                        if (nVar == null) {
                                            this.f25468x--;
                                        } else {
                                            z10 = false;
                                        }
                                    }
                                } else {
                                    return;
                                }
                            }
                        }
                        g();
                    }
                    z12 = true;
                    if (!z12) {
                        return;
                    } else {
                        return;
                    }
                }
                long j10 = this.f25465t;
                this.f25465t = 1 + j10;
                a<?, ?> aVar = new a<>(this, j10);
                while (true) {
                    AtomicReference<a<?, ?>[]> atomicReference = this.f25463r;
                    a<?, ?>[] aVarArr = atomicReference.get();
                    if (aVarArr == f25453z) {
                        gq.b.dispose(aVar);
                        z10 = false;
                        break;
                    }
                    int length = aVarArr.length;
                    a<?, ?>[] aVarArr2 = new a[length + 1];
                    System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
                    aVarArr2[length] = aVar;
                    while (true) {
                        if (atomicReference.compareAndSet(aVarArr, aVarArr2)) {
                            z11 = true;
                            break;
                        } else if (atomicReference.get() != aVarArr) {
                            z11 = false;
                            break;
                        }
                    }
                    if (z11) {
                        break;
                    }
                }
                if (z10) {
                    nVar.d(aVar);
                    return;
                }
                return;
            } while (!z10);
            f();
        }

        @Override // bq.o
        public final void onError(Throwable th2) {
            if (this.f25460i) {
                uq.a.b(th2);
                return;
            }
            nr.c cVar = this.f25461p;
            cVar.getClass();
            if (tq.e.a(cVar, th2)) {
                this.f25460i = true;
                f();
            } else {
                uq.a.b(th2);
            }
        }
    }

    public f(bq.m mVar, a2.d dVar, int i10) {
        super(mVar);
        this.f25443b = dVar;
        this.f25444c = false;
        this.f25445d = a.e.API_PRIORITY_OTHER;
        this.f25446e = i10;
    }

    @Override // bq.m
    public final void e(o<? super U> oVar) {
        boolean z10;
        fq.c<? super T, ? extends bq.n<? extends U>> cVar = this.f25443b;
        bq.n<T> nVar = this.f25428a;
        if (nVar instanceof Callable) {
            try {
                a0.f fVar = (Object) ((Callable) nVar).call();
                if (fVar == null) {
                    gq.c.complete(oVar);
                } else {
                    try {
                        bq.n<? extends U> apply = cVar.apply(fVar);
                        t.Z(apply, "The mapper returned a null ObservableSource");
                        bq.n<? extends U> nVar2 = apply;
                        if (nVar2 instanceof Callable) {
                            try {
                                Object call = ((Callable) nVar2).call();
                                if (call == null) {
                                    gq.c.complete(oVar);
                                } else {
                                    l lVar = new l(call, oVar);
                                    oVar.b(lVar);
                                    lVar.run();
                                }
                            } catch (Throwable th2) {
                                a7.g.P(th2);
                                gq.c.error(th2, oVar);
                            }
                        } else {
                            nVar2.d(oVar);
                        }
                    } catch (Throwable th3) {
                        a7.g.P(th3);
                        gq.c.error(th3, oVar);
                    }
                }
            } catch (Throwable th4) {
                a7.g.P(th4);
                gq.c.error(th4, oVar);
            }
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return;
        }
        nVar.d(new b(oVar, this.f25443b, this.f25444c, this.f25445d, this.f25446e));
    }
}
