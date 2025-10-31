package hr;

import java.util.NoSuchElementException;

/* compiled from: ObservableElementAt.java */
/* loaded from: classes2.dex */
public final class n<T> extends hr.a<T, T> {

    /* renamed from: b, reason: collision with root package name */
    public final long f16378b;

    /* renamed from: c, reason: collision with root package name */
    public final T f16379c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f16380d;

    /* compiled from: ObservableElementAt.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements wq.n<T>, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.n<? super T> f16381a;

        /* renamed from: b, reason: collision with root package name */
        public final long f16382b;

        /* renamed from: c, reason: collision with root package name */
        public final T f16383c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f16384d;

        /* renamed from: e, reason: collision with root package name */
        public xq.b f16385e;

        /* renamed from: f, reason: collision with root package name */
        public long f16386f;

        /* renamed from: i, reason: collision with root package name */
        public boolean f16387i;

        public a(wq.n<? super T> nVar, long j10, T t7, boolean z10) {
            this.f16381a = nVar;
            this.f16382b = j10;
            this.f16383c = t7;
            this.f16384d = z10;
        }

        @Override // wq.n
        public final void a() {
            if (!this.f16387i) {
                this.f16387i = true;
                wq.n<? super T> nVar = this.f16381a;
                T t7 = this.f16383c;
                if (t7 == null && this.f16384d) {
                    nVar.onError(new NoSuchElementException());
                    return;
                }
                if (t7 != null) {
                    nVar.c(t7);
                }
                nVar.a();
            }
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            if (zq.b.validate(this.f16385e, bVar)) {
                this.f16385e = bVar;
                this.f16381a.b(this);
            }
        }

        @Override // wq.n
        public final void c(T t7) {
            if (this.f16387i) {
                return;
            }
            long j10 = this.f16386f;
            if (j10 == this.f16382b) {
                this.f16387i = true;
                this.f16385e.dispose();
                wq.n<? super T> nVar = this.f16381a;
                nVar.c(t7);
                nVar.a();
                return;
            }
            this.f16386f = j10 + 1;
        }

        @Override // xq.b
        public final void dispose() {
            this.f16385e.dispose();
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            if (this.f16387i) {
                rr.a.a(th2);
            } else {
                this.f16387i = true;
                this.f16381a.onError(th2);
            }
        }
    }

    public n(wq.m<T> mVar, long j10, T t7, boolean z10) {
        super(mVar);
        this.f16378b = j10;
        this.f16379c = t7;
        this.f16380d = z10;
    }

    @Override // wq.j
    public final void w(wq.n<? super T> nVar) {
        this.f16145a.d(new a(nVar, this.f16378b, this.f16379c, this.f16380d));
    }
}
