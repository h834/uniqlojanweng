package lq;

import java.util.concurrent.atomic.AtomicLong;

/* compiled from: FlowableOnBackpressureDrop.java */
/* loaded from: classes2.dex */
public final class s<T> extends lq.a<T, T> implements fq.b<T> {

    /* renamed from: c, reason: collision with root package name */
    public final s f22900c;

    /* compiled from: FlowableOnBackpressureDrop.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends AtomicLong implements bq.h<T>, qt.c {

        /* renamed from: a, reason: collision with root package name */
        public final qt.b<? super T> f22901a;

        /* renamed from: b, reason: collision with root package name */
        public final fq.b<? super T> f22902b;

        /* renamed from: c, reason: collision with root package name */
        public qt.c f22903c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f22904d;

        public a(qt.b bVar, s sVar) {
            this.f22901a = bVar;
            this.f22902b = sVar;
        }

        @Override // qt.b
        public final void a() {
            if (this.f22904d) {
                return;
            }
            this.f22904d = true;
            this.f22901a.a();
        }

        @Override // qt.b
        public final void c(T t7) {
            if (this.f22904d) {
                return;
            }
            if (get() != 0) {
                this.f22901a.c(t7);
                fe.b.n(this, 1L);
                return;
            }
            try {
                this.f22902b.accept(t7);
            } catch (Throwable th2) {
                a7.g.P(th2);
                cancel();
                onError(th2);
            }
        }

        @Override // qt.c
        public final void cancel() {
            this.f22903c.cancel();
        }

        @Override // bq.h, qt.b
        public final void d(qt.c cVar) {
            if (sq.g.validate(this.f22903c, cVar)) {
                this.f22903c = cVar;
                this.f22901a.d(this);
                cVar.request(Long.MAX_VALUE);
            }
        }

        @Override // qt.b
        public final void onError(Throwable th2) {
            if (this.f22904d) {
                uq.a.b(th2);
            } else {
                this.f22904d = true;
                this.f22901a.onError(th2);
            }
        }

        @Override // qt.c
        public final void request(long j10) {
            if (sq.g.validate(j10)) {
                fe.b.d(this, j10);
            }
        }
    }

    public s(n nVar) {
        super(nVar);
        this.f22900c = this;
    }

    @Override // bq.e
    public final void e(qt.b<? super T> bVar) {
        this.f22723b.d(new a(bVar, this.f22900c));
    }

    @Override // fq.b
    public final void accept(T t7) {
    }
}
