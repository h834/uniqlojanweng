package lq;

import java.util.Collection;
import java.util.concurrent.Callable;

/* compiled from: FlowableToListSingle.java */
/* loaded from: classes2.dex */
public final class y<T, U extends Collection<? super T>> extends bq.q<U> implements iq.b<U> {

    /* renamed from: a, reason: collision with root package name */
    public final bq.e<T> f22938a;

    /* renamed from: b, reason: collision with root package name */
    public final Callable<U> f22939b;

    /* compiled from: FlowableToListSingle.java */
    /* loaded from: classes2.dex */
    public static final class a<T, U extends Collection<? super T>> implements bq.h<T>, dq.b {

        /* renamed from: a, reason: collision with root package name */
        public final bq.r<? super U> f22940a;

        /* renamed from: b, reason: collision with root package name */
        public qt.c f22941b;

        /* renamed from: c, reason: collision with root package name */
        public U f22942c;

        public a(bq.r<? super U> rVar, U u) {
            this.f22940a = rVar;
            this.f22942c = u;
        }

        @Override // qt.b
        public final void a() {
            this.f22941b = sq.g.CANCELLED;
            this.f22940a.onSuccess(this.f22942c);
        }

        @Override // qt.b
        public final void c(T t7) {
            this.f22942c.add(t7);
        }

        @Override // bq.h, qt.b
        public final void d(qt.c cVar) {
            if (sq.g.validate(this.f22941b, cVar)) {
                this.f22941b = cVar;
                this.f22940a.b(this);
                cVar.request(Long.MAX_VALUE);
            }
        }

        @Override // dq.b
        public final void dispose() {
            this.f22941b.cancel();
            this.f22941b = sq.g.CANCELLED;
        }

        @Override // qt.b
        public final void onError(Throwable th2) {
            this.f22942c = null;
            this.f22941b = sq.g.CANCELLED;
            this.f22940a.onError(th2);
        }
    }

    public y(j jVar) {
        Callable<U> asCallable = tq.b.asCallable();
        this.f22938a = jVar;
        this.f22939b = asCallable;
    }

    @Override // iq.b
    public final bq.e<U> d() {
        return new x(this.f22938a, this.f22939b);
    }

    @Override // bq.q
    public final void e(bq.r<? super U> rVar) {
        try {
            U call = this.f22939b.call();
            aj.t.Z(call, "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
            this.f22938a.d(new a(rVar, call));
        } catch (Throwable th2) {
            a7.g.P(th2);
            gq.c.error(th2, rVar);
        }
    }
}
