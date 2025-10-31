package dr;

/* compiled from: CompletableHide.java */
/* loaded from: classes2.dex */
public final class l extends wq.b {

    /* renamed from: a, reason: collision with root package name */
    public final wq.d f12283a;

    /* compiled from: CompletableHide.java */
    /* loaded from: classes2.dex */
    public static final class a implements wq.c, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.c f12284a;

        /* renamed from: b, reason: collision with root package name */
        public xq.b f12285b;

        public a(wq.c cVar) {
            this.f12284a = cVar;
        }

        @Override // wq.c, wq.h
        public final void a() {
            this.f12284a.a();
        }

        @Override // wq.c
        public final void b(xq.b bVar) {
            if (zq.b.validate(this.f12285b, bVar)) {
                this.f12285b = bVar;
                this.f12284a.b(this);
            }
        }

        @Override // xq.b
        public final void dispose() {
            this.f12285b.dispose();
            this.f12285b = zq.b.DISPOSED;
        }

        @Override // wq.c
        public final void onError(Throwable th2) {
            this.f12284a.onError(th2);
        }
    }

    public l(p pVar) {
        this.f12283a = pVar;
    }

    @Override // wq.b
    public final void n(wq.c cVar) {
        this.f12283a.b(new a(cVar));
    }
}
