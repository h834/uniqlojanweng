package lq;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: FlowableOnBackpressureError.java */
/* loaded from: classes2.dex */
public final class t<T> extends lq.a<T, T> {

    /* compiled from: FlowableOnBackpressureError.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends AtomicLong implements bq.h<T>, qt.c {

        /* renamed from: a, reason: collision with root package name */
        public final qt.b<? super T> f22905a;

        /* renamed from: b, reason: collision with root package name */
        public qt.c f22906b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f22907c;

        public a(qt.b<? super T> bVar) {
            this.f22905a = bVar;
        }

        @Override // qt.b
        public final void a() {
            if (this.f22907c) {
                return;
            }
            this.f22907c = true;
            this.f22905a.a();
        }

        @Override // qt.b
        public final void c(T t7) {
            if (this.f22907c) {
                return;
            }
            if (get() != 0) {
                this.f22905a.c(t7);
                fe.b.n(this, 1L);
            } else {
                onError(new MissingBackpressureException("could not emit value due to lack of requests"));
            }
        }

        @Override // qt.c
        public final void cancel() {
            this.f22906b.cancel();
        }

        @Override // bq.h, qt.b
        public final void d(qt.c cVar) {
            if (sq.g.validate(this.f22906b, cVar)) {
                this.f22906b = cVar;
                this.f22905a.d(this);
                cVar.request(Long.MAX_VALUE);
            }
        }

        @Override // qt.b
        public final void onError(Throwable th2) {
            if (this.f22907c) {
                uq.a.b(th2);
            } else {
                this.f22907c = true;
                this.f22905a.onError(th2);
            }
        }

        @Override // qt.c
        public final void request(long j10) {
            if (sq.g.validate(j10)) {
                fe.b.d(this, j10);
            }
        }
    }

    public t(n nVar) {
        super(nVar);
    }

    @Override // bq.e
    public final void e(qt.b<? super T> bVar) {
        this.f22723b.d(new a(bVar));
    }
}
