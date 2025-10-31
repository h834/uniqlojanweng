package hr;

/* compiled from: ObservableIgnoreElementsCompletable.java */
/* loaded from: classes2.dex */
public final class c0<T> extends wq.b implements br.a<T> {

    /* renamed from: a, reason: collision with root package name */
    public final wq.m<T> f16180a;

    public c0(wq.j jVar) {
        this.f16180a = jVar;
    }

    @Override // br.a
    public final wq.j<T> a() {
        return new b0(this.f16180a);
    }

    @Override // wq.b
    public final void n(wq.c cVar) {
        this.f16180a.d(new a(cVar));
    }

    /* compiled from: ObservableIgnoreElementsCompletable.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements wq.n<T>, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.c f16181a;

        /* renamed from: b, reason: collision with root package name */
        public xq.b f16182b;

        public a(wq.c cVar) {
            this.f16181a = cVar;
        }

        @Override // wq.n
        public final void a() {
            this.f16181a.a();
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            this.f16182b = bVar;
            this.f16181a.b(this);
        }

        @Override // xq.b
        public final void dispose() {
            this.f16182b.dispose();
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            this.f16181a.onError(th2);
        }

        @Override // wq.n
        public final void c(T t7) {
        }
    }
}
