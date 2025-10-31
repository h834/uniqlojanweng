package dr;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: CompletableAndThenCompletable.java */
/* loaded from: classes2.dex */
public final class a extends wq.b {

    /* renamed from: a, reason: collision with root package name */
    public final wq.d f12248a;

    /* renamed from: b, reason: collision with root package name */
    public final wq.d f12249b;

    /* compiled from: CompletableAndThenCompletable.java */
    /* renamed from: dr.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0167a implements wq.c {

        /* renamed from: a, reason: collision with root package name */
        public final AtomicReference<xq.b> f12250a;

        /* renamed from: b, reason: collision with root package name */
        public final wq.c f12251b;

        public C0167a(AtomicReference<xq.b> atomicReference, wq.c cVar) {
            this.f12250a = atomicReference;
            this.f12251b = cVar;
        }

        @Override // wq.c, wq.h
        public final void a() {
            this.f12251b.a();
        }

        @Override // wq.c
        public final void b(xq.b bVar) {
            zq.b.replace(this.f12250a, bVar);
        }

        @Override // wq.c
        public final void onError(Throwable th2) {
            this.f12251b.onError(th2);
        }
    }

    /* compiled from: CompletableAndThenCompletable.java */
    /* loaded from: classes2.dex */
    public static final class b extends AtomicReference<xq.b> implements wq.c, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.c f12252a;

        /* renamed from: b, reason: collision with root package name */
        public final wq.d f12253b;

        public b(wq.c cVar, wq.d dVar) {
            this.f12252a = cVar;
            this.f12253b = dVar;
        }

        @Override // wq.c, wq.h
        public final void a() {
            this.f12253b.b(new C0167a(this, this.f12252a));
        }

        @Override // wq.c
        public final void b(xq.b bVar) {
            if (zq.b.setOnce(this, bVar)) {
                this.f12252a.b(this);
            }
        }

        @Override // xq.b
        public final void dispose() {
            zq.b.dispose(this);
        }

        @Override // wq.c
        public final void onError(Throwable th2) {
            this.f12252a.onError(th2);
        }
    }

    public a(wq.d dVar, wq.d dVar2) {
        this.f12248a = dVar;
        this.f12249b = dVar2;
    }

    @Override // wq.b
    public final void n(wq.c cVar) {
        this.f12248a.b(new b(cVar, this.f12249b));
    }
}
