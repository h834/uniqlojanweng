package tr;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import nr.e;
import nr.f;
import wq.n;
import yq.k;

/* compiled from: BehaviorSubject.java */
/* loaded from: classes2.dex */
public final class a<T> extends d<T> {

    /* renamed from: i, reason: collision with root package name */
    public static final C0451a[] f31921i = new C0451a[0];

    /* renamed from: p, reason: collision with root package name */
    public static final C0451a[] f31922p = new C0451a[0];

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference<Object> f31923a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReference<C0451a<T>[]> f31924b;

    /* renamed from: c, reason: collision with root package name */
    public final Lock f31925c;

    /* renamed from: d, reason: collision with root package name */
    public final Lock f31926d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicReference<Throwable> f31927e;

    /* renamed from: f, reason: collision with root package name */
    public long f31928f;

    /* compiled from: BehaviorSubject.java */
    /* renamed from: tr.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0451a<T> implements xq.b, k {

        /* renamed from: a, reason: collision with root package name */
        public final n<? super T> f31929a;

        /* renamed from: b, reason: collision with root package name */
        public final a<T> f31930b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f31931c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f31932d;

        /* renamed from: e, reason: collision with root package name */
        public nr.a<Object> f31933e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f31934f;

        /* renamed from: i, reason: collision with root package name */
        public volatile boolean f31935i;

        /* renamed from: p, reason: collision with root package name */
        public long f31936p;

        public C0451a(n<? super T> nVar, a<T> aVar) {
            this.f31929a = nVar;
            this.f31930b = aVar;
        }

        public final void a(long j10, Object obj) {
            if (this.f31935i) {
                return;
            }
            if (!this.f31934f) {
                synchronized (this) {
                    if (this.f31935i) {
                        return;
                    }
                    if (this.f31936p == j10) {
                        return;
                    }
                    if (this.f31932d) {
                        nr.a<Object> aVar = this.f31933e;
                        if (aVar == null) {
                            aVar = new nr.a<>();
                            this.f31933e = aVar;
                        }
                        aVar.a(obj);
                        return;
                    }
                    this.f31931c = true;
                    this.f31934f = true;
                }
            }
            test(obj);
        }

        @Override // xq.b
        public final void dispose() {
            if (!this.f31935i) {
                this.f31935i = true;
                this.f31930b.H(this);
            }
        }

        @Override // yq.k
        public final boolean test(Object obj) {
            if (!this.f31935i && !f.accept(obj, this.f31929a)) {
                return false;
            }
            return true;
        }
    }

    public a(T t7) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f31925c = reentrantReadWriteLock.readLock();
        this.f31926d = reentrantReadWriteLock.writeLock();
        this.f31924b = new AtomicReference<>(f31921i);
        this.f31923a = new AtomicReference<>(t7);
        this.f31927e = new AtomicReference<>();
    }

    public static <T> a<T> D() {
        return new a<>(null);
    }

    public static <T> a<T> E(T t7) {
        Objects.requireNonNull(t7, "defaultValue is null");
        return new a<>(t7);
    }

    public final T F() {
        Object obj = this.f31923a.get();
        if (!f.isComplete(obj) && !f.isError(obj)) {
            return (T) f.getValue(obj);
        }
        return null;
    }

    public final boolean G() {
        Object obj = this.f31923a.get();
        if (obj != null && !f.isComplete(obj) && !f.isError(obj)) {
            return true;
        }
        return false;
    }

    public final void H(C0451a<T> c0451a) {
        boolean z10;
        C0451a<T>[] c0451aArr;
        do {
            AtomicReference<C0451a<T>[]> atomicReference = this.f31924b;
            C0451a<T>[] c0451aArr2 = atomicReference.get();
            int length = c0451aArr2.length;
            if (length == 0) {
                return;
            }
            z10 = false;
            int i10 = 0;
            while (true) {
                if (i10 < length) {
                    if (c0451aArr2[i10] == c0451a) {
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
                c0451aArr = f31921i;
            } else {
                C0451a<T>[] c0451aArr3 = new C0451a[length - 1];
                System.arraycopy(c0451aArr2, 0, c0451aArr3, 0, i10);
                System.arraycopy(c0451aArr2, i10 + 1, c0451aArr3, i10, (length - i10) - 1);
                c0451aArr = c0451aArr3;
            }
            while (true) {
                if (atomicReference.compareAndSet(c0451aArr2, c0451aArr)) {
                    z10 = true;
                    break;
                } else if (atomicReference.get() != c0451aArr2) {
                    break;
                }
            }
        } while (!z10);
    }

    @Override // wq.n
    public final void a() {
        int i10;
        boolean z10;
        AtomicReference<Throwable> atomicReference = this.f31927e;
        e.a aVar = e.f25512a;
        while (true) {
            if (atomicReference.compareAndSet(null, aVar)) {
                z10 = true;
                break;
            } else if (atomicReference.get() != null) {
                z10 = false;
                break;
            }
        }
        if (!z10) {
            return;
        }
        Object complete = f.complete();
        Lock lock = this.f31926d;
        lock.lock();
        this.f31928f++;
        this.f31923a.lazySet(complete);
        lock.unlock();
        for (C0451a<T> c0451a : this.f31924b.getAndSet(f31922p)) {
            c0451a.a(this.f31928f, complete);
        }
    }

    @Override // wq.n
    public final void b(xq.b bVar) {
        if (this.f31927e.get() != null) {
            bVar.dispose();
        }
    }

    @Override // wq.n
    public final void c(T t7) {
        e.b(t7, "onNext called with a null value.");
        if (this.f31927e.get() != null) {
            return;
        }
        Object next = f.next(t7);
        Lock lock = this.f31926d;
        lock.lock();
        this.f31928f++;
        this.f31923a.lazySet(next);
        lock.unlock();
        for (C0451a<T> c0451a : this.f31924b.get()) {
            c0451a.a(this.f31928f, next);
        }
    }

    @Override // wq.n
    public final void onError(Throwable th2) {
        int i10;
        boolean z10;
        e.b(th2, "onError called with a null Throwable.");
        AtomicReference<Throwable> atomicReference = this.f31927e;
        while (true) {
            if (atomicReference.compareAndSet(null, th2)) {
                z10 = true;
                break;
            } else if (atomicReference.get() != null) {
                z10 = false;
                break;
            }
        }
        if (!z10) {
            rr.a.a(th2);
            return;
        }
        Object error = f.error(th2);
        Lock lock = this.f31926d;
        lock.lock();
        this.f31928f++;
        this.f31923a.lazySet(error);
        lock.unlock();
        for (C0451a<T> c0451a : this.f31924b.getAndSet(f31922p)) {
            c0451a.a(this.f31928f, error);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x008d, code lost:
    
        r8 = r8.f25509a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x008f, code lost:
    
        if (r8 == null) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0091, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0093, code lost:
    
        if (r1 >= 4) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0095, code lost:
    
        r3 = r8[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0097, code lost:
    
        if (r3 != null) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x009e, code lost:
    
        if (r0.test(r3) == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00a1, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00a4, code lost:
    
        r8 = r8[4];
     */
    @Override // wq.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w(n<? super T> nVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        C0451a<T> c0451a = new C0451a<>(nVar, this);
        nVar.b(c0451a);
        while (true) {
            AtomicReference<C0451a<T>[]> atomicReference = this.f31924b;
            C0451a<T>[] c0451aArr = atomicReference.get();
            if (c0451aArr == f31922p) {
                z10 = false;
                break;
            }
            int length = c0451aArr.length;
            C0451a<T>[] c0451aArr2 = new C0451a[length + 1];
            System.arraycopy(c0451aArr, 0, c0451aArr2, 0, length);
            c0451aArr2[length] = c0451a;
            while (true) {
                if (atomicReference.compareAndSet(c0451aArr, c0451aArr2)) {
                    z12 = true;
                    break;
                } else if (atomicReference.get() != c0451aArr) {
                    z12 = false;
                    break;
                }
            }
            if (z12) {
                z10 = true;
                break;
            }
        }
        if (z10) {
            if (c0451a.f31935i) {
                H(c0451a);
                return;
            }
            if (!c0451a.f31935i) {
                synchronized (c0451a) {
                    if (!c0451a.f31935i) {
                        if (!c0451a.f31931c) {
                            a<T> aVar = c0451a.f31930b;
                            Lock lock = aVar.f31925c;
                            lock.lock();
                            c0451a.f31936p = aVar.f31928f;
                            Object obj = aVar.f31923a.get();
                            lock.unlock();
                            if (obj != null) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            c0451a.f31932d = z11;
                            c0451a.f31931c = true;
                            if (obj != null && !c0451a.test(obj)) {
                                while (!c0451a.f31935i) {
                                    synchronized (c0451a) {
                                        nr.a<Object> aVar2 = c0451a.f31933e;
                                        if (aVar2 == null) {
                                            c0451a.f31932d = false;
                                        } else {
                                            c0451a.f31933e = null;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return;
            }
            return;
        }
        Throwable th2 = this.f31927e.get();
        if (th2 == e.f25512a) {
            nVar.a();
        } else {
            nVar.onError(th2);
        }
    }
}
