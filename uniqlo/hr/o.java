package hr;

/* compiled from: ObservableElementAtMaybe.java */
/* loaded from: classes2.dex */
public final class o<T> extends wq.g<T> implements br.a<T> {

    /* renamed from: a, reason: collision with root package name */
    public final wq.m<T> f16399a;

    /* renamed from: b, reason: collision with root package name */
    public final long f16400b = 0;

    /* compiled from: ObservableElementAtMaybe.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements wq.n<T>, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.h<? super T> f16401a;

        /* renamed from: b, reason: collision with root package name */
        public final long f16402b;

        /* renamed from: c, reason: collision with root package name */
        public xq.b f16403c;

        /* renamed from: d, reason: collision with root package name */
        public long f16404d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f16405e;

        public a(wq.h<? super T> hVar, long j10) {
            this.f16401a = hVar;
            this.f16402b = j10;
        }

        @Override // wq.n
        public final void a() {
            if (!this.f16405e) {
                this.f16405e = true;
                this.f16401a.a();
            }
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            if (zq.b.validate(this.f16403c, bVar)) {
                this.f16403c = bVar;
                this.f16401a.b(this);
            }
        }

        @Override // wq.n
        public final void c(T t7) {
            if (this.f16405e) {
                return;
            }
            long j10 = this.f16404d;
            if (j10 == this.f16402b) {
                this.f16405e = true;
                this.f16403c.dispose();
                this.f16401a.onSuccess(t7);
                return;
            }
            this.f16404d = j10 + 1;
        }

        @Override // xq.b
        public final void dispose() {
            this.f16403c.dispose();
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            if (this.f16405e) {
                rr.a.a(th2);
            } else {
                this.f16405e = true;
                this.f16401a.onError(th2);
            }
        }
    }

    public o(wq.m mVar) {
        this.f16399a = mVar;
    }

    @Override // br.a
    public final wq.j<T> a() {
        return new n(this.f16399a, this.f16400b, null, false);
    }

    @Override // wq.g
    public final void e(wq.h<? super T> hVar) {
        this.f16399a.d(new a(hVar, this.f16400b));
    }
}
