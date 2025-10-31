package tr;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import nr.e;
import wq.n;

/* compiled from: PublishSubject.java */
/* loaded from: classes2.dex */
public final class b<T> extends d<T> {

    /* renamed from: c, reason: collision with root package name */
    public static final a[] f31937c = new a[0];

    /* renamed from: d, reason: collision with root package name */
    public static final a[] f31938d = new a[0];

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference<a<T>[]> f31939a = new AtomicReference<>(f31938d);

    /* renamed from: b, reason: collision with root package name */
    public Throwable f31940b;

    /* compiled from: PublishSubject.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends AtomicBoolean implements xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final n<? super T> f31941a;

        /* renamed from: b, reason: collision with root package name */
        public final b<T> f31942b;

        public a(n<? super T> nVar, b<T> bVar) {
            this.f31941a = nVar;
            this.f31942b = bVar;
        }

        @Override // xq.b
        public final void dispose() {
            if (compareAndSet(false, true)) {
                this.f31942b.D(this);
            }
        }
    }

    public final void D(a<T> aVar) {
        a<T>[] aVarArr;
        boolean z10;
        do {
            AtomicReference<a<T>[]> atomicReference = this.f31939a;
            a<T>[] aVarArr2 = atomicReference.get();
            if (aVarArr2 != f31937c && aVarArr2 != (aVarArr = f31938d)) {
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
                if (length != 1) {
                    aVarArr = new a[length - 1];
                    System.arraycopy(aVarArr2, 0, aVarArr, 0, i10);
                    System.arraycopy(aVarArr2, i10 + 1, aVarArr, i10, (length - i10) - 1);
                }
                while (true) {
                    if (atomicReference.compareAndSet(aVarArr2, aVarArr)) {
                        z10 = true;
                        break;
                    } else if (atomicReference.get() != aVarArr2) {
                        break;
                    }
                }
            } else {
                return;
            }
        } while (!z10);
    }

    @Override // wq.n
    public final void a() {
        AtomicReference<a<T>[]> atomicReference = this.f31939a;
        a<T>[] aVarArr = atomicReference.get();
        a<T>[] aVarArr2 = f31937c;
        if (aVarArr == aVarArr2) {
            return;
        }
        a<T>[] andSet = atomicReference.getAndSet(aVarArr2);
        for (a<T> aVar : andSet) {
            if (!aVar.get()) {
                aVar.f31941a.a();
            }
        }
    }

    @Override // wq.n
    public final void b(xq.b bVar) {
        if (this.f31939a.get() == f31937c) {
            bVar.dispose();
        }
    }

    @Override // wq.n
    public final void c(T t7) {
        e.b(t7, "onNext called with a null value.");
        for (a<T> aVar : this.f31939a.get()) {
            if (!aVar.get()) {
                aVar.f31941a.c(t7);
            }
        }
    }

    @Override // wq.n
    public final void onError(Throwable th2) {
        e.b(th2, "onError called with a null Throwable.");
        AtomicReference<a<T>[]> atomicReference = this.f31939a;
        a<T>[] aVarArr = atomicReference.get();
        a<T>[] aVarArr2 = f31937c;
        if (aVarArr == aVarArr2) {
            rr.a.a(th2);
            return;
        }
        this.f31940b = th2;
        a<T>[] andSet = atomicReference.getAndSet(aVarArr2);
        for (a<T> aVar : andSet) {
            if (aVar.get()) {
                rr.a.a(th2);
            } else {
                aVar.f31941a.onError(th2);
            }
        }
    }

    @Override // wq.j
    public final void w(n<? super T> nVar) {
        boolean z10;
        a<T> aVar = new a<>(nVar, this);
        nVar.b(aVar);
        while (true) {
            AtomicReference<a<T>[]> atomicReference = this.f31939a;
            a<T>[] aVarArr = atomicReference.get();
            z10 = false;
            if (aVarArr == f31937c) {
                break;
            }
            int length = aVarArr.length;
            a<T>[] aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
            while (true) {
                if (atomicReference.compareAndSet(aVarArr, aVarArr2)) {
                    z10 = true;
                    break;
                } else if (atomicReference.get() != aVarArr) {
                    break;
                }
            }
            if (z10) {
                z10 = true;
                break;
            }
        }
        if (z10) {
            if (aVar.get()) {
                D(aVar);
            }
        } else {
            Throwable th2 = this.f31940b;
            if (th2 != null) {
                nVar.onError(th2);
            } else {
                nVar.a();
            }
        }
    }
}
