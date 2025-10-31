package hr;

/* compiled from: ObservableSingleMaybe.java */
/* loaded from: classes2.dex */
public final class p0<T> extends wq.g<T> {

    /* renamed from: a, reason: collision with root package name */
    public final wq.m<T> f16419a;

    /* compiled from: ObservableSingleMaybe.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements wq.n<T>, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.h<? super T> f16420a;

        /* renamed from: b, reason: collision with root package name */
        public xq.b f16421b;

        /* renamed from: c, reason: collision with root package name */
        public T f16422c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f16423d;

        public a(wq.h<? super T> hVar) {
            this.f16420a = hVar;
        }

        @Override // wq.n
        public final void a() {
            if (this.f16423d) {
                return;
            }
            this.f16423d = true;
            T t7 = this.f16422c;
            this.f16422c = null;
            wq.h<? super T> hVar = this.f16420a;
            if (t7 == null) {
                hVar.a();
            } else {
                hVar.onSuccess(t7);
            }
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            if (zq.b.validate(this.f16421b, bVar)) {
                this.f16421b = bVar;
                this.f16420a.b(this);
            }
        }

        @Override // wq.n
        public final void c(T t7) {
            if (this.f16423d) {
                return;
            }
            if (this.f16422c != null) {
                this.f16423d = true;
                this.f16421b.dispose();
                this.f16420a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
                return;
            }
            this.f16422c = t7;
        }

        @Override // xq.b
        public final void dispose() {
            this.f16421b.dispose();
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            if (this.f16423d) {
                rr.a.a(th2);
            } else {
                this.f16423d = true;
                this.f16420a.onError(th2);
            }
        }
    }

    public p0(wq.j jVar) {
        this.f16419a = jVar;
    }

    @Override // wq.g
    public final void e(wq.h<? super T> hVar) {
        this.f16419a.d(new a(hVar));
    }
}
