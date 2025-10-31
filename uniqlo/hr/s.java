package hr;

/* compiled from: ObservableFilter.java */
/* loaded from: classes2.dex */
public final class s<T> extends hr.a<T, T> {

    /* renamed from: b, reason: collision with root package name */
    public final yq.k<? super T> f16437b;

    /* compiled from: ObservableFilter.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends cr.a<T, T> {

        /* renamed from: f, reason: collision with root package name */
        public final yq.k<? super T> f16438f;

        public a(wq.n<? super T> nVar, yq.k<? super T> kVar) {
            super(nVar);
            this.f16438f = kVar;
        }

        @Override // wq.n
        public final void c(T t7) {
            int i10 = this.f11249e;
            wq.n<? super R> nVar = this.f11245a;
            if (i10 == 0) {
                try {
                    if (this.f16438f.test(t7)) {
                        nVar.c(t7);
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    fe.b.o(th2);
                    this.f11246b.dispose();
                    onError(th2);
                    return;
                }
            }
            nVar.c(null);
        }

        @Override // br.f
        public final T poll() {
            T poll;
            do {
                poll = this.f11247c.poll();
                if (poll == null) {
                    break;
                }
            } while (!this.f16438f.test(poll));
            return poll;
        }

        @Override // br.c
        public final int requestFusion(int i10) {
            return d(i10);
        }
    }

    public s(wq.m<T> mVar, yq.k<? super T> kVar) {
        super(mVar);
        this.f16437b = kVar;
    }

    @Override // wq.j
    public final void w(wq.n<? super T> nVar) {
        this.f16145a.d(new a(nVar, this.f16437b));
    }
}
