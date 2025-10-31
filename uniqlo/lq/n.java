package lq;

/* compiled from: FlowableFromObservable.java */
/* loaded from: classes2.dex */
public final class n<T> extends bq.e<T> {

    /* renamed from: b, reason: collision with root package name */
    public final bq.m<T> f22862b;

    public n(vr.a aVar) {
        this.f22862b = aVar;
    }

    @Override // bq.e
    public final void e(qt.b<? super T> bVar) {
        this.f22862b.d(new a(bVar));
    }

    /* compiled from: FlowableFromObservable.java */
    /* loaded from: classes2.dex */
    public static class a<T> implements bq.o<T>, qt.c {

        /* renamed from: a, reason: collision with root package name */
        public final qt.b<? super T> f22863a;

        /* renamed from: b, reason: collision with root package name */
        public dq.b f22864b;

        public a(qt.b<? super T> bVar) {
            this.f22863a = bVar;
        }

        @Override // bq.o
        public final void a() {
            this.f22863a.a();
        }

        @Override // bq.o
        public final void b(dq.b bVar) {
            this.f22864b = bVar;
            this.f22863a.d(this);
        }

        @Override // bq.o
        public final void c(T t7) {
            this.f22863a.c(t7);
        }

        @Override // qt.c
        public final void cancel() {
            this.f22864b.dispose();
        }

        @Override // bq.o
        public final void onError(Throwable th2) {
            this.f22863a.onError(th2);
        }

        @Override // qt.c
        public final void request(long j10) {
        }
    }
}
