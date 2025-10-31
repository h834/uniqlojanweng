package tr;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import nr.e;
import wq.p;
import wq.r;

/* compiled from: SingleSubject.java */
/* loaded from: classes2.dex */
public final class c<T> extends p<T> implements r<T> {

    /* renamed from: e, reason: collision with root package name */
    public static final a[] f31943e = new a[0];

    /* renamed from: f, reason: collision with root package name */
    public static final a[] f31944f = new a[0];

    /* renamed from: c, reason: collision with root package name */
    public T f31947c;

    /* renamed from: d, reason: collision with root package name */
    public Throwable f31948d;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f31946b = new AtomicBoolean();

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference<a<T>[]> f31945a = new AtomicReference<>(f31943e);

    /* compiled from: SingleSubject.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends AtomicReference<c<T>> implements xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final r<? super T> f31949a;

        public a(r<? super T> rVar, c<T> cVar) {
            this.f31949a = rVar;
            lazySet(cVar);
        }

        public final boolean a() {
            if (get() == null) {
                return true;
            }
            return false;
        }

        @Override // xq.b
        public final void dispose() {
            c<T> andSet = getAndSet(null);
            if (andSet != null) {
                andSet.o(this);
            }
        }
    }

    @Override // wq.r
    public final void b(xq.b bVar) {
        if (this.f31945a.get() == f31944f) {
            bVar.dispose();
        }
    }

    @Override // wq.p
    public final void j(r<? super T> rVar) {
        boolean z10;
        a<T> aVar = new a<>(rVar, this);
        rVar.b(aVar);
        while (true) {
            AtomicReference<a<T>[]> atomicReference = this.f31945a;
            a<T>[] aVarArr = atomicReference.get();
            z10 = false;
            if (aVarArr == f31944f) {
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
            if (aVar.a()) {
                o(aVar);
            }
        } else {
            Throwable th2 = this.f31948d;
            if (th2 != null) {
                rVar.onError(th2);
            } else {
                rVar.onSuccess(this.f31947c);
            }
        }
    }

    public final void o(a<T> aVar) {
        boolean z10;
        a<T>[] aVarArr;
        do {
            AtomicReference<a<T>[]> atomicReference = this.f31945a;
            a<T>[] aVarArr2 = atomicReference.get();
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
                aVarArr = f31943e;
            } else {
                a<T>[] aVarArr3 = new a[length - 1];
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

    @Override // wq.r
    public final void onError(Throwable th2) {
        e.b(th2, "onError called with a null Throwable.");
        if (this.f31946b.compareAndSet(false, true)) {
            this.f31948d = th2;
            for (a<T> aVar : this.f31945a.getAndSet(f31944f)) {
                aVar.f31949a.onError(th2);
            }
            return;
        }
        rr.a.a(th2);
    }

    @Override // wq.r
    public final void onSuccess(T t7) {
        e.b(t7, "onSuccess called with a null value.");
        if (this.f31946b.compareAndSet(false, true)) {
            this.f31947c = t7;
            for (a<T> aVar : this.f31945a.getAndSet(f31944f)) {
                aVar.f31949a.onSuccess(t7);
            }
        }
    }
}
