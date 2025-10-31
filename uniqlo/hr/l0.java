package hr;

import hr.m0;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: ObservablePublish.java */
/* loaded from: classes2.dex */
public final class l0<T> extends pr.a<T> {

    /* renamed from: a, reason: collision with root package name */
    public final wq.m<T> f16356a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReference<b<T>> f16357b = new AtomicReference<>();

    /* compiled from: ObservablePublish.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends AtomicReference<b<T>> implements xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.n<? super T> f16358a;

        public a(wq.n<? super T> nVar, b<T> bVar) {
            this.f16358a = nVar;
            lazySet(bVar);
        }

        public final boolean a() {
            if (get() == null) {
                return true;
            }
            return false;
        }

        @Override // xq.b
        public final void dispose() {
            b<T> andSet = getAndSet(null);
            if (andSet != null) {
                andSet.e(this);
            }
        }
    }

    /* compiled from: ObservablePublish.java */
    /* loaded from: classes2.dex */
    public static final class b<T> extends AtomicReference<a<T>[]> implements wq.n<T>, xq.b {

        /* renamed from: e, reason: collision with root package name */
        public static final a[] f16359e = new a[0];

        /* renamed from: f, reason: collision with root package name */
        public static final a[] f16360f = new a[0];

        /* renamed from: b, reason: collision with root package name */
        public final AtomicReference<b<T>> f16362b;

        /* renamed from: d, reason: collision with root package name */
        public Throwable f16364d;

        /* renamed from: a, reason: collision with root package name */
        public final AtomicBoolean f16361a = new AtomicBoolean();

        /* renamed from: c, reason: collision with root package name */
        public final AtomicReference<xq.b> f16363c = new AtomicReference<>();

        public b(AtomicReference<b<T>> atomicReference) {
            this.f16362b = atomicReference;
            lazySet(f16359e);
        }

        @Override // wq.n
        public final void a() {
            this.f16363c.lazySet(zq.b.DISPOSED);
            for (a<T> aVar : getAndSet(f16360f)) {
                aVar.f16358a.a();
            }
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            zq.b.setOnce(this.f16363c, bVar);
        }

        @Override // wq.n
        public final void c(T t7) {
            for (a<T> aVar : get()) {
                aVar.f16358a.c(t7);
            }
        }

        public final boolean d() {
            if (get() == f16360f) {
                return true;
            }
            return false;
        }

        @Override // xq.b
        public final void dispose() {
            AtomicReference<b<T>> atomicReference;
            getAndSet(f16360f);
            do {
                atomicReference = this.f16362b;
                if (atomicReference.compareAndSet(this, null)) {
                    break;
                }
            } while (atomicReference.get() == this);
            zq.b.dispose(this.f16363c);
        }

        public final void e(a<T> aVar) {
            a<T>[] aVarArr;
            a[] aVarArr2;
            do {
                aVarArr = get();
                int length = aVarArr.length;
                if (length == 0) {
                    return;
                }
                int i10 = 0;
                while (true) {
                    if (i10 < length) {
                        if (aVarArr[i10] == aVar) {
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
                aVarArr2 = f16359e;
                if (length != 1) {
                    aVarArr2 = new a[length - 1];
                    System.arraycopy(aVarArr, 0, aVarArr2, 0, i10);
                    System.arraycopy(aVarArr, i10 + 1, aVarArr2, i10, (length - i10) - 1);
                }
            } while (!compareAndSet(aVarArr, aVarArr2));
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            AtomicReference<xq.b> atomicReference = this.f16363c;
            xq.b bVar = atomicReference.get();
            zq.b bVar2 = zq.b.DISPOSED;
            if (bVar != bVar2) {
                this.f16364d = th2;
                atomicReference.lazySet(bVar2);
                for (a<T> aVar : getAndSet(f16360f)) {
                    aVar.f16358a.onError(th2);
                }
                return;
            }
            rr.a.a(th2);
        }
    }

    public l0(wq.m<T> mVar) {
        this.f16356a = mVar;
    }

    @Override // pr.a
    public final void D(m0.a aVar) {
        b<T> bVar;
        boolean z10;
        boolean z11;
        while (true) {
            AtomicReference<b<T>> atomicReference = this.f16357b;
            bVar = atomicReference.get();
            z10 = false;
            if (bVar != null && !bVar.d()) {
                break;
            }
            b<T> bVar2 = new b<>(atomicReference);
            while (true) {
                if (atomicReference.compareAndSet(bVar, bVar2)) {
                    z11 = true;
                    break;
                } else if (atomicReference.get() != bVar) {
                    z11 = false;
                    break;
                }
            }
            if (z11) {
                bVar = bVar2;
                break;
            }
        }
        if (!bVar.f16361a.get() && bVar.f16361a.compareAndSet(false, true)) {
            z10 = true;
        }
        try {
            aVar.accept(bVar);
            if (z10) {
                this.f16356a.d(bVar);
            }
        } catch (Throwable th2) {
            fe.b.o(th2);
            throw nr.e.c(th2);
        }
    }

    @Override // pr.a
    public final void E() {
        AtomicReference<b<T>> atomicReference = this.f16357b;
        b<T> bVar = atomicReference.get();
        if (bVar == null || !bVar.d()) {
            return;
        }
        while (!atomicReference.compareAndSet(bVar, null) && atomicReference.get() == bVar) {
        }
    }

    @Override // wq.j
    public final void w(wq.n<? super T> nVar) {
        b<T> bVar;
        boolean z10;
        boolean z11;
        while (true) {
            AtomicReference<b<T>> atomicReference = this.f16357b;
            bVar = atomicReference.get();
            z10 = false;
            if (bVar != null) {
                break;
            }
            b<T> bVar2 = new b<>(atomicReference);
            while (true) {
                if (atomicReference.compareAndSet(bVar, bVar2)) {
                    z11 = true;
                    break;
                } else if (atomicReference.get() != bVar) {
                    z11 = false;
                    break;
                }
            }
            if (z11) {
                bVar = bVar2;
                break;
            }
        }
        a<T> aVar = new a<>(nVar, bVar);
        nVar.b(aVar);
        while (true) {
            a<T>[] aVarArr = bVar.get();
            if (aVarArr == b.f16360f) {
                break;
            }
            int length = aVarArr.length;
            a[] aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
            if (bVar.compareAndSet(aVarArr, aVarArr2)) {
                z10 = true;
                break;
            }
        }
        if (z10) {
            if (aVar.a()) {
                bVar.e(aVar);
            }
        } else {
            Throwable th2 = bVar.f16364d;
            if (th2 != null) {
                nVar.onError(th2);
            } else {
                nVar.a();
            }
        }
    }
}
