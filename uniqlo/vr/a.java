package vr;

import bq.o;
import fq.d;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import tq.e;
import tq.f;

/* compiled from: BehaviorSubject.java */
/* loaded from: classes2.dex */
public final class a<T> extends b<T> {

    /* renamed from: i, reason: collision with root package name */
    public static final Object[] f33640i = new Object[0];

    /* renamed from: p, reason: collision with root package name */
    public static final C0487a[] f33641p = new C0487a[0];

    /* renamed from: q, reason: collision with root package name */
    public static final C0487a[] f33642q = new C0487a[0];

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference<Object> f33643a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReference<C0487a<T>[]> f33644b;

    /* renamed from: c, reason: collision with root package name */
    public final Lock f33645c;

    /* renamed from: d, reason: collision with root package name */
    public final Lock f33646d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicReference<Throwable> f33647e;

    /* renamed from: f, reason: collision with root package name */
    public long f33648f;

    /* compiled from: BehaviorSubject.java */
    /* renamed from: vr.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0487a<T> implements dq.b, d {

        /* renamed from: a, reason: collision with root package name */
        public final o<? super T> f33649a;

        /* renamed from: b, reason: collision with root package name */
        public final a<T> f33650b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f33651c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f33652d;

        /* renamed from: e, reason: collision with root package name */
        public tq.a<Object> f33653e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f33654f;

        /* renamed from: i, reason: collision with root package name */
        public volatile boolean f33655i;

        /* renamed from: p, reason: collision with root package name */
        public long f33656p;

        public C0487a(o<? super T> oVar, a<T> aVar) {
            this.f33649a = oVar;
            this.f33650b = aVar;
        }

        public final void a(long j10, Object obj) {
            if (this.f33655i) {
                return;
            }
            if (!this.f33654f) {
                synchronized (this) {
                    if (this.f33655i) {
                        return;
                    }
                    if (this.f33656p == j10) {
                        return;
                    }
                    if (this.f33652d) {
                        tq.a<Object> aVar = this.f33653e;
                        if (aVar == null) {
                            aVar = new tq.a<>();
                            this.f33653e = aVar;
                        }
                        int i10 = aVar.f31911c;
                        if (i10 == 4) {
                            Object[] objArr = new Object[5];
                            aVar.f31910b[4] = objArr;
                            aVar.f31910b = objArr;
                            i10 = 0;
                        }
                        aVar.f31910b[i10] = obj;
                        aVar.f31911c = i10 + 1;
                        return;
                    }
                    this.f33651c = true;
                    this.f33654f = true;
                }
            }
            test(obj);
        }

        @Override // dq.b
        public final void dispose() {
            if (!this.f33655i) {
                this.f33655i = true;
                this.f33650b.f(this);
            }
        }

        @Override // fq.d
        public final boolean test(Object obj) {
            if (!this.f33655i && !f.accept(obj, this.f33649a)) {
                return false;
            }
            return true;
        }
    }

    public a() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f33645c = reentrantReadWriteLock.readLock();
        this.f33646d = reentrantReadWriteLock.writeLock();
        this.f33644b = new AtomicReference<>(f33641p);
        this.f33643a = new AtomicReference<>();
        this.f33647e = new AtomicReference<>();
    }

    @Override // bq.o
    public final void a() {
        int i10;
        boolean z10;
        AtomicReference<Throwable> atomicReference = this.f33647e;
        e.a aVar = e.f31913a;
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
        AtomicReference<C0487a<T>[]> atomicReference2 = this.f33644b;
        C0487a<T>[] c0487aArr = f33642q;
        C0487a<T>[] andSet = atomicReference2.getAndSet(c0487aArr);
        if (andSet != c0487aArr) {
            Lock lock = this.f33646d;
            lock.lock();
            this.f33648f++;
            this.f33643a.lazySet(complete);
            lock.unlock();
        }
        for (C0487a<T> c0487a : andSet) {
            c0487a.a(this.f33648f, complete);
        }
    }

    @Override // bq.o
    public final void b(dq.b bVar) {
        if (this.f33647e.get() != null) {
            bVar.dispose();
        }
    }

    @Override // bq.o
    public final void c(T t7) {
        if (t7 != null) {
            if (this.f33647e.get() != null) {
                return;
            }
            Object next = f.next(t7);
            Lock lock = this.f33646d;
            lock.lock();
            this.f33648f++;
            this.f33643a.lazySet(next);
            lock.unlock();
            for (C0487a<T> c0487a : this.f33644b.get()) {
                c0487a.a(this.f33648f, next);
            }
            return;
        }
        throw new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x008d, code lost:
    
        r8 = r8.f31909a;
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
    @Override // bq.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(o<? super T> oVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        C0487a<T> c0487a = new C0487a<>(oVar, this);
        oVar.b(c0487a);
        while (true) {
            AtomicReference<C0487a<T>[]> atomicReference = this.f33644b;
            C0487a<T>[] c0487aArr = atomicReference.get();
            if (c0487aArr == f33642q) {
                z10 = false;
                break;
            }
            int length = c0487aArr.length;
            C0487a<T>[] c0487aArr2 = new C0487a[length + 1];
            System.arraycopy(c0487aArr, 0, c0487aArr2, 0, length);
            c0487aArr2[length] = c0487a;
            while (true) {
                if (atomicReference.compareAndSet(c0487aArr, c0487aArr2)) {
                    z12 = true;
                    break;
                } else if (atomicReference.get() != c0487aArr) {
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
            if (c0487a.f33655i) {
                f(c0487a);
                return;
            }
            if (!c0487a.f33655i) {
                synchronized (c0487a) {
                    if (!c0487a.f33655i) {
                        if (!c0487a.f33651c) {
                            a<T> aVar = c0487a.f33650b;
                            Lock lock = aVar.f33645c;
                            lock.lock();
                            c0487a.f33656p = aVar.f33648f;
                            Object obj = aVar.f33643a.get();
                            lock.unlock();
                            if (obj != null) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            c0487a.f33652d = z11;
                            c0487a.f33651c = true;
                            if (obj != null && !c0487a.test(obj)) {
                                while (!c0487a.f33655i) {
                                    synchronized (c0487a) {
                                        tq.a<Object> aVar2 = c0487a.f33653e;
                                        if (aVar2 == null) {
                                            c0487a.f33652d = false;
                                        } else {
                                            c0487a.f33653e = null;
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
        Throwable th2 = this.f33647e.get();
        if (th2 == e.f31913a) {
            oVar.a();
        } else {
            oVar.onError(th2);
        }
    }

    public final void f(C0487a<T> c0487a) {
        boolean z10;
        C0487a<T>[] c0487aArr;
        do {
            AtomicReference<C0487a<T>[]> atomicReference = this.f33644b;
            C0487a<T>[] c0487aArr2 = atomicReference.get();
            int length = c0487aArr2.length;
            if (length == 0) {
                return;
            }
            z10 = false;
            int i10 = 0;
            while (true) {
                if (i10 < length) {
                    if (c0487aArr2[i10] == c0487a) {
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
                c0487aArr = f33641p;
            } else {
                C0487a<T>[] c0487aArr3 = new C0487a[length - 1];
                System.arraycopy(c0487aArr2, 0, c0487aArr3, 0, i10);
                System.arraycopy(c0487aArr2, i10 + 1, c0487aArr3, i10, (length - i10) - 1);
                c0487aArr = c0487aArr3;
            }
            while (true) {
                if (atomicReference.compareAndSet(c0487aArr2, c0487aArr)) {
                    z10 = true;
                    break;
                } else if (atomicReference.get() != c0487aArr2) {
                    break;
                }
            }
        } while (!z10);
    }

    @Override // bq.o
    public final void onError(Throwable th2) {
        int i10;
        boolean z10;
        if (th2 != null) {
            AtomicReference<Throwable> atomicReference = this.f33647e;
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
                uq.a.b(th2);
                return;
            }
            Object error = f.error(th2);
            AtomicReference<C0487a<T>[]> atomicReference2 = this.f33644b;
            C0487a<T>[] c0487aArr = f33642q;
            C0487a<T>[] andSet = atomicReference2.getAndSet(c0487aArr);
            if (andSet != c0487aArr) {
                Lock lock = this.f33646d;
                lock.lock();
                this.f33648f++;
                this.f33643a.lazySet(error);
                lock.unlock();
            }
            for (C0487a<T> c0487a : andSet) {
                c0487a.a(this.f33648f, error);
            }
            return;
        }
        throw new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
    }
}
