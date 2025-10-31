package dr;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: CompletableMergeArray.java */
/* loaded from: classes2.dex */
public final class m extends wq.b {

    /* renamed from: a, reason: collision with root package name */
    public final wq.d[] f12286a;

    /* compiled from: CompletableMergeArray.java */
    /* loaded from: classes2.dex */
    public static final class a extends AtomicInteger implements wq.c, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.c f12287a;

        /* renamed from: b, reason: collision with root package name */
        public final AtomicBoolean f12288b;

        /* renamed from: c, reason: collision with root package name */
        public final xq.a f12289c;

        public a(wq.c cVar, AtomicBoolean atomicBoolean, xq.a aVar, int i10) {
            this.f12287a = cVar;
            this.f12288b = atomicBoolean;
            this.f12289c = aVar;
            lazySet(i10);
        }

        @Override // wq.c, wq.h
        public final void a() {
            if (decrementAndGet() == 0) {
                this.f12287a.a();
            }
        }

        @Override // wq.c
        public final void b(xq.b bVar) {
            this.f12289c.b(bVar);
        }

        @Override // xq.b
        public final void dispose() {
            this.f12289c.dispose();
            this.f12288b.set(true);
        }

        @Override // wq.c
        public final void onError(Throwable th2) {
            this.f12289c.dispose();
            if (this.f12288b.compareAndSet(false, true)) {
                this.f12287a.onError(th2);
            } else {
                rr.a.a(th2);
            }
        }
    }

    public m(wq.d[] dVarArr) {
        this.f12286a = dVarArr;
    }

    @Override // wq.b
    public final void n(wq.c cVar) {
        xq.a aVar = new xq.a();
        a aVar2 = new a(cVar, new AtomicBoolean(), aVar, this.f12286a.length + 1);
        cVar.b(aVar2);
        for (wq.d dVar : this.f12286a) {
            if (aVar.f36365b) {
                return;
            }
            if (dVar == null) {
                aVar.dispose();
                aVar2.onError(new NullPointerException("A completable source is null"));
                return;
            }
            dVar.b(aVar2);
        }
        aVar2.a();
    }
}
