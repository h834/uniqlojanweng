package dr;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: CompletableMergeArrayDelayError.java */
/* loaded from: classes2.dex */
public final class n extends wq.b {

    /* renamed from: a, reason: collision with root package name */
    public final wq.d[] f12290a;

    /* compiled from: CompletableMergeArrayDelayError.java */
    /* loaded from: classes2.dex */
    public static final class a implements wq.c {

        /* renamed from: a, reason: collision with root package name */
        public final wq.c f12291a;

        /* renamed from: b, reason: collision with root package name */
        public final xq.a f12292b;

        /* renamed from: c, reason: collision with root package name */
        public final nr.c f12293c;

        /* renamed from: d, reason: collision with root package name */
        public final AtomicInteger f12294d;

        public a(wq.c cVar, xq.a aVar, nr.c cVar2, AtomicInteger atomicInteger) {
            this.f12291a = cVar;
            this.f12292b = aVar;
            this.f12293c = cVar2;
            this.f12294d = atomicInteger;
        }

        @Override // wq.c, wq.h
        public final void a() {
            c();
        }

        @Override // wq.c
        public final void b(xq.b bVar) {
            this.f12292b.b(bVar);
        }

        public final void c() {
            if (this.f12294d.decrementAndGet() == 0) {
                this.f12293c.f(this.f12291a);
            }
        }

        @Override // wq.c
        public final void onError(Throwable th2) {
            if (this.f12293c.c(th2)) {
                c();
            }
        }
    }

    /* compiled from: CompletableMergeArrayDelayError.java */
    /* loaded from: classes2.dex */
    public static final class b implements xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final nr.c f12295a;

        public b(nr.c cVar) {
            this.f12295a = cVar;
        }

        @Override // xq.b
        public final void dispose() {
            this.f12295a.d();
        }
    }

    public n(wq.d[] dVarArr) {
        this.f12290a = dVarArr;
    }

    @Override // wq.b
    public final void n(wq.c cVar) {
        xq.a aVar = new xq.a();
        AtomicInteger atomicInteger = new AtomicInteger(this.f12290a.length + 1);
        nr.c cVar2 = new nr.c();
        aVar.b(new b(cVar2));
        cVar.b(aVar);
        for (wq.d dVar : this.f12290a) {
            if (aVar.f36365b) {
                return;
            }
            if (dVar == null) {
                cVar2.c(new NullPointerException("A completable source is null"));
                atomicInteger.decrementAndGet();
            } else {
                dVar.b(new a(cVar, aVar, cVar2, atomicInteger));
            }
        }
        if (atomicInteger.decrementAndGet() == 0) {
            cVar2.f(cVar);
        }
    }
}
