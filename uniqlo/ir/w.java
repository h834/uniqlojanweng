package ir;

import ir.n;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: SingleZipArray.java */
/* loaded from: classes2.dex */
public final class w<T, R> extends wq.p<R> {

    /* renamed from: a, reason: collision with root package name */
    public final wq.t<? extends T>[] f17533a;

    /* renamed from: b, reason: collision with root package name */
    public final yq.j<? super Object[], ? extends R> f17534b;

    /* compiled from: SingleZipArray.java */
    /* loaded from: classes2.dex */
    public final class a implements yq.j<T, R> {
        public a() {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object[], java.lang.Object] */
        @Override // yq.j
        public final R apply(T t7) {
            R apply = w.this.f17534b.apply(new Object[]{t7});
            Objects.requireNonNull(apply, "The zipper returned a null value");
            return apply;
        }
    }

    /* compiled from: SingleZipArray.java */
    /* loaded from: classes2.dex */
    public static final class b<T, R> extends AtomicInteger implements xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.r<? super R> f17536a;

        /* renamed from: b, reason: collision with root package name */
        public final yq.j<? super Object[], ? extends R> f17537b;

        /* renamed from: c, reason: collision with root package name */
        public final c<T>[] f17538c;

        /* renamed from: d, reason: collision with root package name */
        public Object[] f17539d;

        public b(wq.r<? super R> rVar, int i10, yq.j<? super Object[], ? extends R> jVar) {
            super(i10);
            this.f17536a = rVar;
            this.f17537b = jVar;
            c<T>[] cVarArr = new c[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                cVarArr[i11] = new c<>(this, i11);
            }
            this.f17538c = cVarArr;
            this.f17539d = new Object[i10];
        }

        public final void a(int i10, Throwable th2) {
            if (getAndSet(0) > 0) {
                c<T>[] cVarArr = this.f17538c;
                int length = cVarArr.length;
                for (int i11 = 0; i11 < i10; i11++) {
                    c<T> cVar = cVarArr[i11];
                    cVar.getClass();
                    zq.b.dispose(cVar);
                }
                while (true) {
                    i10++;
                    if (i10 < length) {
                        c<T> cVar2 = cVarArr[i10];
                        cVar2.getClass();
                        zq.b.dispose(cVar2);
                    } else {
                        this.f17539d = null;
                        this.f17536a.onError(th2);
                        return;
                    }
                }
            } else {
                rr.a.a(th2);
            }
        }

        public final boolean b() {
            if (get() <= 0) {
                return true;
            }
            return false;
        }

        @Override // xq.b
        public final void dispose() {
            if (getAndSet(0) > 0) {
                for (c<T> cVar : this.f17538c) {
                    cVar.getClass();
                    zq.b.dispose(cVar);
                }
                this.f17539d = null;
            }
        }
    }

    /* compiled from: SingleZipArray.java */
    /* loaded from: classes2.dex */
    public static final class c<T> extends AtomicReference<xq.b> implements wq.r<T> {

        /* renamed from: a, reason: collision with root package name */
        public final b<T, ?> f17540a;

        /* renamed from: b, reason: collision with root package name */
        public final int f17541b;

        public c(b<T, ?> bVar, int i10) {
            this.f17540a = bVar;
            this.f17541b = i10;
        }

        @Override // wq.r
        public final void b(xq.b bVar) {
            zq.b.setOnce(this, bVar);
        }

        @Override // wq.r
        public final void onError(Throwable th2) {
            this.f17540a.a(this.f17541b, th2);
        }

        @Override // wq.r
        public final void onSuccess(T t7) {
            b<T, ?> bVar = this.f17540a;
            wq.r<? super Object> rVar = bVar.f17536a;
            Object[] objArr = bVar.f17539d;
            if (objArr != null) {
                objArr[this.f17541b] = t7;
            }
            if (bVar.decrementAndGet() == 0) {
                try {
                    Object apply = bVar.f17537b.apply(objArr);
                    Objects.requireNonNull(apply, "The zipper returned a null value");
                    bVar.f17539d = null;
                    rVar.onSuccess(apply);
                } catch (Throwable th2) {
                    fe.b.o(th2);
                    bVar.f17539d = null;
                    rVar.onError(th2);
                }
            }
        }
    }

    public w(yq.j jVar, wq.t[] tVarArr) {
        this.f17533a = tVarArr;
        this.f17534b = jVar;
    }

    @Override // wq.p
    public final void j(wq.r<? super R> rVar) {
        wq.t<? extends T>[] tVarArr = this.f17533a;
        int length = tVarArr.length;
        if (length == 1) {
            tVarArr[0].c(new n.a(rVar, new a()));
            return;
        }
        b bVar = new b(rVar, length, this.f17534b);
        rVar.b(bVar);
        for (int i10 = 0; i10 < length && !bVar.b(); i10++) {
            wq.t<? extends T> tVar = tVarArr[i10];
            if (tVar == null) {
                bVar.a(i10, new NullPointerException("One of the sources is null"));
                return;
            }
            tVar.c(bVar.f17538c[i10]);
        }
    }
}
