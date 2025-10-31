package lq;

/* compiled from: FlowableFilter.java */
/* loaded from: classes2.dex */
public final class h<T> extends lq.a<T, T> {

    /* renamed from: c, reason: collision with root package name */
    public final fq.d<? super T> f22789c;

    /* compiled from: FlowableFilter.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends rq.a<T, T> {

        /* renamed from: f, reason: collision with root package name */
        public final fq.d<? super T> f22790f;

        public a(iq.a<? super T> aVar, fq.d<? super T> dVar) {
            super(aVar);
            this.f22790f = dVar;
        }

        @Override // qt.b
        public final void c(T t7) {
            if (!e(t7)) {
                this.f30036b.request(1L);
            }
        }

        @Override // iq.a
        public final boolean e(T t7) {
            if (this.f30038d) {
                return false;
            }
            int i10 = this.f30039e;
            iq.a<? super R> aVar = this.f30035a;
            if (i10 != 0) {
                return aVar.e(null);
            }
            try {
                if (!this.f22790f.test(t7) || !aVar.e(t7)) {
                    return false;
                }
                return true;
            } catch (Throwable th2) {
                b(th2);
                return true;
            }
        }

        @Override // iq.j
        public final T poll() {
            iq.g<T> gVar = this.f30037c;
            while (true) {
                T poll = gVar.poll();
                if (poll == null) {
                    return null;
                }
                if (this.f22790f.test(poll)) {
                    return poll;
                }
                if (this.f30039e == 2) {
                    gVar.request(1L);
                }
            }
        }

        @Override // iq.f
        public final int requestFusion(int i10) {
            return f(i10);
        }
    }

    /* compiled from: FlowableFilter.java */
    /* loaded from: classes2.dex */
    public static final class b<T> extends rq.b<T, T> implements iq.a<T> {

        /* renamed from: f, reason: collision with root package name */
        public final fq.d<? super T> f22791f;

        public b(qt.b<? super T> bVar, fq.d<? super T> dVar) {
            super(bVar);
            this.f22791f = dVar;
        }

        @Override // qt.b
        public final void c(T t7) {
            if (!e(t7)) {
                this.f30041b.request(1L);
            }
        }

        @Override // iq.a
        public final boolean e(T t7) {
            if (this.f30043d) {
                return false;
            }
            int i10 = this.f30044e;
            qt.b<? super R> bVar = this.f30040a;
            if (i10 != 0) {
                bVar.c(null);
                return true;
            }
            try {
                boolean test = this.f22791f.test(t7);
                if (test) {
                    bVar.c(t7);
                }
                return test;
            } catch (Throwable th2) {
                a7.g.P(th2);
                this.f30041b.cancel();
                onError(th2);
                return true;
            }
        }

        @Override // iq.j
        public final T poll() {
            iq.g<T> gVar = this.f30042c;
            while (true) {
                T poll = gVar.poll();
                if (poll == null) {
                    return null;
                }
                if (this.f22791f.test(poll)) {
                    return poll;
                }
                if (this.f30044e == 2) {
                    gVar.request(1L);
                }
            }
        }

        @Override // iq.f
        public final int requestFusion(int i10) {
            return b(i10);
        }
    }

    public h(bq.e<T> eVar, fq.d<? super T> dVar) {
        super(eVar);
        this.f22789c = dVar;
    }

    @Override // bq.e
    public final void e(qt.b<? super T> bVar) {
        boolean z10 = bVar instanceof iq.a;
        fq.d<? super T> dVar = this.f22789c;
        bq.e<T> eVar = this.f22723b;
        if (z10) {
            eVar.d(new a((iq.a) bVar, dVar));
        } else {
            eVar.d(new b(bVar, dVar));
        }
    }
}
