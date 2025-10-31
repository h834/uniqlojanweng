package nq;

import bq.o;

/* compiled from: ObservableAny.java */
/* loaded from: classes2.dex */
public final class b<T> extends nq.a<T, Boolean> {

    /* renamed from: b, reason: collision with root package name */
    public final fq.d<? super T> f25429b;

    /* compiled from: ObservableAny.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements o<T>, dq.b {

        /* renamed from: a, reason: collision with root package name */
        public final o<? super Boolean> f25430a;

        /* renamed from: b, reason: collision with root package name */
        public final fq.d<? super T> f25431b;

        /* renamed from: c, reason: collision with root package name */
        public dq.b f25432c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f25433d;

        public a(o<? super Boolean> oVar, fq.d<? super T> dVar) {
            this.f25430a = oVar;
            this.f25431b = dVar;
        }

        @Override // bq.o
        public final void a() {
            if (!this.f25433d) {
                this.f25433d = true;
                Boolean bool = Boolean.FALSE;
                o<? super Boolean> oVar = this.f25430a;
                oVar.c(bool);
                oVar.a();
            }
        }

        @Override // bq.o
        public final void b(dq.b bVar) {
            if (gq.b.validate(this.f25432c, bVar)) {
                this.f25432c = bVar;
                this.f25430a.b(this);
            }
        }

        @Override // bq.o
        public final void c(T t7) {
            if (this.f25433d) {
                return;
            }
            try {
                if (this.f25431b.test(t7)) {
                    this.f25433d = true;
                    this.f25432c.dispose();
                    Boolean bool = Boolean.TRUE;
                    o<? super Boolean> oVar = this.f25430a;
                    oVar.c(bool);
                    oVar.a();
                }
            } catch (Throwable th2) {
                a7.g.P(th2);
                this.f25432c.dispose();
                onError(th2);
            }
        }

        @Override // dq.b
        public final void dispose() {
            this.f25432c.dispose();
        }

        @Override // bq.o
        public final void onError(Throwable th2) {
            if (this.f25433d) {
                uq.a.b(th2);
            } else {
                this.f25433d = true;
                this.f25430a.onError(th2);
            }
        }
    }

    public b(bq.n<T> nVar, fq.d<? super T> dVar) {
        super(nVar);
        this.f25429b = dVar;
    }

    @Override // bq.m
    public final void e(o<? super Boolean> oVar) {
        this.f25428a.d(new a(oVar, this.f25429b));
    }
}
