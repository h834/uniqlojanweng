package er;

import aj.t;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: FlowableOnBackpressureDrop.java */
/* loaded from: classes2.dex */
public final class e<T> extends b<T, T> implements yq.e<T> {

    /* renamed from: c, reason: collision with root package name */
    public final e f13394c;

    /* compiled from: FlowableOnBackpressureDrop.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends AtomicLong implements wq.f<T>, qt.c {

        /* renamed from: a, reason: collision with root package name */
        public final qt.b<? super T> f13395a;

        /* renamed from: b, reason: collision with root package name */
        public final yq.e<? super T> f13396b;

        /* renamed from: c, reason: collision with root package name */
        public qt.c f13397c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f13398d;

        public a(qt.b bVar, e eVar) {
            this.f13395a = bVar;
            this.f13396b = eVar;
        }

        @Override // qt.b
        public final void a() {
            if (this.f13398d) {
                return;
            }
            this.f13398d = true;
            this.f13395a.a();
        }

        @Override // qt.b
        public final void c(T t7) {
            if (this.f13398d) {
                return;
            }
            if (get() != 0) {
                this.f13395a.c(t7);
                t.X(this, 1L);
                return;
            }
            try {
                this.f13396b.accept(t7);
            } catch (Throwable th2) {
                fe.b.o(th2);
                cancel();
                onError(th2);
            }
        }

        @Override // qt.c
        public final void cancel() {
            this.f13397c.cancel();
        }

        @Override // qt.b
        public final void d(qt.c cVar) {
            if (mr.b.validate(this.f13397c, cVar)) {
                this.f13397c = cVar;
                this.f13395a.d(this);
                cVar.request(Long.MAX_VALUE);
            }
        }

        @Override // qt.b
        public final void onError(Throwable th2) {
            if (this.f13398d) {
                rr.a.a(th2);
            } else {
                this.f13398d = true;
                this.f13395a.onError(th2);
            }
        }

        @Override // qt.c
        public final void request(long j10) {
            if (mr.b.validate(j10)) {
                t.g(this, j10);
            }
        }
    }

    public e(c cVar) {
        super(cVar);
        this.f13394c = this;
    }

    @Override // wq.e
    public final void c(qt.b<? super T> bVar) {
        this.f13377b.b(new a(bVar, this.f13394c));
    }

    @Override // yq.e
    public final void accept(T t7) {
    }
}
