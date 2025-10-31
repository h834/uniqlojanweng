package nq;

import bq.o;

/* compiled from: ObservableSwitchIfEmpty.java */
/* loaded from: classes2.dex */
public final class n<T> extends nq.a<T, T> {

    /* renamed from: b, reason: collision with root package name */
    public final bq.n<? extends T> f25504b;

    /* compiled from: ObservableSwitchIfEmpty.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements o<T> {

        /* renamed from: a, reason: collision with root package name */
        public final o<? super T> f25505a;

        /* renamed from: b, reason: collision with root package name */
        public final bq.n<? extends T> f25506b;

        /* renamed from: d, reason: collision with root package name */
        public boolean f25508d = true;

        /* renamed from: c, reason: collision with root package name */
        public final gq.e f25507c = new gq.e();

        public a(o<? super T> oVar, bq.n<? extends T> nVar) {
            this.f25505a = oVar;
            this.f25506b = nVar;
        }

        @Override // bq.o
        public final void a() {
            if (this.f25508d) {
                this.f25508d = false;
                this.f25506b.d(this);
            } else {
                this.f25505a.a();
            }
        }

        @Override // bq.o
        public final void b(dq.b bVar) {
            gq.e eVar = this.f25507c;
            eVar.getClass();
            gq.b.set(eVar, bVar);
        }

        @Override // bq.o
        public final void c(T t7) {
            if (this.f25508d) {
                this.f25508d = false;
            }
            this.f25505a.c(t7);
        }

        @Override // bq.o
        public final void onError(Throwable th2) {
            this.f25505a.onError(th2);
        }
    }

    public n(e eVar, j jVar) {
        super(eVar);
        this.f25504b = jVar;
    }

    @Override // bq.m
    public final void e(o<? super T> oVar) {
        a aVar = new a(oVar, this.f25504b);
        oVar.b(aVar.f25507c);
        this.f25428a.d(aVar);
    }
}
