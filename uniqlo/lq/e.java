package lq;

import java.util.NoSuchElementException;

/* compiled from: FlowableElementAt.java */
/* loaded from: classes2.dex */
public final class e<T> extends lq.a<T, T> {

    /* renamed from: c, reason: collision with root package name */
    public final long f22772c;

    /* renamed from: d, reason: collision with root package name */
    public final T f22773d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f22774e;

    /* compiled from: FlowableElementAt.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends sq.c<T> implements bq.h<T> {

        /* renamed from: c, reason: collision with root package name */
        public final long f22775c;

        /* renamed from: d, reason: collision with root package name */
        public final T f22776d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f22777e;

        /* renamed from: f, reason: collision with root package name */
        public qt.c f22778f;

        /* renamed from: i, reason: collision with root package name */
        public long f22779i;

        /* renamed from: p, reason: collision with root package name */
        public boolean f22780p;

        public a(qt.b<? super T> bVar, long j10, T t7, boolean z10) {
            super(bVar);
            this.f22775c = j10;
            this.f22776d = t7;
            this.f22777e = z10;
        }

        @Override // qt.b
        public final void a() {
            if (!this.f22780p) {
                this.f22780p = true;
                T t7 = this.f22776d;
                if (t7 == null) {
                    boolean z10 = this.f22777e;
                    qt.b<? super T> bVar = this.f31324a;
                    if (z10) {
                        bVar.onError(new NoSuchElementException());
                        return;
                    } else {
                        bVar.a();
                        return;
                    }
                }
                f(t7);
            }
        }

        @Override // qt.b
        public final void c(T t7) {
            if (this.f22780p) {
                return;
            }
            long j10 = this.f22779i;
            if (j10 == this.f22775c) {
                this.f22780p = true;
                this.f22778f.cancel();
                f(t7);
                return;
            }
            this.f22779i = j10 + 1;
        }

        @Override // qt.c
        public final void cancel() {
            set(4);
            this.f31325b = null;
            this.f22778f.cancel();
        }

        @Override // bq.h, qt.b
        public final void d(qt.c cVar) {
            if (sq.g.validate(this.f22778f, cVar)) {
                this.f22778f = cVar;
                this.f31324a.d(this);
                cVar.request(Long.MAX_VALUE);
            }
        }

        @Override // qt.b
        public final void onError(Throwable th2) {
            if (this.f22780p) {
                uq.a.b(th2);
            } else {
                this.f22780p = true;
                this.f31324a.onError(th2);
            }
        }
    }

    public e(bq.e eVar, long j10) {
        super(eVar);
        this.f22772c = j10;
        this.f22773d = null;
        this.f22774e = false;
    }

    @Override // bq.e
    public final void e(qt.b<? super T> bVar) {
        this.f22723b.d(new a(bVar, this.f22772c, this.f22773d, this.f22774e));
    }
}
