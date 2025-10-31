package er;

import wq.j;
import wq.m;
import wq.n;

/* compiled from: FlowableFromObservable.java */
/* loaded from: classes2.dex */
public final class c<T> extends wq.e<T> {

    /* renamed from: b, reason: collision with root package name */
    public final m<T> f13378b;

    public c(j jVar) {
        this.f13378b = jVar;
    }

    @Override // wq.e
    public final void c(qt.b<? super T> bVar) {
        this.f13378b.d(new a(bVar));
    }

    /* compiled from: FlowableFromObservable.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements n<T>, qt.c {

        /* renamed from: a, reason: collision with root package name */
        public final qt.b<? super T> f13379a;

        /* renamed from: b, reason: collision with root package name */
        public xq.b f13380b;

        public a(qt.b<? super T> bVar) {
            this.f13379a = bVar;
        }

        @Override // wq.n
        public final void a() {
            this.f13379a.a();
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            this.f13380b = bVar;
            this.f13379a.d(this);
        }

        @Override // wq.n
        public final void c(T t7) {
            this.f13379a.c(t7);
        }

        @Override // qt.c
        public final void cancel() {
            this.f13380b.dispose();
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            this.f13379a.onError(th2);
        }

        @Override // qt.c
        public final void request(long j10) {
        }
    }
}
