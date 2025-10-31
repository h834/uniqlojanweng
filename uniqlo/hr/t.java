package hr;

import java.util.ArrayDeque;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: ObservableFlatMap.java */
/* loaded from: classes2.dex */
public final class t<T, U> extends hr.a<T, U> {

    /* renamed from: b, reason: collision with root package name */
    public final yq.j<? super T, ? extends wq.m<? extends U>> f16444b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f16445c;

    /* renamed from: d, reason: collision with root package name */
    public final int f16446d;

    /* renamed from: e, reason: collision with root package name */
    public final int f16447e;

    /* compiled from: ObservableFlatMap.java */
    /* loaded from: classes2.dex */
    public static final class a<T, U> extends AtomicReference<xq.b> implements wq.n<U> {

        /* renamed from: a, reason: collision with root package name */
        public final b<T, U> f16448a;

        /* renamed from: b, reason: collision with root package name */
        public volatile boolean f16449b;

        /* renamed from: c, reason: collision with root package name */
        public volatile br.f<U> f16450c;

        /* renamed from: d, reason: collision with root package name */
        public int f16451d;

        public a(b bVar) {
            this.f16448a = bVar;
        }

        @Override // wq.n
        public final void a() {
            this.f16449b = true;
            this.f16448a.f();
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            if (zq.b.setOnce(this, bVar) && (bVar instanceof br.b)) {
                br.b bVar2 = (br.b) bVar;
                int requestFusion = bVar2.requestFusion(7);
                if (requestFusion == 1) {
                    this.f16451d = requestFusion;
                    this.f16450c = bVar2;
                    this.f16449b = true;
                    this.f16448a.f();
                    return;
                }
                if (requestFusion == 2) {
                    this.f16451d = requestFusion;
                    this.f16450c = bVar2;
                }
            }
        }

        @Override // wq.n
        public final void c(U u) {
            if (this.f16451d == 0) {
                b<T, U> bVar = this.f16448a;
                if (bVar.get() == 0 && bVar.compareAndSet(0, 1)) {
                    bVar.f16454a.c(u);
                    if (bVar.decrementAndGet() == 0) {
                        return;
                    }
                } else {
                    br.f fVar = this.f16450c;
                    if (fVar == null) {
                        fVar = new jr.c(bVar.f16458e);
                        this.f16450c = fVar;
                    }
                    fVar.offer(u);
                    if (bVar.getAndIncrement() != 0) {
                        return;
                    }
                }
                bVar.g();
                return;
            }
            this.f16448a.f();
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            if (this.f16448a.f16461p.c(th2)) {
                b<T, U> bVar = this.f16448a;
                if (!bVar.f16456c) {
                    bVar.e();
                }
                this.f16449b = true;
                this.f16448a.f();
            }
        }
    }

    /* compiled from: ObservableFlatMap.java */
    /* loaded from: classes2.dex */
    public static final class b<T, U> extends AtomicInteger implements xq.b, wq.n<T> {

        /* renamed from: x, reason: collision with root package name */
        public static final a<?, ?>[] f16452x = new a[0];

        /* renamed from: y, reason: collision with root package name */
        public static final a<?, ?>[] f16453y = new a[0];

        /* renamed from: a, reason: collision with root package name */
        public final wq.n<? super U> f16454a;

        /* renamed from: b, reason: collision with root package name */
        public final yq.j<? super T, ? extends wq.m<? extends U>> f16455b;

        /* renamed from: c, reason: collision with root package name */
        public final boolean f16456c;

        /* renamed from: d, reason: collision with root package name */
        public final int f16457d;

        /* renamed from: e, reason: collision with root package name */
        public final int f16458e;

        /* renamed from: f, reason: collision with root package name */
        public volatile br.e<U> f16459f;

        /* renamed from: i, reason: collision with root package name */
        public volatile boolean f16460i;

        /* renamed from: p, reason: collision with root package name */
        public final nr.c f16461p = new nr.c();

        /* renamed from: q, reason: collision with root package name */
        public volatile boolean f16462q;

        /* renamed from: r, reason: collision with root package name */
        public final AtomicReference<a<?, ?>[]> f16463r;

        /* renamed from: s, reason: collision with root package name */
        public xq.b f16464s;

        /* renamed from: t, reason: collision with root package name */
        public long f16465t;
        public int u;

        /* renamed from: v, reason: collision with root package name */
        public final ArrayDeque f16466v;

        /* renamed from: w, reason: collision with root package name */
        public int f16467w;

        public b(int i10, int i11, wq.n nVar, yq.j jVar, boolean z10) {
            this.f16454a = nVar;
            this.f16455b = jVar;
            this.f16456c = z10;
            this.f16457d = i10;
            this.f16458e = i11;
            if (i10 != Integer.MAX_VALUE) {
                this.f16466v = new ArrayDeque(i10);
            }
            this.f16463r = new AtomicReference<>(f16452x);
        }

        @Override // wq.n
        public final void a() {
            if (this.f16460i) {
                return;
            }
            this.f16460i = true;
            f();
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            if (zq.b.validate(this.f16464s, bVar)) {
                this.f16464s = bVar;
                this.f16454a.b(this);
            }
        }

        @Override // wq.n
        public final void c(T t7) {
            if (this.f16460i) {
                return;
            }
            try {
                wq.m<? extends U> apply = this.f16455b.apply(t7);
                Objects.requireNonNull(apply, "The mapper returned a null ObservableSource");
                wq.m<? extends U> mVar = apply;
                if (this.f16457d != Integer.MAX_VALUE) {
                    synchronized (this) {
                        int i10 = this.f16467w;
                        if (i10 == this.f16457d) {
                            this.f16466v.offer(mVar);
                            return;
                        }
                        this.f16467w = i10 + 1;
                    }
                }
                i(mVar);
            } catch (Throwable th2) {
                fe.b.o(th2);
                this.f16464s.dispose();
                onError(th2);
            }
        }

        public final boolean d() {
            if (this.f16462q) {
                return true;
            }
            Throwable th2 = (Throwable) this.f16461p.get();
            if (!this.f16456c && th2 != null) {
                e();
                this.f16461p.g(this.f16454a);
                return true;
            }
            return false;
        }

        @Override // xq.b
        public final void dispose() {
            this.f16462q = true;
            if (e()) {
                this.f16461p.d();
            }
        }

        public final boolean e() {
            this.f16464s.dispose();
            AtomicReference<a<?, ?>[]> atomicReference = this.f16463r;
            a<?, ?>[] aVarArr = f16453y;
            a<?, ?>[] andSet = atomicReference.getAndSet(aVarArr);
            if (andSet == aVarArr) {
                return false;
            }
            for (a<?, ?> aVar : andSet) {
                aVar.getClass();
                zq.b.dispose(aVar);
            }
            return true;
        }

        public final void f() {
            if (getAndIncrement() == 0) {
                g();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:40:0x007d, code lost:
        
            if (r10 != null) goto L77;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00ad, code lost:
        
            r10 = r9.f16449b;
            r11 = r9.f16450c;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x00b1, code lost:
        
            if (r10 == false) goto L65;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00b3, code lost:
        
            if (r11 == null) goto L64;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00b9, code lost:
        
            if (r11.isEmpty() == false) goto L65;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00bb, code lost:
        
            h(r9);
            r4 = r4 + 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x00c0, code lost:
        
            r5 = r5 + 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00c2, code lost:
        
            if (r5 != r8) goto L104;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x00c4, code lost:
        
            r5 = 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x00c5, code lost:
        
            r6 = r6 + 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x007f, code lost:
        
            r11 = r10.poll();
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x0083, code lost:
        
            if (r11 != null) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x0086, code lost:
        
            r0.c(r11);
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x008d, code lost:
        
            if (d() == false) goto L106;
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x008f, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:63:0x0090, code lost:
        
            r10 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:64:0x0091, code lost:
        
            fe.b.o(r10);
            zq.b.dispose(r9);
            r12.f16461p.c(r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x00a0, code lost:
        
            if (d() != false) goto L86;
         */
        /* JADX WARN: Code restructure failed: missing block: B:66:0x00a3, code lost:
        
            h(r9);
            r4 = r4 + 1;
            r5 = r5 + 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:67:0x00aa, code lost:
        
            if (r5 != r8) goto L103;
         */
        /* JADX WARN: Code restructure failed: missing block: B:70:0x00a2, code lost:
        
            return;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void g() {
            int i10;
            wq.n<? super U> nVar = this.f16454a;
            int i11 = 1;
            while (!d()) {
                br.e<U> eVar = this.f16459f;
                int i12 = 0;
                if (eVar != null) {
                    while (!d()) {
                        U poll = eVar.poll();
                        if (poll != null) {
                            nVar.c(poll);
                            i12++;
                        }
                    }
                    return;
                }
                if (i12 != 0) {
                    if (this.f16457d != Integer.MAX_VALUE) {
                        j(i12);
                    }
                } else {
                    boolean z10 = this.f16460i;
                    br.e<U> eVar2 = this.f16459f;
                    a<?, ?>[] aVarArr = this.f16463r.get();
                    int length = aVarArr.length;
                    if (this.f16457d != Integer.MAX_VALUE) {
                        synchronized (this) {
                            i10 = this.f16466v.size();
                        }
                    } else {
                        i10 = 0;
                    }
                    if (z10 && ((eVar2 == null || eVar2.isEmpty()) && length == 0 && i10 == 0)) {
                        this.f16461p.g(this.f16454a);
                        return;
                    }
                    if (length != 0) {
                        int min = Math.min(length - 1, this.u);
                        int i13 = 0;
                        while (i13 < length) {
                            if (d()) {
                                return;
                            }
                            a<T, U> aVar = aVarArr[min];
                            br.f<U> fVar = aVar.f16450c;
                        }
                        this.u = min;
                    }
                    if (i12 != 0) {
                        if (this.f16457d != Integer.MAX_VALUE) {
                            j(i12);
                        }
                    } else {
                        i11 = addAndGet(-i11);
                        if (i11 == 0) {
                            return;
                        }
                    }
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void h(a<T, U> aVar) {
            boolean z10;
            a<?, ?>[] aVarArr;
            do {
                AtomicReference<a<?, ?>[]> atomicReference = this.f16463r;
                a<?, ?>[] aVarArr2 = atomicReference.get();
                int length = aVarArr2.length;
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
                    aVarArr = f16452x;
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
        
            if (decrementAndGet() == 0) goto L28;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v22 */
        /* JADX WARN: Type inference failed for: r3v23 */
        /* JADX WARN: Type inference failed for: r3v9, types: [br.f] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void i(wq.m<? extends U> mVar) {
            boolean z10;
            boolean z11;
            boolean z12;
            Object obj;
            br.e<U> eVar;
            do {
                z10 = true;
                if (mVar instanceof yq.l) {
                    try {
                        obj = ((yq.l) mVar).get();
                    } catch (Throwable th2) {
                        fe.b.o(th2);
                        this.f16461p.c(th2);
                        f();
                    }
                    if (obj != null) {
                        if (get() == 0 && compareAndSet(0, 1)) {
                            this.f16454a.c(obj);
                        } else {
                            br.e<U> eVar2 = this.f16459f;
                            ?? r32 = eVar2;
                            if (eVar2 == false) {
                                if (this.f16457d == Integer.MAX_VALUE) {
                                    eVar = new jr.c(this.f16458e);
                                } else {
                                    eVar = new jr.b(this.f16457d);
                                }
                                this.f16459f = eVar;
                                r32 = eVar;
                            }
                            r32.offer(obj);
                            if (getAndIncrement() != 0) {
                                z12 = false;
                                if (!z12 && this.f16457d != Integer.MAX_VALUE) {
                                    synchronized (this) {
                                        mVar = (wq.m) this.f16466v.poll();
                                        if (mVar == null) {
                                            this.f16467w--;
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
                this.f16465t++;
                a<?, ?> aVar = new a<>(this);
                while (true) {
                    AtomicReference<a<?, ?>[]> atomicReference = this.f16463r;
                    a<?, ?>[] aVarArr = atomicReference.get();
                    if (aVarArr == f16453y) {
                        zq.b.dispose(aVar);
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
                    mVar.d(aVar);
                    return;
                }
                return;
            } while (!z10);
            f();
        }

        public final void j(int i10) {
            while (true) {
                int i11 = i10 - 1;
                if (i10 != 0) {
                    synchronized (this) {
                        wq.m<? extends U> mVar = (wq.m) this.f16466v.poll();
                        if (mVar == null) {
                            this.f16467w--;
                        } else {
                            i(mVar);
                        }
                    }
                    i10 = i11;
                } else {
                    return;
                }
            }
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            if (this.f16460i) {
                rr.a.a(th2);
            } else if (this.f16461p.c(th2)) {
                this.f16460i = true;
                f();
            }
        }
    }

    public t(wq.m mVar, yq.j jVar, int i10, int i11) {
        super(mVar);
        this.f16444b = jVar;
        this.f16445c = false;
        this.f16446d = i10;
        this.f16447e = i11;
    }

    @Override // wq.j
    public final void w(wq.n<? super U> nVar) {
        yq.j<? super T, ? extends wq.m<? extends U>> jVar = this.f16444b;
        wq.m<T> mVar = this.f16145a;
        if (o0.a(mVar, nVar, jVar)) {
            return;
        }
        mVar.d(new b(this.f16446d, this.f16447e, nVar, this.f16444b, this.f16445c));
    }
}
