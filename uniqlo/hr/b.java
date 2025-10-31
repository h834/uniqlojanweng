package hr;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: ObservableAmb.java */
/* loaded from: classes2.dex */
public final class b<T> extends wq.j<T> {

    /* renamed from: a, reason: collision with root package name */
    public final wq.m<? extends T>[] f16164a;

    /* renamed from: b, reason: collision with root package name */
    public final Iterable<? extends wq.m<? extends T>> f16165b = null;

    /* compiled from: ObservableAmb.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.n<? super T> f16166a;

        /* renamed from: b, reason: collision with root package name */
        public final C0221b<T>[] f16167b;

        /* renamed from: c, reason: collision with root package name */
        public final AtomicInteger f16168c = new AtomicInteger();

        public a(wq.n<? super T> nVar, int i10) {
            this.f16166a = nVar;
            this.f16167b = new C0221b[i10];
        }

        public final boolean a(int i10) {
            AtomicInteger atomicInteger = this.f16168c;
            int i11 = 0;
            if (atomicInteger.get() != 0 || !atomicInteger.compareAndSet(0, i10)) {
                return false;
            }
            C0221b<T>[] c0221bArr = this.f16167b;
            int length = c0221bArr.length;
            while (i11 < length) {
                int i12 = i11 + 1;
                if (i12 != i10) {
                    C0221b<T> c0221b = c0221bArr[i11];
                    c0221b.getClass();
                    zq.b.dispose(c0221b);
                }
                i11 = i12;
            }
            return true;
        }

        @Override // xq.b
        public final void dispose() {
            AtomicInteger atomicInteger = this.f16168c;
            if (atomicInteger.get() != -1) {
                atomicInteger.lazySet(-1);
                for (C0221b<T> c0221b : this.f16167b) {
                    c0221b.getClass();
                    zq.b.dispose(c0221b);
                }
            }
        }
    }

    /* compiled from: ObservableAmb.java */
    /* renamed from: hr.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0221b<T> extends AtomicReference<xq.b> implements wq.n<T> {

        /* renamed from: a, reason: collision with root package name */
        public final a<T> f16169a;

        /* renamed from: b, reason: collision with root package name */
        public final int f16170b;

        /* renamed from: c, reason: collision with root package name */
        public final wq.n<? super T> f16171c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f16172d;

        public C0221b(a<T> aVar, int i10, wq.n<? super T> nVar) {
            this.f16169a = aVar;
            this.f16170b = i10;
            this.f16171c = nVar;
        }

        @Override // wq.n
        public final void a() {
            boolean z10 = this.f16172d;
            wq.n<? super T> nVar = this.f16171c;
            if (z10) {
                nVar.a();
            } else if (this.f16169a.a(this.f16170b)) {
                this.f16172d = true;
                nVar.a();
            }
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            zq.b.setOnce(this, bVar);
        }

        @Override // wq.n
        public final void c(T t7) {
            boolean z10 = this.f16172d;
            wq.n<? super T> nVar = this.f16171c;
            if (z10) {
                nVar.c(t7);
            } else if (this.f16169a.a(this.f16170b)) {
                this.f16172d = true;
                nVar.c(t7);
            } else {
                get().dispose();
            }
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            boolean z10 = this.f16172d;
            wq.n<? super T> nVar = this.f16171c;
            if (z10) {
                nVar.onError(th2);
            } else if (this.f16169a.a(this.f16170b)) {
                this.f16172d = true;
                nVar.onError(th2);
            } else {
                rr.a.a(th2);
            }
        }
    }

    public b(wq.m[] mVarArr) {
        this.f16164a = mVarArr;
    }

    @Override // wq.j
    public final void w(wq.n<? super T> nVar) {
        int length;
        wq.n<? super T> nVar2;
        wq.m<? extends T>[] mVarArr = this.f16164a;
        if (mVarArr == null) {
            mVarArr = new wq.m[8];
            try {
                length = 0;
                for (wq.m<? extends T> mVar : this.f16165b) {
                    if (mVar == null) {
                        zq.c.error(new NullPointerException("One of the sources is null"), nVar);
                        return;
                    }
                    if (length == mVarArr.length) {
                        wq.m<? extends T>[] mVarArr2 = new wq.m[(length >> 2) + length];
                        System.arraycopy(mVarArr, 0, mVarArr2, 0, length);
                        mVarArr = mVarArr2;
                    }
                    int i10 = length + 1;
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
        if (length == 1) {
            mVarArr[0].d(nVar);
            return;
        }
        a aVar = new a(nVar, length);
        C0221b<T>[] c0221bArr = aVar.f16167b;
        int length2 = c0221bArr.length;
        int i11 = 0;
        while (true) {
            nVar2 = aVar.f16166a;
            if (i11 >= length2) {
                break;
            }
            int i12 = i11 + 1;
            c0221bArr[i11] = new C0221b<>(aVar, i12, nVar2);
            i11 = i12;
        }
        AtomicInteger atomicInteger = aVar.f16168c;
        atomicInteger.lazySet(0);
        nVar2.b(aVar);
        for (int i13 = 0; i13 < length2 && atomicInteger.get() == 0; i13++) {
            mVarArr[i13].d(c0221bArr[i13]);
        }
    }
}
