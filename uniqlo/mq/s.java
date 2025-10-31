package mq;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: MaybeSwitchIfEmpty.java */
/* loaded from: classes2.dex */
public final class s<T> extends mq.a<T, T> {

    /* renamed from: b, reason: collision with root package name */
    public final bq.l<? extends T> f23676b;

    /* compiled from: MaybeSwitchIfEmpty.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends AtomicReference<dq.b> implements bq.k<T>, dq.b {

        /* renamed from: a, reason: collision with root package name */
        public final bq.k<? super T> f23677a;

        /* renamed from: b, reason: collision with root package name */
        public final bq.l<? extends T> f23678b;

        /* compiled from: MaybeSwitchIfEmpty.java */
        /* renamed from: mq.s$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C0316a<T> implements bq.k<T> {

            /* renamed from: a, reason: collision with root package name */
            public final bq.k<? super T> f23679a;

            /* renamed from: b, reason: collision with root package name */
            public final AtomicReference<dq.b> f23680b;

            public C0316a(bq.k<? super T> kVar, AtomicReference<dq.b> atomicReference) {
                this.f23679a = kVar;
                this.f23680b = atomicReference;
            }

            @Override // bq.k
            public final void a() {
                this.f23679a.a();
            }

            @Override // bq.k
            public final void b(dq.b bVar) {
                gq.b.setOnce(this.f23680b, bVar);
            }

            @Override // bq.k
            public final void onError(Throwable th2) {
                this.f23679a.onError(th2);
            }

            @Override // bq.k
            public final void onSuccess(T t7) {
                this.f23679a.onSuccess(t7);
            }
        }

        public a(bq.k<? super T> kVar, bq.l<? extends T> lVar) {
            this.f23677a = kVar;
            this.f23678b = lVar;
        }

        @Override // bq.k
        public final void a() {
            dq.b bVar = get();
            if (bVar != gq.b.DISPOSED && compareAndSet(bVar, null)) {
                this.f23678b.a(new C0316a(this.f23677a, this));
            }
        }

        @Override // bq.k
        public final void b(dq.b bVar) {
            if (gq.b.setOnce(this, bVar)) {
                this.f23677a.b(this);
            }
        }

        @Override // dq.b
        public final void dispose() {
            gq.b.dispose(this);
        }

        @Override // bq.k
        public final void onError(Throwable th2) {
            this.f23677a.onError(th2);
        }

        @Override // bq.k
        public final void onSuccess(T t7) {
            this.f23677a.onSuccess(t7);
        }
    }

    public s(bq.l lVar, bq.i iVar) {
        super(lVar);
        this.f23676b = iVar;
    }

    @Override // bq.i
    public final void g(bq.k<? super T> kVar) {
        this.f23611a.a(new a(kVar, this.f23676b));
    }
}
