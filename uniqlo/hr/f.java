package hr;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: ObservableCombineLatest.java */
/* loaded from: classes2.dex */
public final class f<T, R> extends wq.j<R> {

    /* renamed from: a, reason: collision with root package name */
    public final wq.m<? extends T>[] f16229a;

    /* renamed from: c, reason: collision with root package name */
    public final yq.j<? super Object[], ? extends R> f16231c;

    /* renamed from: d, reason: collision with root package name */
    public final int f16232d;

    /* renamed from: b, reason: collision with root package name */
    public final Iterable<? extends wq.m<? extends T>> f16230b = null;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f16233e = false;

    /* compiled from: ObservableCombineLatest.java */
    /* loaded from: classes2.dex */
    public static final class a<T, R> extends AtomicReference<xq.b> implements wq.n<T> {

        /* renamed from: a, reason: collision with root package name */
        public final b<T, R> f16234a;

        /* renamed from: b, reason: collision with root package name */
        public final int f16235b;

        public a(b<T, R> bVar, int i10) {
            this.f16234a = bVar;
            this.f16235b = i10;
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x001b, code lost:
        
            if (r4 == r2.length) goto L15;
         */
        @Override // wq.n
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void a() {
            boolean z10;
            b<T, R> bVar = this.f16234a;
            int i10 = this.f16235b;
            synchronized (bVar) {
                Object[] objArr = bVar.f16239d;
                if (objArr != null) {
                    if (objArr[i10] == null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z10) {
                        int i11 = bVar.f16246s + 1;
                        bVar.f16246s = i11;
                    }
                    bVar.f16243p = true;
                    if (z10) {
                        bVar.a();
                    }
                    bVar.b();
                }
            }
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            zq.b.setOnce(this, bVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // wq.n
        public final void c(T t7) {
            boolean z10;
            b<T, R> bVar = this.f16234a;
            int i10 = this.f16235b;
            synchronized (bVar) {
                Object[] objArr = bVar.f16239d;
                if (objArr != null) {
                    Object obj = objArr[i10];
                    int i11 = bVar.f16245r;
                    if (obj == null) {
                        i11++;
                        bVar.f16245r = i11;
                    }
                    objArr[i10] = t7;
                    if (i11 == objArr.length) {
                        bVar.f16240e.offer(objArr.clone());
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        bVar.b();
                    }
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0027, code lost:
        
            if (r3 == r5.length) goto L18;
         */
        @Override // wq.n
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void onError(Throwable th2) {
            boolean z10;
            b<T, R> bVar = this.f16234a;
            int i10 = this.f16235b;
            if (bVar.f16244q.c(th2)) {
                boolean z11 = true;
                if (bVar.f16241f) {
                    synchronized (bVar) {
                        Object[] objArr = bVar.f16239d;
                        if (objArr != null) {
                            if (objArr[i10] == null) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (!z10) {
                                int i11 = bVar.f16246s + 1;
                                bVar.f16246s = i11;
                            }
                            bVar.f16243p = true;
                            z11 = z10;
                        } else {
                            return;
                        }
                    }
                }
                if (z11) {
                    bVar.a();
                }
                bVar.b();
            }
        }
    }

    /* compiled from: ObservableCombineLatest.java */
    /* loaded from: classes2.dex */
    public static final class b<T, R> extends AtomicInteger implements xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.n<? super R> f16236a;

        /* renamed from: b, reason: collision with root package name */
        public final yq.j<? super Object[], ? extends R> f16237b;

        /* renamed from: c, reason: collision with root package name */
        public final a<T, R>[] f16238c;

        /* renamed from: d, reason: collision with root package name */
        public Object[] f16239d;

        /* renamed from: e, reason: collision with root package name */
        public final jr.c<Object[]> f16240e;

        /* renamed from: f, reason: collision with root package name */
        public final boolean f16241f;

        /* renamed from: i, reason: collision with root package name */
        public volatile boolean f16242i;

        /* renamed from: p, reason: collision with root package name */
        public volatile boolean f16243p;

        /* renamed from: q, reason: collision with root package name */
        public final nr.c f16244q = new nr.c();

        /* renamed from: r, reason: collision with root package name */
        public int f16245r;

        /* renamed from: s, reason: collision with root package name */
        public int f16246s;

        public b(int i10, int i11, wq.n nVar, yq.j jVar, boolean z10) {
            this.f16236a = nVar;
            this.f16237b = jVar;
            this.f16241f = z10;
            this.f16239d = new Object[i10];
            a<T, R>[] aVarArr = new a[i10];
            for (int i12 = 0; i12 < i10; i12++) {
                aVarArr[i12] = new a<>(this, i12);
            }
            this.f16238c = aVarArr;
            this.f16240e = new jr.c<>(i11);
        }

        public final void a() {
            for (a<T, R> aVar : this.f16238c) {
                aVar.getClass();
                zq.b.dispose(aVar);
            }
        }

        public final void b() {
            boolean z10;
            if (getAndIncrement() != 0) {
                return;
            }
            jr.c<Object[]> cVar = this.f16240e;
            wq.n<? super R> nVar = this.f16236a;
            boolean z11 = this.f16241f;
            int i10 = 1;
            while (!this.f16242i) {
                if (!z11 && this.f16244q.get() != null) {
                    a();
                    synchronized (this) {
                        this.f16239d = null;
                    }
                    cVar.clear();
                    this.f16244q.g(nVar);
                    return;
                }
                boolean z12 = this.f16243p;
                Object[] poll = cVar.poll();
                if (poll == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z12 && z10) {
                    synchronized (this) {
                        this.f16239d = null;
                    }
                    cVar.clear();
                    this.f16244q.g(nVar);
                    return;
                }
                if (z10) {
                    i10 = addAndGet(-i10);
                    if (i10 == 0) {
                        return;
                    }
                } else {
                    try {
                        R apply = this.f16237b.apply(poll);
                        Objects.requireNonNull(apply, "The combiner returned a null value");
                        nVar.c(apply);
                    } catch (Throwable th2) {
                        fe.b.o(th2);
                        this.f16244q.c(th2);
                        a();
                        synchronized (this) {
                            this.f16239d = null;
                            cVar.clear();
                            this.f16244q.g(nVar);
                            return;
                        }
                    }
                }
            }
            synchronized (this) {
                this.f16239d = null;
            }
            cVar.clear();
            this.f16244q.d();
        }

        @Override // xq.b
        public final void dispose() {
            if (!this.f16242i) {
                this.f16242i = true;
                a();
                b();
            }
        }
    }

    public f(wq.m[] mVarArr, yq.j jVar, int i10) {
        this.f16229a = mVarArr;
        this.f16231c = jVar;
        this.f16232d = i10;
    }

    @Override // wq.j
    public final void w(wq.n<? super R> nVar) {
        int length;
        wq.m<? extends T>[] mVarArr = this.f16229a;
        if (mVarArr == null) {
            mVarArr = new wq.m[8];
            try {
                length = 0;
                for (wq.m<? extends T> mVar : this.f16230b) {
                    if (length == mVarArr.length) {
                        wq.m<? extends T>[] mVarArr2 = new wq.m[(length >> 2) + length];
                        System.arraycopy(mVarArr, 0, mVarArr2, 0, length);
                        mVarArr = mVarArr2;
                    }
                    int i10 = length + 1;
                    Objects.requireNonNull(mVar, "The Iterator returned a null ObservableSource");
                    mVarArr[length] = mVar;
                    length = i10;
                }
            } catch (Throwable th2) {
                fe.b.o(th2);
                zq.c.error(th2, nVar);
                return;
            }
        } else {
            length = mVarArr.length;
        }
        if (length == 0) {
            zq.c.complete(nVar);
            return;
        }
        b bVar = new b(length, this.f16232d, nVar, this.f16231c, this.f16233e);
        a<T, R>[] aVarArr = bVar.f16238c;
        int length2 = aVarArr.length;
        bVar.f16236a.b(bVar);
        for (int i11 = 0; i11 < length2 && !bVar.f16243p && !bVar.f16242i; i11++) {
            mVarArr[i11].d(aVarArr[i11]);
        }
    }
}
