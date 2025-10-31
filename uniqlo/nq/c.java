package nq;

import bq.o;
import bq.q;
import bq.r;
import hq.a;

/* compiled from: ObservableAnySingle.java */
/* loaded from: classes2.dex */
public final class c<T> extends q<Boolean> implements iq.d<Boolean> {

    /* renamed from: a, reason: collision with root package name */
    public final bq.n<T> f25434a;

    /* renamed from: b, reason: collision with root package name */
    public final fq.d<? super T> f25435b;

    /* compiled from: ObservableAnySingle.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements o<T>, dq.b {

        /* renamed from: a, reason: collision with root package name */
        public final r<? super Boolean> f25436a;

        /* renamed from: b, reason: collision with root package name */
        public final fq.d<? super T> f25437b;

        /* renamed from: c, reason: collision with root package name */
        public dq.b f25438c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f25439d;

        public a(r<? super Boolean> rVar, fq.d<? super T> dVar) {
            this.f25436a = rVar;
            this.f25437b = dVar;
        }

        @Override // bq.o
        public final void a() {
            if (!this.f25439d) {
                this.f25439d = true;
                this.f25436a.onSuccess(Boolean.FALSE);
            }
        }

        @Override // bq.o
        public final void b(dq.b bVar) {
            if (gq.b.validate(this.f25438c, bVar)) {
                this.f25438c = bVar;
                this.f25436a.b(this);
            }
        }

        @Override // bq.o
        public final void c(T t7) {
            if (this.f25439d) {
                return;
            }
            try {
                if (this.f25437b.test(t7)) {
                    this.f25439d = true;
                    this.f25438c.dispose();
                    this.f25436a.onSuccess(Boolean.TRUE);
                }
            } catch (Throwable th2) {
                a7.g.P(th2);
                this.f25438c.dispose();
                onError(th2);
            }
        }

        @Override // dq.b
        public final void dispose() {
            this.f25438c.dispose();
        }

        @Override // bq.o
        public final void onError(Throwable th2) {
            if (this.f25439d) {
                uq.a.b(th2);
            } else {
                this.f25439d = true;
                this.f25436a.onError(th2);
            }
        }
    }

    public c(k kVar, a.e eVar) {
        this.f25434a = kVar;
        this.f25435b = eVar;
    }

    @Override // iq.d
    public final bq.m<Boolean> a() {
        return new b(this.f25434a, this.f25435b);
    }

    @Override // bq.q
    public final void e(r<? super Boolean> rVar) {
        this.f25434a.d(new a(rVar, this.f25435b));
    }
}
