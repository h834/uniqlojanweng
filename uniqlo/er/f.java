package er;

import aj.t;
import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: FlowableOnBackpressureError.java */
/* loaded from: classes2.dex */
public final class f<T> extends b<T, T> {

    /* compiled from: FlowableOnBackpressureError.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends AtomicLong implements wq.f<T>, qt.c {

        /* renamed from: a, reason: collision with root package name */
        public final qt.b<? super T> f13399a;

        /* renamed from: b, reason: collision with root package name */
        public qt.c f13400b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f13401c;

        public a(qt.b<? super T> bVar) {
            this.f13399a = bVar;
        }

        @Override // qt.b
        public final void a() {
            if (this.f13401c) {
                return;
            }
            this.f13401c = true;
            this.f13399a.a();
        }

        @Override // qt.b
        public final void c(T t7) {
            if (this.f13401c) {
                return;
            }
            if (get() != 0) {
                this.f13399a.c(t7);
                t.X(this, 1L);
            } else {
                this.f13400b.cancel();
                onError(new MissingBackpressureException("could not emit value due to lack of requests"));
            }
        }

        @Override // qt.c
        public final void cancel() {
            this.f13400b.cancel();
        }

        @Override // qt.b
        public final void d(qt.c cVar) {
            if (mr.b.validate(this.f13400b, cVar)) {
                this.f13400b = cVar;
                this.f13399a.d(this);
                cVar.request(Long.MAX_VALUE);
            }
        }

        @Override // qt.b
        public final void onError(Throwable th2) {
            if (this.f13401c) {
                rr.a.a(th2);
            } else {
                this.f13401c = true;
                this.f13399a.onError(th2);
            }
        }

        @Override // qt.c
        public final void request(long j10) {
            if (mr.b.validate(j10)) {
                t.g(this, j10);
            }
        }
    }

    public f(c cVar) {
        super(cVar);
    }

    @Override // wq.e
    public final void c(qt.b<? super T> bVar) {
        this.f13377b.b(new a(bVar));
    }
}
