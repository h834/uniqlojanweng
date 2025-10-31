package dr;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: CompletableConcatArray.java */
/* loaded from: classes2.dex */
public final class b extends wq.b {

    /* renamed from: a, reason: collision with root package name */
    public final wq.d[] f12254a;

    /* compiled from: CompletableConcatArray.java */
    /* loaded from: classes2.dex */
    public static final class a extends AtomicInteger implements wq.c {

        /* renamed from: a, reason: collision with root package name */
        public final wq.c f12255a;

        /* renamed from: b, reason: collision with root package name */
        public final wq.d[] f12256b;

        /* renamed from: c, reason: collision with root package name */
        public int f12257c;

        /* renamed from: d, reason: collision with root package name */
        public final zq.e f12258d = new zq.e();

        public a(wq.c cVar, wq.d[] dVarArr) {
            this.f12255a = cVar;
            this.f12256b = dVarArr;
        }

        @Override // wq.c, wq.h
        public final void a() {
            c();
        }

        @Override // wq.c
        public final void b(xq.b bVar) {
            zq.e eVar = this.f12258d;
            eVar.getClass();
            zq.b.replace(eVar, bVar);
        }

        public final void c() {
            zq.e eVar = this.f12258d;
            if (eVar.a() || getAndIncrement() != 0) {
                return;
            }
            while (!eVar.a()) {
                int i10 = this.f12257c;
                this.f12257c = i10 + 1;
                wq.d[] dVarArr = this.f12256b;
                if (i10 == dVarArr.length) {
                    this.f12255a.a();
                    return;
                } else {
                    dVarArr[i10].b(this);
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // wq.c
        public final void onError(Throwable th2) {
            this.f12255a.onError(th2);
        }
    }

    public b(wq.d[] dVarArr) {
        this.f12254a = dVarArr;
    }

    @Override // wq.b
    public final void n(wq.c cVar) {
        a aVar = new a(cVar, this.f12254a);
        cVar.b(aVar.f12258d);
        aVar.c();
    }
}
