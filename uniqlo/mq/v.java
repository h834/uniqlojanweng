package mq;

import hq.a;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import mq.n;

/* compiled from: MaybeZipArray.java */
/* loaded from: classes2.dex */
public final class v<T, R> extends bq.i<R> {

    /* renamed from: a, reason: collision with root package name */
    public final bq.l<? extends T>[] f23685a;

    /* renamed from: b, reason: collision with root package name */
    public final fq.c<? super Object[], ? extends R> f23686b;

    /* compiled from: MaybeZipArray.java */
    /* loaded from: classes2.dex */
    public final class a implements fq.c<T, R> {
        public a() {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object[], java.lang.Object] */
        @Override // fq.c, ba.g
        public final R apply(T t7) {
            R apply = v.this.f23686b.apply(new Object[]{t7});
            aj.t.Z(apply, "The zipper returned a null value");
            return apply;
        }
    }

    /* compiled from: MaybeZipArray.java */
    /* loaded from: classes2.dex */
    public static final class b<T, R> extends AtomicInteger implements dq.b {

        /* renamed from: a, reason: collision with root package name */
        public final bq.k<? super R> f23688a;

        /* renamed from: b, reason: collision with root package name */
        public final fq.c<? super Object[], ? extends R> f23689b;

        /* renamed from: c, reason: collision with root package name */
        public final c<T>[] f23690c;

        /* renamed from: d, reason: collision with root package name */
        public final Object[] f23691d;

        public b(bq.k<? super R> kVar, int i10, fq.c<? super Object[], ? extends R> cVar) {
            super(i10);
            this.f23688a = kVar;
            this.f23689b = cVar;
            c<T>[] cVarArr = new c[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                cVarArr[i11] = new c<>(this, i11);
            }
            this.f23690c = cVarArr;
            this.f23691d = new Object[i10];
        }

        public final void a(int i10) {
            c<T>[] cVarArr = this.f23690c;
            int length = cVarArr.length;
            for (int i11 = 0; i11 < i10; i11++) {
                c<T> cVar = cVarArr[i11];
                cVar.getClass();
                gq.b.dispose(cVar);
            }
            while (true) {
                i10++;
                if (i10 < length) {
                    c<T> cVar2 = cVarArr[i10];
                    cVar2.getClass();
                    gq.b.dispose(cVar2);
                } else {
                    return;
                }
            }
        }

        public final boolean b() {
            if (get() <= 0) {
                return true;
            }
            return false;
        }

        @Override // dq.b
        public final void dispose() {
            if (getAndSet(0) > 0) {
                for (c<T> cVar : this.f23690c) {
                    cVar.getClass();
                    gq.b.dispose(cVar);
                }
            }
        }
    }

    /* compiled from: MaybeZipArray.java */
    /* loaded from: classes2.dex */
    public static final class c<T> extends AtomicReference<dq.b> implements bq.k<T> {

        /* renamed from: a, reason: collision with root package name */
        public final b<T, ?> f23692a;

        /* renamed from: b, reason: collision with root package name */
        public final int f23693b;

        public c(b<T, ?> bVar, int i10) {
            this.f23692a = bVar;
            this.f23693b = i10;
        }

        @Override // bq.k
        public final void a() {
            b<T, ?> bVar = this.f23692a;
            if (bVar.getAndSet(0) > 0) {
                bVar.a(this.f23693b);
                bVar.f23688a.a();
            }
        }

        @Override // bq.k
        public final void b(dq.b bVar) {
            gq.b.setOnce(this, bVar);
        }

        @Override // bq.k
        public final void onError(Throwable th2) {
            b<T, ?> bVar = this.f23692a;
            if (bVar.getAndSet(0) > 0) {
                bVar.a(this.f23693b);
                bVar.f23688a.onError(th2);
            } else {
                uq.a.b(th2);
            }
        }

        @Override // bq.k
        public final void onSuccess(T t7) {
            b<T, ?> bVar = this.f23692a;
            bq.k<? super Object> kVar = bVar.f23688a;
            int i10 = this.f23693b;
            Object[] objArr = bVar.f23691d;
            objArr[i10] = t7;
            if (bVar.decrementAndGet() == 0) {
                try {
                    Object apply = bVar.f23689b.apply(objArr);
                    aj.t.Z(apply, "The zipper returned a null value");
                    kVar.onSuccess(apply);
                } catch (Throwable th2) {
                    a7.g.P(th2);
                    kVar.onError(th2);
                }
            }
        }
    }

    public v(a.C0220a c0220a, bq.l[] lVarArr) {
        this.f23685a = lVarArr;
        this.f23686b = c0220a;
    }

    @Override // bq.i
    public final void g(bq.k<? super R> kVar) {
        bq.l<? extends T>[] lVarArr = this.f23685a;
        int length = lVarArr.length;
        if (length == 1) {
            lVarArr[0].a(new n.a(kVar, new a()));
            return;
        }
        b bVar = new b(kVar, length, this.f23686b);
        kVar.b(bVar);
        for (int i10 = 0; i10 < length && !bVar.b(); i10++) {
            bq.l<? extends T> lVar = lVarArr[i10];
            if (lVar == null) {
                NullPointerException nullPointerException = new NullPointerException("One of the sources is null");
                if (bVar.getAndSet(0) > 0) {
                    bVar.a(i10);
                    bVar.f23688a.onError(nullPointerException);
                    return;
                } else {
                    uq.a.b(nullPointerException);
                    return;
                }
            }
            lVar.a(bVar.f23690c[i10]);
        }
    }
}
