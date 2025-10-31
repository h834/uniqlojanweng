package hr;

import java.util.NoSuchElementException;

/* compiled from: ObservableElementAtSingle.java */
/* loaded from: classes2.dex */
public final class p<T> extends wq.p<T> implements br.a<T> {

    /* renamed from: a, reason: collision with root package name */
    public final wq.m<T> f16410a;

    /* renamed from: b, reason: collision with root package name */
    public final long f16411b = 0;

    /* renamed from: c, reason: collision with root package name */
    public final T f16412c;

    /* compiled from: ObservableElementAtSingle.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements wq.n<T>, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.r<? super T> f16413a;

        /* renamed from: b, reason: collision with root package name */
        public final long f16414b;

        /* renamed from: c, reason: collision with root package name */
        public final T f16415c;

        /* renamed from: d, reason: collision with root package name */
        public xq.b f16416d;

        /* renamed from: e, reason: collision with root package name */
        public long f16417e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f16418f;

        public a(wq.r<? super T> rVar, long j10, T t7) {
            this.f16413a = rVar;
            this.f16414b = j10;
            this.f16415c = t7;
        }

        @Override // wq.n
        public final void a() {
            if (!this.f16418f) {
                this.f16418f = true;
                wq.r<? super T> rVar = this.f16413a;
                T t7 = this.f16415c;
                if (t7 != null) {
                    rVar.onSuccess(t7);
                } else {
                    rVar.onError(new NoSuchElementException());
                }
            }
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            if (zq.b.validate(this.f16416d, bVar)) {
                this.f16416d = bVar;
                this.f16413a.b(this);
            }
        }

        @Override // wq.n
        public final void c(T t7) {
            if (this.f16418f) {
                return;
            }
            long j10 = this.f16417e;
            if (j10 == this.f16414b) {
                this.f16418f = true;
                this.f16416d.dispose();
                this.f16413a.onSuccess(t7);
                return;
            }
            this.f16417e = j10 + 1;
        }

        @Override // xq.b
        public final void dispose() {
            this.f16416d.dispose();
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            if (this.f16418f) {
                rr.a.a(th2);
            } else {
                this.f16418f = true;
                this.f16413a.onError(th2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public p(wq.m mVar, Object obj) {
        this.f16410a = mVar;
        this.f16412c = obj;
    }

    @Override // br.a
    public final wq.j<T> a() {
        return new n(this.f16410a, this.f16411b, this.f16412c, true);
    }

    @Override // wq.p
    public final void j(wq.r<? super T> rVar) {
        this.f16410a.d(new a(rVar, this.f16411b, this.f16412c));
    }
}
