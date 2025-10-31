package lq;

import java.util.Collection;
import java.util.concurrent.Callable;

/* compiled from: FlowableToList.java */
/* loaded from: classes2.dex */
public final class x<T, U extends Collection<? super T>> extends lq.a<T, U> {

    /* renamed from: c, reason: collision with root package name */
    public final Callable<U> f22936c;

    /* compiled from: FlowableToList.java */
    /* loaded from: classes2.dex */
    public static final class a<T, U extends Collection<? super T>> extends sq.c<U> implements bq.h<T>, qt.c {

        /* renamed from: c, reason: collision with root package name */
        public qt.c f22937c;

        /* JADX WARN: Multi-variable type inference failed */
        public a(qt.b<? super U> bVar, U u) {
            super(bVar);
            this.f31325b = u;
        }

        @Override // qt.b
        public final void a() {
            f(this.f31325b);
        }

        @Override // qt.b
        public final void c(T t7) {
            Collection collection = (Collection) this.f31325b;
            if (collection != null) {
                collection.add(t7);
            }
        }

        @Override // qt.c
        public final void cancel() {
            set(4);
            this.f31325b = null;
            this.f22937c.cancel();
        }

        @Override // bq.h, qt.b
        public final void d(qt.c cVar) {
            if (sq.g.validate(this.f22937c, cVar)) {
                this.f22937c = cVar;
                this.f31324a.d(this);
                cVar.request(Long.MAX_VALUE);
            }
        }

        @Override // qt.b
        public final void onError(Throwable th2) {
            this.f31325b = null;
            this.f31324a.onError(th2);
        }
    }

    public x(bq.e<T> eVar, Callable<U> callable) {
        super(eVar);
        this.f22936c = callable;
    }

    @Override // bq.e
    public final void e(qt.b<? super U> bVar) {
        try {
            U call = this.f22936c.call();
            aj.t.Z(call, "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
            this.f22723b.d(new a(bVar, call));
        } catch (Throwable th2) {
            a7.g.P(th2);
            sq.d.error(th2, bVar);
        }
    }
}
