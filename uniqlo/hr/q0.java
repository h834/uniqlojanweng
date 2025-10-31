package hr;

import java.util.NoSuchElementException;

/* compiled from: ObservableSingleSingle.java */
/* loaded from: classes2.dex */
public final class q0<T> extends wq.p<T> {

    /* renamed from: a, reason: collision with root package name */
    public final wq.m<? extends T> f16425a;

    /* renamed from: b, reason: collision with root package name */
    public final T f16426b = null;

    /* compiled from: ObservableSingleSingle.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements wq.n<T>, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.r<? super T> f16427a;

        /* renamed from: b, reason: collision with root package name */
        public final T f16428b;

        /* renamed from: c, reason: collision with root package name */
        public xq.b f16429c;

        /* renamed from: d, reason: collision with root package name */
        public T f16430d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f16431e;

        public a(wq.r<? super T> rVar, T t7) {
            this.f16427a = rVar;
            this.f16428b = t7;
        }

        @Override // wq.n
        public final void a() {
            if (this.f16431e) {
                return;
            }
            this.f16431e = true;
            T t7 = this.f16430d;
            this.f16430d = null;
            if (t7 == null) {
                t7 = this.f16428b;
            }
            wq.r<? super T> rVar = this.f16427a;
            if (t7 != null) {
                rVar.onSuccess(t7);
            } else {
                rVar.onError(new NoSuchElementException());
            }
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            if (zq.b.validate(this.f16429c, bVar)) {
                this.f16429c = bVar;
                this.f16427a.b(this);
            }
        }

        @Override // wq.n
        public final void c(T t7) {
            if (this.f16431e) {
                return;
            }
            if (this.f16430d != null) {
                this.f16431e = true;
                this.f16429c.dispose();
                this.f16427a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
                return;
            }
            this.f16430d = t7;
        }

        @Override // xq.b
        public final void dispose() {
            this.f16429c.dispose();
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            if (this.f16431e) {
                rr.a.a(th2);
            } else {
                this.f16431e = true;
                this.f16427a.onError(th2);
            }
        }
    }

    public q0(wq.j jVar) {
        this.f16425a = jVar;
    }

    @Override // wq.p
    public final void j(wq.r<? super T> rVar) {
        this.f16425a.d(new a(rVar, this.f16426b));
    }
}
