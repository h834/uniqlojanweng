package dr;

/* compiled from: CompletableFromSingle.java */
/* loaded from: classes2.dex */
public final class j<T> extends wq.b {

    /* renamed from: a, reason: collision with root package name */
    public final wq.t<T> f12280a;

    /* compiled from: CompletableFromSingle.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements wq.r<T> {

        /* renamed from: a, reason: collision with root package name */
        public final wq.c f12281a;

        public a(wq.c cVar) {
            this.f12281a = cVar;
        }

        @Override // wq.r
        public final void b(xq.b bVar) {
            this.f12281a.b(bVar);
        }

        @Override // wq.r
        public final void onError(Throwable th2) {
            this.f12281a.onError(th2);
        }

        @Override // wq.r
        public final void onSuccess(T t7) {
            this.f12281a.a();
        }
    }

    public j(wq.p pVar) {
        this.f12280a = pVar;
    }

    @Override // wq.b
    public final void n(wq.c cVar) {
        this.f12280a.c(new a(cVar));
    }
}
