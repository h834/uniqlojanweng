package hr;

import ar.a;
import io.reactivex.rxjava3.exceptions.CompositeException;

/* compiled from: ObservableDoOnEach.java */
/* loaded from: classes2.dex */
public final class l<T> extends hr.a<T, T> {

    /* renamed from: b, reason: collision with root package name */
    public final yq.e<? super T> f16345b;

    /* renamed from: c, reason: collision with root package name */
    public final yq.e<? super Throwable> f16346c;

    /* renamed from: d, reason: collision with root package name */
    public final yq.a f16347d;

    /* renamed from: e, reason: collision with root package name */
    public final yq.a f16348e;

    /* compiled from: ObservableDoOnEach.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements wq.n<T>, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.n<? super T> f16349a;

        /* renamed from: b, reason: collision with root package name */
        public final yq.e<? super T> f16350b;

        /* renamed from: c, reason: collision with root package name */
        public final yq.e<? super Throwable> f16351c;

        /* renamed from: d, reason: collision with root package name */
        public final yq.a f16352d;

        /* renamed from: e, reason: collision with root package name */
        public final yq.a f16353e;

        /* renamed from: f, reason: collision with root package name */
        public xq.b f16354f;

        /* renamed from: i, reason: collision with root package name */
        public boolean f16355i;

        public a(wq.n<? super T> nVar, yq.e<? super T> eVar, yq.e<? super Throwable> eVar2, yq.a aVar, yq.a aVar2) {
            this.f16349a = nVar;
            this.f16350b = eVar;
            this.f16351c = eVar2;
            this.f16352d = aVar;
            this.f16353e = aVar2;
        }

        @Override // wq.n
        public final void a() {
            if (this.f16355i) {
                return;
            }
            try {
                this.f16352d.run();
                this.f16355i = true;
                this.f16349a.a();
                try {
                    this.f16353e.run();
                } catch (Throwable th2) {
                    fe.b.o(th2);
                    rr.a.a(th2);
                }
            } catch (Throwable th3) {
                fe.b.o(th3);
                onError(th3);
            }
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            if (zq.b.validate(this.f16354f, bVar)) {
                this.f16354f = bVar;
                this.f16349a.b(this);
            }
        }

        @Override // wq.n
        public final void c(T t7) {
            if (this.f16355i) {
                return;
            }
            try {
                this.f16350b.accept(t7);
                this.f16349a.c(t7);
            } catch (Throwable th2) {
                fe.b.o(th2);
                this.f16354f.dispose();
                onError(th2);
            }
        }

        @Override // xq.b
        public final void dispose() {
            this.f16354f.dispose();
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            if (this.f16355i) {
                rr.a.a(th2);
                return;
            }
            this.f16355i = true;
            try {
                this.f16351c.accept(th2);
            } catch (Throwable th3) {
                fe.b.o(th3);
                th2 = new CompositeException(th2, th3);
            }
            this.f16349a.onError(th2);
            try {
                this.f16353e.run();
            } catch (Throwable th4) {
                fe.b.o(th4);
                rr.a.a(th4);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(wq.m mVar, yq.e eVar, yq.e eVar2, yq.a aVar) {
        super(mVar);
        a.h hVar = ar.a.f6228c;
        this.f16345b = eVar;
        this.f16346c = eVar2;
        this.f16347d = aVar;
        this.f16348e = hVar;
    }

    @Override // wq.j
    public final void w(wq.n<? super T> nVar) {
        this.f16145a.d(new a(nVar, this.f16345b, this.f16346c, this.f16347d, this.f16348e));
    }
}
