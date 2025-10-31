package lq;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: FlowableOnBackpressureLatest.java */
/* loaded from: classes2.dex */
public final class u<T> extends lq.a<T, T> {

    /* compiled from: FlowableOnBackpressureLatest.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends AtomicInteger implements bq.h<T>, qt.c {

        /* renamed from: a, reason: collision with root package name */
        public final qt.b<? super T> f22908a;

        /* renamed from: b, reason: collision with root package name */
        public qt.c f22909b;

        /* renamed from: c, reason: collision with root package name */
        public volatile boolean f22910c;

        /* renamed from: d, reason: collision with root package name */
        public Throwable f22911d;

        /* renamed from: e, reason: collision with root package name */
        public volatile boolean f22912e;

        /* renamed from: f, reason: collision with root package name */
        public final AtomicLong f22913f = new AtomicLong();

        /* renamed from: i, reason: collision with root package name */
        public final AtomicReference<T> f22914i = new AtomicReference<>();

        public a(qt.b<? super T> bVar) {
            this.f22908a = bVar;
        }

        @Override // qt.b
        public final void a() {
            this.f22910c = true;
            f();
        }

        public final boolean b(boolean z10, boolean z11, qt.b<?> bVar, AtomicReference<T> atomicReference) {
            if (this.f22912e) {
                atomicReference.lazySet(null);
                return true;
            }
            if (z10) {
                Throwable th2 = this.f22911d;
                if (th2 != null) {
                    atomicReference.lazySet(null);
                    bVar.onError(th2);
                    return true;
                }
                if (z11) {
                    bVar.a();
                    return true;
                }
                return false;
            }
            return false;
        }

        @Override // qt.b
        public final void c(T t7) {
            this.f22914i.lazySet(t7);
            f();
        }

        @Override // qt.c
        public final void cancel() {
            if (!this.f22912e) {
                this.f22912e = true;
                this.f22909b.cancel();
                if (getAndIncrement() == 0) {
                    this.f22914i.lazySet(null);
                }
            }
        }

        @Override // bq.h, qt.b
        public final void d(qt.c cVar) {
            if (sq.g.validate(this.f22909b, cVar)) {
                this.f22909b = cVar;
                this.f22908a.d(this);
                cVar.request(Long.MAX_VALUE);
            }
        }

        public final void f() {
            boolean z10;
            boolean z11;
            if (getAndIncrement() != 0) {
                return;
            }
            qt.b<? super T> bVar = this.f22908a;
            AtomicLong atomicLong = this.f22913f;
            AtomicReference<T> atomicReference = this.f22914i;
            int i10 = 1;
            do {
                long j10 = 0;
                while (true) {
                    z10 = false;
                    if (j10 == atomicLong.get()) {
                        break;
                    }
                    boolean z12 = this.f22910c;
                    T andSet = atomicReference.getAndSet(null);
                    if (andSet == null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (b(z12, z11, bVar, atomicReference)) {
                        return;
                    }
                    if (z11) {
                        break;
                    }
                    bVar.c(andSet);
                    j10++;
                }
                if (j10 == atomicLong.get()) {
                    boolean z13 = this.f22910c;
                    if (atomicReference.get() == null) {
                        z10 = true;
                    }
                    if (b(z13, z10, bVar, atomicReference)) {
                        return;
                    }
                }
                if (j10 != 0) {
                    fe.b.n(atomicLong, j10);
                }
                i10 = addAndGet(-i10);
            } while (i10 != 0);
        }

        @Override // qt.b
        public final void onError(Throwable th2) {
            this.f22911d = th2;
            this.f22910c = true;
            f();
        }

        @Override // qt.c
        public final void request(long j10) {
            if (sq.g.validate(j10)) {
                fe.b.d(this.f22913f, j10);
                f();
            }
        }
    }

    public u(n nVar) {
        super(nVar);
    }

    @Override // bq.e
    public final void e(qt.b<? super T> bVar) {
        this.f22723b.d(new a(bVar));
    }
}
