package hr;

import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: ObservableZip.java */
/* loaded from: classes2.dex */
public final class a1<T, R> extends wq.j<R> {

    /* renamed from: a, reason: collision with root package name */
    public final wq.m<? extends T>[] f16148a;

    /* renamed from: c, reason: collision with root package name */
    public final yq.j<? super Object[], ? extends R> f16150c;

    /* renamed from: d, reason: collision with root package name */
    public final int f16151d;

    /* renamed from: b, reason: collision with root package name */
    public final Iterable<? extends wq.m<? extends T>> f16149b = null;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f16152e = false;

    /* compiled from: ObservableZip.java */
    /* loaded from: classes2.dex */
    public static final class a<T, R> extends AtomicInteger implements xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.n<? super R> f16153a;

        /* renamed from: b, reason: collision with root package name */
        public final yq.j<? super Object[], ? extends R> f16154b;

        /* renamed from: c, reason: collision with root package name */
        public final b<T, R>[] f16155c;

        /* renamed from: d, reason: collision with root package name */
        public final T[] f16156d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f16157e;

        /* renamed from: f, reason: collision with root package name */
        public volatile boolean f16158f;

        public a(wq.n<? super R> nVar, yq.j<? super Object[], ? extends R> jVar, int i10, boolean z10) {
            this.f16153a = nVar;
            this.f16154b = jVar;
            this.f16155c = new b[i10];
            this.f16156d = (T[]) new Object[i10];
            this.f16157e = z10;
        }

        public final void a() {
            b<T, R>[] bVarArr = this.f16155c;
            for (b<T, R> bVar : bVarArr) {
                bVar.f16160b.clear();
            }
            for (b<T, R> bVar2 : bVarArr) {
                zq.b.dispose(bVar2.f16163e);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0068  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0067 A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void b() {
            Throwable th2;
            boolean z10;
            boolean z11;
            if (getAndIncrement() != 0) {
                return;
            }
            b<T, R>[] bVarArr = this.f16155c;
            wq.n<? super R> nVar = this.f16153a;
            T[] tArr = this.f16156d;
            boolean z12 = this.f16157e;
            int i10 = 1;
            while (true) {
                int i11 = 0;
                int i12 = 0;
                for (b<T, R> bVar : bVarArr) {
                    if (tArr[i12] == null) {
                        boolean z13 = bVar.f16161c;
                        T poll = bVar.f16160b.poll();
                        if (poll == null) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (this.f16158f) {
                            a();
                        } else {
                            if (z13) {
                                if (z12) {
                                    if (z10) {
                                        Throwable th3 = bVar.f16162d;
                                        this.f16158f = true;
                                        a();
                                        if (th3 != null) {
                                            nVar.onError(th3);
                                        } else {
                                            nVar.a();
                                        }
                                    }
                                } else {
                                    Throwable th4 = bVar.f16162d;
                                    if (th4 != null) {
                                        this.f16158f = true;
                                        a();
                                        nVar.onError(th4);
                                    } else if (z10) {
                                        this.f16158f = true;
                                        a();
                                        nVar.a();
                                    }
                                }
                                if (z11) {
                                    return;
                                }
                                if (!z10) {
                                    tArr[i12] = poll;
                                } else {
                                    i11++;
                                }
                            }
                            z11 = false;
                            if (z11) {
                            }
                        }
                        z11 = true;
                        if (z11) {
                        }
                    } else if (bVar.f16161c && !z12 && (th2 = bVar.f16162d) != null) {
                        this.f16158f = true;
                        a();
                        nVar.onError(th2);
                        return;
                    }
                    i12++;
                }
                if (i11 != 0) {
                    i10 = addAndGet(-i10);
                    if (i10 == 0) {
                        return;
                    }
                } else {
                    try {
                        R apply = this.f16154b.apply(tArr.clone());
                        Objects.requireNonNull(apply, "The zipper returned a null value");
                        nVar.c(apply);
                        Arrays.fill(tArr, (Object) null);
                    } catch (Throwable th5) {
                        fe.b.o(th5);
                        a();
                        nVar.onError(th5);
                        return;
                    }
                }
            }
        }

        @Override // xq.b
        public final void dispose() {
            if (!this.f16158f) {
                this.f16158f = true;
                for (b<T, R> bVar : this.f16155c) {
                    zq.b.dispose(bVar.f16163e);
                }
                if (getAndIncrement() == 0) {
                    for (b<T, R> bVar2 : this.f16155c) {
                        bVar2.f16160b.clear();
                    }
                }
            }
        }
    }

    /* compiled from: ObservableZip.java */
    /* loaded from: classes2.dex */
    public static final class b<T, R> implements wq.n<T> {

        /* renamed from: a, reason: collision with root package name */
        public final a<T, R> f16159a;

        /* renamed from: b, reason: collision with root package name */
        public final jr.c<T> f16160b;

        /* renamed from: c, reason: collision with root package name */
        public volatile boolean f16161c;

        /* renamed from: d, reason: collision with root package name */
        public Throwable f16162d;

        /* renamed from: e, reason: collision with root package name */
        public final AtomicReference<xq.b> f16163e = new AtomicReference<>();

        public b(a<T, R> aVar, int i10) {
            this.f16159a = aVar;
            this.f16160b = new jr.c<>(i10);
        }

        @Override // wq.n
        public final void a() {
            this.f16161c = true;
            this.f16159a.b();
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            zq.b.setOnce(this.f16163e, bVar);
        }

        @Override // wq.n
        public final void c(T t7) {
            this.f16160b.offer(t7);
            this.f16159a.b();
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            this.f16162d = th2;
            this.f16161c = true;
            this.f16159a.b();
        }
    }

    public a1(wq.m[] mVarArr, yq.j jVar, int i10) {
        this.f16148a = mVarArr;
        this.f16150c = jVar;
        this.f16151d = i10;
    }

    @Override // wq.j
    public final void w(wq.n<? super R> nVar) {
        int length;
        wq.m<? extends T>[] mVarArr = this.f16148a;
        if (mVarArr == null) {
            mVarArr = new wq.m[8];
            length = 0;
            for (wq.m<? extends T> mVar : this.f16149b) {
                if (length == mVarArr.length) {
                    wq.m<? extends T>[] mVarArr2 = new wq.m[(length >> 2) + length];
                    System.arraycopy(mVarArr, 0, mVarArr2, 0, length);
                    mVarArr = mVarArr2;
                }
                mVarArr[length] = mVar;
                length++;
            }
        } else {
            length = mVarArr.length;
        }
        if (length == 0) {
            zq.c.complete(nVar);
            return;
        }
        a aVar = new a(nVar, this.f16150c, length, this.f16152e);
        int i10 = this.f16151d;
        b<T, R>[] bVarArr = aVar.f16155c;
        int length2 = bVarArr.length;
        for (int i11 = 0; i11 < length2; i11++) {
            bVarArr[i11] = new b<>(aVar, i10);
        }
        aVar.lazySet(0);
        aVar.f16153a.b(aVar);
        for (int i12 = 0; i12 < length2 && !aVar.f16158f; i12++) {
            mVarArr[i12].d(bVarArr[i12]);
        }
    }
}
