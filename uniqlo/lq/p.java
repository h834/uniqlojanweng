package lq;

import hq.a;

/* compiled from: FlowableMap.java */
/* loaded from: classes2.dex */
public final class p<T, U> extends lq.a<T, U> {

    /* renamed from: c, reason: collision with root package name */
    public final fq.c<? super T, ? extends U> f22865c;

    /* compiled from: FlowableMap.java */
    /* loaded from: classes2.dex */
    public static final class a<T, U> extends rq.a<T, U> {

        /* renamed from: f, reason: collision with root package name */
        public final fq.c<? super T, ? extends U> f22866f;

        public a(iq.a<? super U> aVar, fq.c<? super T, ? extends U> cVar) {
            super(aVar);
            this.f22866f = cVar;
        }

        @Override // qt.b
        public final void c(T t7) {
            if (this.f30038d) {
                return;
            }
            int i10 = this.f30039e;
            qt.b bVar = this.f30035a;
            if (i10 != 0) {
                bVar.c(null);
                return;
            }
            try {
                U apply = this.f22866f.apply(t7);
                aj.t.Z(apply, "The mapper function returned a null value.");
                bVar.c(apply);
            } catch (Throwable th2) {
                b(th2);
            }
        }

        @Override // iq.a
        public final boolean e(T t7) {
            if (this.f30038d) {
                return false;
            }
            try {
                U apply = this.f22866f.apply(t7);
                aj.t.Z(apply, "The mapper function returned a null value.");
                return this.f30035a.e(apply);
            } catch (Throwable th2) {
                b(th2);
                return true;
            }
        }

        @Override // iq.j
        public final U poll() {
            T poll = this.f30037c.poll();
            if (poll != null) {
                U apply = this.f22866f.apply(poll);
                aj.t.Z(apply, "The mapper function returned a null value.");
                return apply;
            }
            return null;
        }

        @Override // iq.f
        public final int requestFusion(int i10) {
            return f(i10);
        }
    }

    /* compiled from: FlowableMap.java */
    /* loaded from: classes2.dex */
    public static final class b<T, U> extends rq.b<T, U> {

        /* renamed from: f, reason: collision with root package name */
        public final fq.c<? super T, ? extends U> f22867f;

        public b(qt.b<? super U> bVar, fq.c<? super T, ? extends U> cVar) {
            super(bVar);
            this.f22867f = cVar;
        }

        @Override // qt.b
        public final void c(T t7) {
            if (this.f30043d) {
                return;
            }
            int i10 = this.f30044e;
            qt.b<? super R> bVar = this.f30040a;
            if (i10 != 0) {
                bVar.c(null);
                return;
            }
            try {
                U apply = this.f22867f.apply(t7);
                aj.t.Z(apply, "The mapper function returned a null value.");
                bVar.c(apply);
            } catch (Throwable th2) {
                a7.g.P(th2);
                this.f30041b.cancel();
                onError(th2);
            }
        }

        @Override // iq.j
        public final U poll() {
            T poll = this.f30042c.poll();
            if (poll != null) {
                U apply = this.f22867f.apply(poll);
                aj.t.Z(apply, "The mapper function returned a null value.");
                return apply;
            }
            return null;
        }

        @Override // iq.f
        public final int requestFusion(int i10) {
            return b(i10);
        }
    }

    public p(bq.e eVar, a.h hVar) {
        super(eVar);
        this.f22865c = hVar;
    }

    @Override // bq.e
    public final void e(qt.b<? super U> bVar) {
        boolean z10 = bVar instanceof iq.a;
        fq.c<? super T, ? extends U> cVar = this.f22865c;
        bq.e<T> eVar = this.f22723b;
        if (z10) {
            eVar.d(new a((iq.a) bVar, cVar));
        } else {
            eVar.d(new b(bVar, cVar));
        }
    }
}
