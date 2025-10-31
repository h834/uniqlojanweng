package lq;

import hq.a;
import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: FlowableOnBackpressureBuffer.java */
/* loaded from: classes2.dex */
public final class r<T> extends lq.a<T, T> {

    /* renamed from: c, reason: collision with root package name */
    public final int f22886c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f22887d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f22888e;

    /* renamed from: f, reason: collision with root package name */
    public final fq.a f22889f;

    /* compiled from: FlowableOnBackpressureBuffer.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends sq.a<T> implements bq.h<T> {

        /* renamed from: a, reason: collision with root package name */
        public final qt.b<? super T> f22890a;

        /* renamed from: b, reason: collision with root package name */
        public final iq.i<T> f22891b;

        /* renamed from: c, reason: collision with root package name */
        public final boolean f22892c;

        /* renamed from: d, reason: collision with root package name */
        public final fq.a f22893d;

        /* renamed from: e, reason: collision with root package name */
        public qt.c f22894e;

        /* renamed from: f, reason: collision with root package name */
        public volatile boolean f22895f;

        /* renamed from: i, reason: collision with root package name */
        public volatile boolean f22896i;

        /* renamed from: p, reason: collision with root package name */
        public Throwable f22897p;

        /* renamed from: q, reason: collision with root package name */
        public final AtomicLong f22898q = new AtomicLong();

        /* renamed from: r, reason: collision with root package name */
        public boolean f22899r;

        public a(qt.b<? super T> bVar, int i10, boolean z10, boolean z11, fq.a aVar) {
            iq.i<T> aVar2;
            this.f22890a = bVar;
            this.f22893d = aVar;
            this.f22892c = z11;
            if (z10) {
                aVar2 = new pq.b<>(i10);
            } else {
                aVar2 = new pq.a<>(i10);
            }
            this.f22891b = aVar2;
        }

        @Override // qt.b
        public final void a() {
            this.f22896i = true;
            if (this.f22899r) {
                this.f22890a.a();
            } else {
                g();
            }
        }

        @Override // qt.b
        public final void c(T t7) {
            if (!this.f22891b.offer(t7)) {
                this.f22894e.cancel();
                MissingBackpressureException missingBackpressureException = new MissingBackpressureException("Buffer is full");
                try {
                    this.f22893d.run();
                } catch (Throwable th2) {
                    a7.g.P(th2);
                    missingBackpressureException.initCause(th2);
                }
                onError(missingBackpressureException);
                return;
            }
            if (this.f22899r) {
                this.f22890a.c(null);
            } else {
                g();
            }
        }

        @Override // qt.c
        public final void cancel() {
            if (!this.f22895f) {
                this.f22895f = true;
                this.f22894e.cancel();
                if (getAndIncrement() == 0) {
                    this.f22891b.clear();
                }
            }
        }

        @Override // iq.j
        public final void clear() {
            this.f22891b.clear();
        }

        @Override // bq.h, qt.b
        public final void d(qt.c cVar) {
            if (sq.g.validate(this.f22894e, cVar)) {
                this.f22894e = cVar;
                this.f22890a.d(this);
                cVar.request(Long.MAX_VALUE);
            }
        }

        public final boolean f(boolean z10, boolean z11, qt.b<? super T> bVar) {
            if (this.f22895f) {
                this.f22891b.clear();
                return true;
            }
            if (z10) {
                if (this.f22892c) {
                    if (z11) {
                        Throwable th2 = this.f22897p;
                        if (th2 != null) {
                            bVar.onError(th2);
                        } else {
                            bVar.a();
                        }
                        return true;
                    }
                    return false;
                }
                Throwable th3 = this.f22897p;
                if (th3 != null) {
                    this.f22891b.clear();
                    bVar.onError(th3);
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

        public final void g() {
            boolean z10;
            if (getAndIncrement() == 0) {
                iq.i<T> iVar = this.f22891b;
                qt.b<? super T> bVar = this.f22890a;
                int i10 = 1;
                while (!f(this.f22896i, iVar.isEmpty(), bVar)) {
                    long j10 = this.f22898q.get();
                    long j11 = 0;
                    while (j11 != j10) {
                        boolean z11 = this.f22896i;
                        T poll = iVar.poll();
                        if (poll == null) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (f(z11, z10, bVar)) {
                            return;
                        }
                        if (z10) {
                            break;
                        }
                        bVar.c(poll);
                        j11++;
                    }
                    if (j11 == j10 && f(this.f22896i, iVar.isEmpty(), bVar)) {
                        return;
                    }
                    if (j11 != 0 && j10 != Long.MAX_VALUE) {
                        this.f22898q.addAndGet(-j11);
                    }
                    i10 = addAndGet(-i10);
                    if (i10 == 0) {
                        return;
                    }
                }
            }
        }

        @Override // iq.j
        public final boolean isEmpty() {
            return this.f22891b.isEmpty();
        }

        @Override // qt.b
        public final void onError(Throwable th2) {
            this.f22897p = th2;
            this.f22896i = true;
            if (this.f22899r) {
                this.f22890a.onError(th2);
            } else {
                g();
            }
        }

        @Override // iq.j
        public final T poll() {
            return this.f22891b.poll();
        }

        @Override // qt.c
        public final void request(long j10) {
            if (!this.f22899r && sq.g.validate(j10)) {
                fe.b.d(this.f22898q, j10);
                g();
            }
        }

        @Override // iq.f
        public final int requestFusion(int i10) {
            if ((i10 & 2) != 0) {
                this.f22899r = true;
                return 2;
            }
            return 0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(n nVar, int i10) {
        super(nVar);
        a.b bVar = hq.a.f16137c;
        this.f22886c = i10;
        this.f22887d = true;
        this.f22888e = false;
        this.f22889f = bVar;
    }

    @Override // bq.e
    public final void e(qt.b<? super T> bVar) {
        this.f22723b.d(new a(bVar, this.f22886c, this.f22887d, this.f22888e, this.f22889f));
    }
}
