package lq;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: FlowableCreate.java */
/* loaded from: classes2.dex */
public final class c<T> extends bq.e<T> {

    /* renamed from: b, reason: collision with root package name */
    public final bq.g<T> f22747b;

    /* renamed from: c, reason: collision with root package name */
    public final bq.a f22748c;

    /* compiled from: FlowableCreate.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f22749a;

        static {
            int[] iArr = new int[bq.a.values().length];
            f22749a = iArr;
            try {
                iArr[bq.a.MISSING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22749a[bq.a.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22749a[bq.a.DROP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22749a[bq.a.LATEST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: FlowableCreate.java */
    /* renamed from: lq.c$c, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0303c<T> extends b<T> {

        /* renamed from: c, reason: collision with root package name */
        public final pq.b<T> f22752c;

        /* renamed from: d, reason: collision with root package name */
        public Throwable f22753d;

        /* renamed from: e, reason: collision with root package name */
        public volatile boolean f22754e;

        /* renamed from: f, reason: collision with root package name */
        public final AtomicInteger f22755f;

        public C0303c(qt.b<? super T> bVar, int i10) {
            super(bVar);
            this.f22752c = new pq.b<>(i10);
            this.f22755f = new AtomicInteger();
        }

        @Override // bq.f
        public final void c(T t7) {
            if (!this.f22754e && !d()) {
                if (t7 == null) {
                    e(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                } else {
                    this.f22752c.offer(t7);
                    i();
                }
            }
        }

        @Override // lq.c.b
        public final void f() {
            i();
        }

        @Override // lq.c.b
        public final void g() {
            if (this.f22755f.getAndIncrement() == 0) {
                this.f22752c.clear();
            }
        }

        @Override // lq.c.b
        public final boolean h(Throwable th2) {
            if (!this.f22754e && !d()) {
                this.f22753d = th2;
                this.f22754e = true;
                i();
                return true;
            }
            return false;
        }

        public final void i() {
            boolean z10;
            if (this.f22755f.getAndIncrement() != 0) {
                return;
            }
            qt.b<? super T> bVar = this.f22750a;
            pq.b<T> bVar2 = this.f22752c;
            int i10 = 1;
            do {
                long j10 = get();
                long j11 = 0;
                while (j11 != j10) {
                    if (d()) {
                        bVar2.clear();
                        return;
                    }
                    boolean z11 = this.f22754e;
                    T poll = bVar2.poll();
                    if (poll == null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z11 && z10) {
                        Throwable th2 = this.f22753d;
                        if (th2 != null) {
                            b(th2);
                            return;
                        } else {
                            a();
                            return;
                        }
                    }
                    if (z10) {
                        break;
                    }
                    bVar.c(poll);
                    j11++;
                }
                if (j11 == j10) {
                    if (d()) {
                        bVar2.clear();
                        return;
                    }
                    boolean z12 = this.f22754e;
                    boolean isEmpty = bVar2.isEmpty();
                    if (z12 && isEmpty) {
                        Throwable th3 = this.f22753d;
                        if (th3 != null) {
                            b(th3);
                            return;
                        } else {
                            a();
                            return;
                        }
                    }
                }
                if (j11 != 0) {
                    fe.b.n(this, j11);
                }
                i10 = this.f22755f.addAndGet(-i10);
            } while (i10 != 0);
        }
    }

    /* compiled from: FlowableCreate.java */
    /* loaded from: classes2.dex */
    public static final class e<T> extends h<T> {
        public e(qt.b<? super T> bVar) {
            super(bVar);
        }

        @Override // lq.c.h
        public final void i() {
            e(new MissingBackpressureException("create: could not emit value due to lack of requests"));
        }
    }

    /* compiled from: FlowableCreate.java */
    /* loaded from: classes2.dex */
    public static final class f<T> extends b<T> {

        /* renamed from: c, reason: collision with root package name */
        public final AtomicReference<T> f22756c;

        /* renamed from: d, reason: collision with root package name */
        public Throwable f22757d;

        /* renamed from: e, reason: collision with root package name */
        public volatile boolean f22758e;

        /* renamed from: f, reason: collision with root package name */
        public final AtomicInteger f22759f;

        public f(qt.b<? super T> bVar) {
            super(bVar);
            this.f22756c = new AtomicReference<>();
            this.f22759f = new AtomicInteger();
        }

        @Override // bq.f
        public final void c(T t7) {
            if (!this.f22758e && !d()) {
                if (t7 == null) {
                    e(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                } else {
                    this.f22756c.set(t7);
                    i();
                }
            }
        }

        @Override // lq.c.b
        public final void f() {
            i();
        }

        @Override // lq.c.b
        public final void g() {
            if (this.f22759f.getAndIncrement() == 0) {
                this.f22756c.lazySet(null);
            }
        }

        @Override // lq.c.b
        public final boolean h(Throwable th2) {
            if (!this.f22758e && !d()) {
                this.f22757d = th2;
                this.f22758e = true;
                i();
                return true;
            }
            return false;
        }

        public final void i() {
            boolean z10;
            boolean z11;
            if (this.f22759f.getAndIncrement() != 0) {
                return;
            }
            qt.b<? super T> bVar = this.f22750a;
            AtomicReference<T> atomicReference = this.f22756c;
            int i10 = 1;
            do {
                long j10 = get();
                long j11 = 0;
                while (true) {
                    z10 = false;
                    if (j11 == j10) {
                        break;
                    }
                    if (d()) {
                        atomicReference.lazySet(null);
                        return;
                    }
                    boolean z12 = this.f22758e;
                    T andSet = atomicReference.getAndSet(null);
                    if (andSet == null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z12 && z11) {
                        Throwable th2 = this.f22757d;
                        if (th2 != null) {
                            b(th2);
                            return;
                        } else {
                            a();
                            return;
                        }
                    }
                    if (z11) {
                        break;
                    }
                    bVar.c(andSet);
                    j11++;
                }
                if (j11 == j10) {
                    if (d()) {
                        atomicReference.lazySet(null);
                        return;
                    }
                    boolean z13 = this.f22758e;
                    if (atomicReference.get() == null) {
                        z10 = true;
                    }
                    if (z13 && z10) {
                        Throwable th3 = this.f22757d;
                        if (th3 != null) {
                            b(th3);
                            return;
                        } else {
                            a();
                            return;
                        }
                    }
                }
                if (j11 != 0) {
                    fe.b.n(this, j11);
                }
                i10 = this.f22759f.addAndGet(-i10);
            } while (i10 != 0);
        }
    }

    /* compiled from: FlowableCreate.java */
    /* loaded from: classes2.dex */
    public static final class g<T> extends b<T> {
        public g(qt.b<? super T> bVar) {
            super(bVar);
        }

        @Override // bq.f
        public final void c(T t7) {
            long j10;
            if (d()) {
                return;
            }
            if (t7 != null) {
                this.f22750a.c(t7);
                do {
                    j10 = get();
                    if (j10 == 0) {
                        return;
                    }
                } while (!compareAndSet(j10, j10 - 1));
                return;
            }
            e(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
        }
    }

    /* compiled from: FlowableCreate.java */
    /* loaded from: classes2.dex */
    public static abstract class h<T> extends b<T> {
        public h(qt.b<? super T> bVar) {
            super(bVar);
        }

        @Override // bq.f
        public final void c(T t7) {
            if (d()) {
                return;
            }
            if (t7 == null) {
                e(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else if (get() != 0) {
                this.f22750a.c(t7);
                fe.b.n(this, 1L);
            } else {
                i();
            }
        }

        public abstract void i();
    }

    public c(bq.g<T> gVar, bq.a aVar) {
        this.f22747b = gVar;
        this.f22748c = aVar;
    }

    @Override // bq.e
    public final void e(qt.b<? super T> bVar) {
        b gVar;
        int i10 = a.f22749a[this.f22748c.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        gVar = new C0303c(bVar, bq.e.f6943a);
                    } else {
                        gVar = new f(bVar);
                    }
                } else {
                    gVar = new d(bVar);
                }
            } else {
                gVar = new e(bVar);
            }
        } else {
            gVar = new g(bVar);
        }
        bVar.d(gVar);
        try {
            this.f22747b.a(gVar);
        } catch (Throwable th2) {
            a7.g.P(th2);
            gVar.e(th2);
        }
    }

    /* compiled from: FlowableCreate.java */
    /* loaded from: classes2.dex */
    public static abstract class b<T> extends AtomicLong implements bq.f<T>, qt.c {

        /* renamed from: a, reason: collision with root package name */
        public final qt.b<? super T> f22750a;

        /* renamed from: b, reason: collision with root package name */
        public final gq.e f22751b = new gq.e();

        public b(qt.b<? super T> bVar) {
            this.f22750a = bVar;
        }

        public final void a() {
            gq.e eVar = this.f22751b;
            if (d()) {
                return;
            }
            try {
                this.f22750a.a();
            } finally {
                eVar.getClass();
                gq.b.dispose(eVar);
            }
        }

        public final boolean b(Throwable th2) {
            gq.e eVar = this.f22751b;
            if (d()) {
                return false;
            }
            try {
                this.f22750a.onError(th2);
                eVar.getClass();
                gq.b.dispose(eVar);
                return true;
            } catch (Throwable th3) {
                eVar.getClass();
                gq.b.dispose(eVar);
                throw th3;
            }
        }

        @Override // qt.c
        public final void cancel() {
            gq.e eVar = this.f22751b;
            eVar.getClass();
            gq.b.dispose(eVar);
            g();
        }

        public final boolean d() {
            return this.f22751b.a();
        }

        public final void e(Throwable th2) {
            if (!h(th2)) {
                uq.a.b(th2);
            }
        }

        public boolean h(Throwable th2) {
            return b(th2);
        }

        @Override // qt.c
        public final void request(long j10) {
            if (sq.g.validate(j10)) {
                fe.b.d(this, j10);
                f();
            }
        }

        @Override // java.util.concurrent.atomic.AtomicLong
        public final String toString() {
            return String.format("%s{%s}", getClass().getSimpleName(), super.toString());
        }

        public void f() {
        }

        public void g() {
        }
    }

    /* compiled from: FlowableCreate.java */
    /* loaded from: classes2.dex */
    public static final class d<T> extends h<T> {
        public d(qt.b<? super T> bVar) {
            super(bVar);
        }

        @Override // lq.c.h
        public final void i() {
        }
    }
}
