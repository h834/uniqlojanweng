package lq;

/* compiled from: FlowableElementAtMaybe.java */
/* loaded from: classes2.dex */
public final class f<T> extends bq.i<T> implements iq.b<T> {

    /* renamed from: a, reason: collision with root package name */
    public final bq.e<T> f22781a;

    /* renamed from: b, reason: collision with root package name */
    public final long f22782b = 0;

    /* compiled from: FlowableElementAtMaybe.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements bq.h<T>, dq.b {

        /* renamed from: a, reason: collision with root package name */
        public final bq.k<? super T> f22783a;

        /* renamed from: b, reason: collision with root package name */
        public final long f22784b;

        /* renamed from: c, reason: collision with root package name */
        public qt.c f22785c;

        /* renamed from: d, reason: collision with root package name */
        public long f22786d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f22787e;

        public a(bq.k<? super T> kVar, long j10) {
            this.f22783a = kVar;
            this.f22784b = j10;
        }

        @Override // qt.b
        public final void a() {
            this.f22785c = sq.g.CANCELLED;
            if (!this.f22787e) {
                this.f22787e = true;
                this.f22783a.a();
            }
        }

        @Override // qt.b
        public final void c(T t7) {
            if (this.f22787e) {
                return;
            }
            long j10 = this.f22786d;
            if (j10 == this.f22784b) {
                this.f22787e = true;
                this.f22785c.cancel();
                this.f22785c = sq.g.CANCELLED;
                this.f22783a.onSuccess(t7);
                return;
            }
            this.f22786d = j10 + 1;
        }

        @Override // bq.h, qt.b
        public final void d(qt.c cVar) {
            if (sq.g.validate(this.f22785c, cVar)) {
                this.f22785c = cVar;
                this.f22783a.b(this);
                cVar.request(Long.MAX_VALUE);
            }
        }

        @Override // dq.b
        public final void dispose() {
            this.f22785c.cancel();
            this.f22785c = sq.g.CANCELLED;
        }

        @Override // qt.b
        public final void onError(Throwable th2) {
            if (this.f22787e) {
                uq.a.b(th2);
                return;
            }
            this.f22787e = true;
            this.f22785c = sq.g.CANCELLED;
            this.f22783a.onError(th2);
        }
    }

    public f(k kVar) {
        this.f22781a = kVar;
    }

    @Override // iq.b
    public final bq.e<T> d() {
        return new e(this.f22781a, this.f22782b);
    }

    @Override // bq.i
    public final void g(bq.k<? super T> kVar) {
        this.f22781a.d(new a(kVar, this.f22782b));
    }
}
